package dictionary;

import dictionary.spi.IDictionary;
import java.util.Map;

public class TechDictionary implements IDictionary {

    private final Map<String, String> words = Map.of(
        "ServiceLoader", "Java API that discovers and loads service implementations at runtime using META-INF/services or module-info.java",
        "JPMS", "Java Platform Module System; introduced in Java 9 to enforce strong encapsulation and explicit dependencies between modules",
        "module", "a named, self-describing set of packages with explicit dependencies declared in module-info.java",
        "encapsulation", "hiding internal implementation details so only the declared public API is accessible to other modules"
    );

    @Override
    public String getDefinition(String word) {
        return words.get(word);
    }
}