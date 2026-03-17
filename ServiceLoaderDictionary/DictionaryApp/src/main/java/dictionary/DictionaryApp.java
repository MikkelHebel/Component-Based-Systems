package dictionary;

public class DictionaryApp {

    public static void main(String[] args) {
        DictionaryService service = DictionaryService.getInstance();

        String[] lookups = { "component", "SPI", "ServiceLoader", "JPMS", "plugin", "entity", "module", "unknown" };

        for (String word : lookups) {
            System.out.println(lookup(service, word));
        }
    }

    private static String lookup(DictionaryService service, String word) {
        String definition = service.getDefinition(word);
        return definition != null
            ? word + ": " + definition
            : word + ": no definition found";
    }
}