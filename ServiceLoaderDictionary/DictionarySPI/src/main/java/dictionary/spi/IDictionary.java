package dictionary.spi;

/**
 * SPI for dictionary providers. Implementations return a definition for a
 * known word, or {@code null} if the word is not in their vocabulary.
 * Multiple providers can coexist; {@link dictionary.DictionaryService} queries
 * them in load order and returns the first non-null result.
 */
public interface IDictionary {
    /**
     * Returns the definition of {@code word}, or {@code null} if unknown.
     *
     * @param word the word to look up
     * @return definition string, or {@code null} if this provider does not know the word
     */
    String getDefinition(String word);
}