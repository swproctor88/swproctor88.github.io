CS 499 Database Enhancement  
Steven Proctor

Artifact:  
CS 340 Grazioso Salvare Animal Shelter Dashboard

Files:
- CRUD_Python_Module.py
- ProjectTwoDashboard.ipynb
- test_enhanced_crud.py
- Austin Animal Center Outcomes CSV dataset

Software Requirements:
- Python
- MongoDB Community Server
- MongoDB Compass
- Jupyter Notebook or Visual Studio Code with Jupyter support

Python Packages:
- pymongo
- pandas
- dash
- plotly

Database Setup:

1. Start MongoDB.

2. Open MongoDB Compass and connect to:

mongodb://localhost:27017

3. Create or open the database:

aac

4. Create or open the collection:

animals

5. Import the included Austin Animal Center Outcomes CSV file into the animals collection.

6. Leave the CSV field names unchanged.

Running the Enhanced Project:

1. Open ProjectTwoDashboard.ipynb.

2. Select the Python environment being used for the project.

3. Run the notebook cell.

4. The dashboard will start at:

http://127.0.0.1:8050/

5. Open the link in a web browser.

Enhanced Features:

- Stronger input validation
- Safer MongoDB query handling
- Controlled database error handling
- MongoDB indexes
- Compound rescue-search index
- Pagination and result limits
- MongoDB aggregation
- Query performance testing
- Rescue-type filtering
- Breed distribution chart
- Selected animal details
- Breed aggregation report

Testing:

Run:

python test_enhanced_crud.py

The test verifies:

- MongoDB connection
- index creation
- total record count
- pagination
- breed aggregation
- query performance

The enhanced project was tested with 173,775 Austin Animal Center records.