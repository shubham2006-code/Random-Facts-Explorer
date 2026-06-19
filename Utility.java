
public final class Utility {

    private static final String LINE_SEPARATOR = "=".repeat(41);
    private static final String SECTION_SEPARATOR = "-".repeat(41);

 
    private Utility() {
    }

    public static void printWelcomeBanner() {
        System.out.println(LINE_SEPARATOR);
        System.out.println(centerText("SMART CAT FACTS"));
        System.out.println(LINE_SEPARATOR);
    }

   
    public static void printSectionDivider() {
        System.out.println(SECTION_SEPARATOR);
    }


    public static void printFact(CatFact fact) {
        printSectionDivider();
        System.out.println("Random Cat Fact");
        System.out.println(wrapText(fact.getFact(), 60));
        System.out.println("Fact Length : " + fact.getLength() + " characters");
        printSectionDivider();
    }


    public static void printMenu() {
        System.out.println("1. Fetch Another Fact");
        System.out.println("2. Exit");
        System.out.print("Choose an option (1 or 2): ");
    }

  
    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

   
    private static String wrapText(String text, int width) {
        StringBuilder wrapped = new StringBuilder();
        StringBuilder currentLine = new StringBuilder();

        for (String word : text.split(" ")) {
            if (currentLine.length() + word.length() + 1 > width) {
                wrapped.append(currentLine.toString().trim()).append(System.lineSeparator());
                currentLine.setLength(0);
            }
            currentLine.append(word).append(" ");
        }
        wrapped.append(currentLine.toString().trim());

        return wrapped.toString();
    }

    
    private static String centerText(String text) {
        int padding = (LINE_SEPARATOR.length() - text.length()) / 2;
        return " ".repeat(Math.max(padding, 0)) + text;
    }
}