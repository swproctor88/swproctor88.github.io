from pymongo import MongoClient, ASCENDING
from pymongo.errors import PyMongoError
from urllib.parse import quote_plus


class AnimalShelter(object):

    ALLOWED_QUERY_FIELDS = {
        "_id",
        "Animal ID",
        "Date of Birth",
        "Name",
        "DateTime",
        "MonthYear",
        "Outcome Type",
        "Outcome Subtype",
        "Animal Type",
        "Sex upon Outcome",
        "Age upon Outcome",
        "Breed",
        "Color"
    }

    ALLOWED_QUERY_OPERATORS = {
        "$in",
        "$nin",
        "$gte",
        "$lte",
        "$gt",
        "$lt",
        "$eq",
        "$ne"
    }

    def __init__(
        self,
        username=None,
        password=None,
        host="localhost",
        port=27017,
        database_name="aac",
        collection_name="animals"
    ):

        try:
            if username and password:
                safe_username = quote_plus(username)
                safe_password = quote_plus(password)

                connection_string = (
                    f"mongodb://{safe_username}:{safe_password}"
                    f"@{host}:{port}"
                )
            else:
                connection_string = f"mongodb://{host}:{port}"

            self.client = MongoClient(
                connection_string,
                serverSelectionTimeoutMS=5000
            )

            self.client.admin.command("ping")

            self.database = self.client[database_name]
            self.collection = self.database[collection_name]

        except PyMongoError:
            raise ConnectionError(
                "Unable to connect to the MongoDB database."
            )

    def _validate_document(self, data):

        if not isinstance(data, dict):
            return False

        if not data:
            return False

        for key in data.keys():

            if not isinstance(key, str):
                return False

            if key.startswith("$"):
                return False

        return True

    def _validate_query(self, query):

        if not isinstance(query, dict):
            return False

        for field, value in query.items():

            if field.startswith("$"):
                return False

            if field not in self.ALLOWED_QUERY_FIELDS:
                return False

            if isinstance(value, dict):

                for operator in value.keys():

                    if operator not in self.ALLOWED_QUERY_OPERATORS:
                        return False

        return True

    def create(self, data):

        if not self._validate_document(data):
            return False

        try:
            result = self.collection.insert_one(data)

            return result.inserted_id is not None

        except PyMongoError:
            return False

    def read(
        self,
        query=None,
        page=1,
        page_size=None,
        sort_field=None,
        sort_direction=ASCENDING
    ):

        if query is None:
            query = {}

        if not isinstance(query, dict):
            return []

        if query and not self._validate_query(query):
            return []

        try:
            cursor = self.collection.find(query)

            if sort_field is not None:

                if sort_field not in self.ALLOWED_QUERY_FIELDS:
                    return []

                cursor = cursor.sort(
                    sort_field,
                    sort_direction
                )

            if page_size is not None:

                if not isinstance(page, int) or page < 1:
                    page = 1

                if not isinstance(page_size, int) or page_size < 1:
                    return []

                page_size = min(page_size, 100)

                skip_amount = (
                    page - 1
                ) * page_size

                cursor = (
                    cursor
                    .skip(skip_amount)
                    .limit(page_size)
                )

            return list(cursor)

        except PyMongoError:
            return []

    def update(self, query, new_values):

        if not self._validate_query(query):
            return 0

        if not self._validate_document(new_values):
            return 0

        try:
            result = self.collection.update_many(
                query,
                {
                    "$set": new_values
                }
            )

            return result.modified_count

        except PyMongoError:
            return 0

    def delete(self, query):

        if not self._validate_query(query):
            return 0

        try:
            result = self.collection.delete_many(query)

            return result.deleted_count

        except PyMongoError:
            return 0

    def create_indexes(self):

        try:
            index_names = []

            index_names.append(
                self.collection.create_index(
                    [
                        ("Animal Type", ASCENDING)
                    ],
                    name="idx_animal_type"
                )
            )

            index_names.append(
                self.collection.create_index(
                    [
                        ("Breed", ASCENDING)
                    ],
                    name="idx_breed"
                )
            )

            index_names.append(
                self.collection.create_index(
                    [
                        ("Animal Type", ASCENDING),
                        ("Breed", ASCENDING),
                        ("Sex upon Outcome", ASCENDING)
                    ],
                    name="idx_rescue_search"
                )
            )

            return index_names

        except PyMongoError:
            return []

    def breed_summary(self, query=None, limit=10):

        if query is None:
            query = {}

        if query and not self._validate_query(query):
            return []

        if not isinstance(limit, int) or limit < 1:
            limit = 10

        limit = min(limit, 100)

        pipeline = []

        if query:
            pipeline.append(
                {
                    "$match": query
                }
            )

        pipeline.extend(
            [
                {
                    "$match": {
                        "Breed": {
                            "$ne": None
                        }
                    }
                },
                {
                    "$group": {
                        "_id": "$Breed",
                        "count": {
                            "$sum": 1
                        }
                    }
                },
                {
                    "$sort": {
                        "count": -1
                    }
                },
                {
                    "$limit": limit
                }
            ]
        )

        try:
            return list(
                self.collection.aggregate(
                    pipeline
                )
            )

        except PyMongoError:
            return []

    def explain_query(self, query):

        if not self._validate_query(query):
            return None

        try:
            command = {
                "explain": {
                    "find": self.collection.name,
                    "filter": query
                },
                "verbosity": "executionStats"
            }

            result = self.database.command(command)

            execution_stats = result.get(
                "executionStats",
                {}
            )

            return {
                "documentsReturned":
                    execution_stats.get(
                        "nReturned",
                        0
                    ),

                "documentsExamined":
                    execution_stats.get(
                        "totalDocsExamined",
                        0
                    ),

                "keysExamined":
                    execution_stats.get(
                        "totalKeysExamined",
                        0
                    ),

                "executionTimeMillis":
                    execution_stats.get(
                        "executionTimeMillis",
                        0
                    )
            }

        except PyMongoError:
            return None

    def count(self, query=None):

        if query is None:
            query = {}

        if query and not self._validate_query(query):
            return 0

        try:
            return self.collection.count_documents(
                query
            )

        except PyMongoError:
            return 0

    def close(self):

        if self.client:
            self.client.close()