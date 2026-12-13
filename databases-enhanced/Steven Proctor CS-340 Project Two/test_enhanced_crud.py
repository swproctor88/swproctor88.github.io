from CRUD_Python_Module import AnimalShelter


db = AnimalShelter()


print("Connected successfully.")


print("\nCreating indexes...")

print(db.create_indexes())


print("\nTotal animals:")

print(db.count())


print("\nTesting pagination...")

results = db.read(
    {
        "Animal Type": "Dog"
    },
    page=1,
    page_size=5
)

print(
    "Records returned:",
    len(results)
)

for animal in results:
    print(
        animal.get("Animal ID"),
        animal.get("Breed")
    )


print("\nTesting aggregation...")

summary = db.breed_summary(
    {
        "Animal Type": "Dog"
    },
    limit=5
)

for item in summary:
    print(item)


print("\nTesting query performance...")

performance = db.explain_query(
    {
        "Animal Type": "Dog"
    }
)

print(performance)


db.close()


print("\nTesting complete.")