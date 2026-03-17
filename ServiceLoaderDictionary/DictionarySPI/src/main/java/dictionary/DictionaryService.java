package dictionary;

import dictionary.spi.IDictionary;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class DictionaryService {

    private static DictionaryService instance;
    private final ServiceLoader<IDictionary> loader;

    private DictionaryService() {
        loader = ServiceLoader.load(IDictionary.class);
    }

    public static synchronized DictionaryService getInstance() {
        if (instance == null) {
            instance = new DictionaryService();
        }
        return instance;
    }

    public String getDefinition(String word) {
        try {
            for (IDictionary dictionary : loader) {
                String result = dictionary.getDefinition(word);
                if (result != null) return result;
            }
        } catch (ServiceConfigurationError e) {
            System.err.println("Failed to load a dictionary provider: " + e.getMessage());
        }
        return null;
    }
}