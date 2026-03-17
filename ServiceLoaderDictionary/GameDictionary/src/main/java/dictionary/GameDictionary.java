package dictionary;

import dictionary.spi.IDictionary;
import java.util.Map;

public class GameDictionary implements IDictionary {

    private final Map<String, String> words = Map.of(
        "component", "a self-contained unit with a defined interface; can be deployed and replaced independently",
        "plugin", "a component that extends a host application without modifying it",
        "SPI", "Service Provider Interface; a set of interfaces a provider must implement to plug into a framework",
        "entity", "a game object identified by a unique ID; holds data but no behaviour"
    );

    @Override
    public String getDefinition(String word) {
        return words.get(word);
    }
}