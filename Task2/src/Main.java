import config.ApplicationConfig;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {
        try (ApplicationConfig config = new ApplicationConfig()) {
            config.build().run();
        }
    }
}