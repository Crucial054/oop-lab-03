import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Path dictionary = Path.of(args.length > 0 ? args[0] : "src/dictionary.txt");

        DictionaryTree tree;
        try {
            tree = DictionaryLoader.load(dictionary);
        } catch (InvalidFileFormatException | FileReadException e) {
            System.err.println("[ошибка] " + e.getMessage());
            //e.getCause().printStackTrace();
            return;
        }

        Translator translator = new Translator(tree);
        System.out.println("=== Переводчик ===");
        System.out.println("Пустая строка — выход.");

        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isBlank()) {
                break;
            }
            System.out.println("> " + line);
            System.out.println("Перевод: " + translator.translate(line));
        }
        System.out.println("Готово.");
    }
}