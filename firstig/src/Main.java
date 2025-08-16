import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoDatabase;

public class DatabaseConnection {
    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "SpaceAgencyDB";

    public static MongoDatabase getDatabase() {
        MongoClient mongoClient = new MongoClient(new MongoClientURI(URI));
        return mongoClient.getDatabase(DB_NAME);
    }
}
public class Main {
    public static void main(String[] args) {
        MongoDatabase database = DatabaseConnection.getDatabase();
        System.out.println("Connected to database: " + database.getName());
    }
}
