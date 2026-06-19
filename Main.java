import java.util.Scanner;


public class Main{

    public static void main(String[] args) {
        ApiService apiService = new ApiService();
        Scanner scanner = new Scanner(System.in);

        Utility.printWelcomeBanner();

        boolean keepRunning = true;
        while (keepRunning) {
            fetchAndDisplayFact(apiService);
            keepRunning = promptUserToContinue(scanner);
        }

        System.out.println("Thank you for using SmartCatFacts. Goodbye!");
        scanner.close();
    }

    private static void fetchAndDisplayFact(ApiService apiService) {
        System.out.println("Fetching latest fact...");
        try {
            CatFact fact = apiService.fetchRandomFact();
            Utility.printFact(fact);
        } catch (ApiService.ApiServiceException e) {
            Utility.printError(e.getMessage());
        }
    }

   
    private static boolean promptUserToContinue(Scanner scanner) {
        while (true) {
            Utility.printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    return true;
                case "2":
                    return false;
                default:
                    Utility.printError("Invalid option. Please enter 1 or 2.");
            }
        }
    }
}