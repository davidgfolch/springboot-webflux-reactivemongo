db.createCollection('search');
db.createUser(
    {
        user: "root",
        pwd: "example",
        roles: [
            {
                role: "readWrite",
                db: "test"
            }
        ]
    }
);
