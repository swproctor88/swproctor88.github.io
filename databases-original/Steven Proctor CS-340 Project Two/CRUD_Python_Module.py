# CRUD Python Module
# CS 340 - Project One
# Steven Proctor
#
# This module provides Create, Read, Update, and Delete operations
# for the Austin Animal Center MongoDB database.

from pymongo import MongoClient
from pymongo.errors import PyMongoError


class AnimalShelter(object):
    """CRUD operations for the Animal collection in MongoDB."""

    def __init__(self, username, password):
        """
        Initialize the MongoDB connection.

        The username and password are provided when an
        AnimalShelter object is created.
        """

        HOST = "localhost"
        PORT = 27017
        DB = "aac"
        COL = "animals"

        # Initialize the MongoDB connection.
        self.client = MongoClient(
            "mongodb://%s:%s@%s:%d" % (username, password, HOST, PORT)
        )

        # Connect to the AAC database and animals collection.
        self.database = self.client[DB]
        self.collection = self.database[COL]

    def create(self, data):
        """
        Insert a document into the animals collection.

        Returns True if the document is successfully inserted.
        Returns False if the insert fails.
        """

        if data is None:
            return False

        try:
            result = self.collection.insert_one(data)
            return result.inserted_id is not None

        except PyMongoError as error:
            print("Create operation failed:", error)
            return False

    def read(self, query):
        """
        Find documents in the animals collection.

        Returns matching documents as a list.
        Returns an empty list if the query fails.
        """

        if query is None:
            return []

        try:
            # find() returns a MongoDB cursor.
            # Convert the cursor to a list before returning it.
            results = self.collection.find(query)
            return list(results)

        except PyMongoError as error:
            print("Read operation failed:", error)
            return []

    def update(self, query, new_values):
        """
        Update documents that match the query.

        Returns the number of documents modified.
        """

        if query is None or new_values is None:
            return 0

        try:
            # Update all documents that match the query.
            result = self.collection.update_many(
                query,
                {"$set": new_values}
            )

            return result.modified_count

        except PyMongoError as error:
            print("Update operation failed:", error)
            return 0

    def delete(self, query):
        """
        Delete documents that match the query.

        Returns the number of documents deleted.
        """

        if query is None:
            return 0

        try:
            # Delete all documents that match the query.
            result = self.collection.delete_many(query)
            return result.deleted_count

        except PyMongoError as error:
            print("Delete operation failed:", error)
            return 0