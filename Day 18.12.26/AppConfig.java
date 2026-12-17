
class Configuration {

    static String appName;
    static String version;
    static int maxUsers;

    // Static block executes once when class is initialized
    static {
        appName = "Smart Application";
        version = "2.0";
        maxUsers = 500;

        System.out.println("Configuration Initialized");
    }

    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String requiredVersion) {
        return version.equals(requiredVersion);
    }
}

public class AppConfig {

    public static void main(String[] args) {

        System.out.println("APPLICATION CONFIGURATION");

        Configuration.display();

        System.out.println("\nVersion Check:");

        System.out.println("Supports version 2.0: "
                + Configuration.checkVersion("2.0"));

        System.out.println("Supports version 3.0: "
                + Configuration.checkVersion("3.0"));
    }
}
