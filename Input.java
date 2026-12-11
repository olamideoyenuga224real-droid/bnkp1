import java.util.Scanner;

/** One shared Scanner for System.in (several Scanners on the same stream can swallow input). */
public class Input {
    private static final Scanner SCANNER = new Scanner(System.in);

    /** Returns the next line, trimmed, or null if input has ended. */
    public static String readLine() {
        return SCANNER.hasNextLine() ? SCANNER.nextLine().trim() : null;
    }

    /** Returns an int, -1 for bad input, and 0 (quit) if input has ended. */
    public static int readInt() {
        String line = readLine();
        if (line == null) return 0;
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
