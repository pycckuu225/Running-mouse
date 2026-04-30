import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public final class PropertiesInit {

    private static final Properties properties = new Properties();
    private static File file;

    private PropertiesInit(){
    }

    static {
        file = new File("config.txt");
        loadProperties();
    }

    public static String getString(String key){
        return properties.getProperty(key);
    }

    private static void loadProperties(){
        try (InputStream stream = new FileInputStream(file)){
            properties.load(stream);
        } catch (Exception e){
            MyLogger.write("blia");

        }
    }

}
