package Programcode;
public class App {
    public static void main(String[] args) {
        boolean onoff = true; // Keeps the program running until the user chooses to quit

        while (onoff == true) {
            String userinput = command.print(); // Displays the command menu and gets the user's input

            // Creates a new category
            if (userinput.equalsIgnoreCase("/mkcat") || userinput.equals("1")) {
                command.mkcat();

            // Adds a location to a category
            } else if (userinput.equalsIgnoreCase("/mkloc") || userinput.equals("2")) {
                command.location();

            // Opens a category or location
            } else if (userinput.equalsIgnoreCase("/open") || userinput.equals("3")) {
                command.open();

            // Lists the available categories and locations
            } else if (userinput.equalsIgnoreCase("/list") || userinput.equals("4")) {
                command.list();

            // Starts the search function
            } else if (userinput.equalsIgnoreCase("/search") || userinput.equals("5")) {
                command.search();

            // Searches for something using the text entered after /search
            } else if (userinput.toLowerCase().startsWith("/search ")) {
                command.search(userinput.substring(8).trim());

            // Opens the portfolio menu
            } else if (userinput.equalsIgnoreCase("/portfolio") || userinput.equals("6")) {
                command.portfolio();

            // Opens the user profile
            } else if (userinput.equalsIgnoreCase("/user") || userinput.equalsIgnoreCase("user") || userinput.equals("7")) {
                command.user();

            // Starts the process of quitting the program
            } else if (userinput.equalsIgnoreCase("/quit") || userinput.equals("8")) {
                boolean Qactive = true;

                // Keeps asking until the user confirms or cancels quitting
                while (Qactive == true) {
                    String yn;
                    System.out.println("Are you sure you want to quit this program? y/n");
                    yn = command.input.nextLine().trim();

                    // Ends the program if the user confirms
                    if (yn.equalsIgnoreCase("y") || yn.equalsIgnoreCase("yes")) {
                        onoff = false;
                        Qactive = false;

                    // Returns to the command menu if the user cancels
                    } else if (yn.equalsIgnoreCase("n") || yn.equalsIgnoreCase("no")) {
                        Qactive = false;

                    // Asks again if the input is not recognized
                    } else {
                        System.out.println("Sorry, I don't recognize this command. Try again?");
                    }
                }

            // Handles commands that the program does not recognize
            } else {
                System.out.println("Sorry, I don't recognize this command. Try again?");
            }
        }

        System.out.println("Program ends"); // Lets the user know that the program has ended
    }
}