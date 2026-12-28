package Programcode;
import java.util.Scanner;
import java.util.ArrayList;
public class command {
    public static Scanner input = new Scanner(System.in);

    public static class Category {
        public String name;         // name is the category's own name
        public Category parent;     // Stores the parent category (Which can be considered the main category) if this category is a subcategory. Otherwise, null.
        public ArrayList<Category> subcategories = new ArrayList<Category>();   // Stores subcategory that belongs under the main category
        public ArrayList<String> items = new ArrayList<String>();       // Stores location items as string under the category (Regardless of whether its sub or main category) 

        // Constructor definition for creating the main category
        public Category(String name) {
            this.name = name;
            this.parent = null;
        }

        // Constructor definition for creating the subcategory 
        public Category(String name, Category parent) {
            this.name = name;
            this.parent = parent;
        }

        // if the category is a subcategory, then they must belong and assigned to the parent category
        public boolean isSubcategory() {
            return this.parent != null;
        }
    }

    // Stores the information saved for each person in a portfolio.
    public static class PortfolioEntry {
        public String name;
        public int age;
        public String relationship;
        public String notes;

        public PortfolioEntry(String name, int age, String relationship, String notes) {
            this.name = name;
            this.age = age;
            this.relationship = relationship;
            this.notes = notes;
        }
    }

    // Stores all main categories created by the user.
    public static ArrayList<Category> categories = new ArrayList<Category>();
    // Stores the names of the categories.
    public static ArrayList<String> names = new ArrayList<String>();
    // Stores the item lists connected to each main category.
    public static ArrayList<ArrayList<String>> lists = new ArrayList<ArrayList<String>>();
    // Stores all people saved in the portfolio.
    public static ArrayList<PortfolioEntry> portfolios = new ArrayList<PortfolioEntry>();
    // Stores the user's own profile. It stays null until a profile is created.
    public static PortfolioEntry userProfile = null;

    // Combines the main categories and their subcategories into one list.
    public static ArrayList<Category> getAllCategories() {
        ArrayList<Category> result = new ArrayList<Category>();
        for (Category cat : categories) {
            result.add(cat);
            for (Category sub : cat.subcategories) {
                result.add(sub);
            }
        }
        return result;
    }

    // Checks whether a category or location already uses the given name.
    public static boolean isNameTaken(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        // Removes extra spaces before comparing names.
        String clean = name.trim();
        for (Category cat : categories) {
            if (cat.name.equalsIgnoreCase(clean)) {
                return true;
            }
            for (Category sub : cat.subcategories) {
                if (sub.name.equalsIgnoreCase(clean)) {
                    return true;
                }
                for (String item : sub.items) {
                    // Gets the item name after the location and name are separated by "; ".
            String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                    if (itemname.equalsIgnoreCase(clean)) {
                        return true;
                    }
                }
            }
            for (String item : cat.items) {
                String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                if (itemname.equalsIgnoreCase(clean)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Keeps asking for a name until the user enters one that is not already used.
    public static String promptUniqueName() {
        while (true) {
            System.out.println("Name?");
            String name = input.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Try again.");
                continue;
            }
            if (isNameTaken(name)) {
                System.out.println("==========================================");
                System.out.println("A category or location with the name \"" + name + "\" already exists! Try another name.");
                System.out.println("==========================================");
                continue;
            }
            return name;
        }
    }

    // Finds a category using its displayed number, ID, or name.
    public static Category findCategoryByIdOrIndex(String inputStr) {
        if (inputStr == null || inputStr.trim().isEmpty()) {
            return null;
        }
        String cleaned = inputStr.trim();
        if (cleaned.endsWith("/")) {
            cleaned = cleaned.substring(0, cleaned.length() - 1).trim();
        }

        // Creates a numbered list so categories can also be found by their overall position.
        ArrayList<Category> sequentialList = new ArrayList<Category>();
        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            String catId = String.valueOf(i + 1);
            if (cleaned.equals(catId) || cleaned.equalsIgnoreCase(cat.name)) {
                return cat;
            }
            sequentialList.add(cat);

            for (int s = 0; s < cat.subcategories.size(); s++) {
                Category sub = cat.subcategories.get(s);
                String subId = (i + 1) + "." + (s + 1);
                if (cleaned.equals(subId) || cleaned.equalsIgnoreCase(sub.name)) {
                    return sub;
                }
                sequentialList.add(sub);
            }
        }

        try {
            int seqIdx = Integer.parseInt(cleaned) - 1;
            if (seqIdx >= 0 && seqIdx < sequentialList.size()) {
                return sequentialList.get(seqIdx);
            }
        } catch (NumberFormatException e) {
            // Not an integer index
        }

        return null;
    }

    // Displays all categories, subcategories, and their locations with their IDs.
    public static void printCategoryList() {
        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            System.out.println((i + 1) + "/ " + cat.name);
            
            int itemIndex = 0;

            for (int s = 0; s < cat.subcategories.size(); s++) {
                Category sub = cat.subcategories.get(s);
                System.out.println("      " + (i + 1) + "." + (s + 1) + "/ " + sub.name);
                for (int j = 0; j < sub.items.size(); j++) {
                    char letter = (char) ('a' + itemIndex++);
                    String item = sub.items.get(j);
                    String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                    System.out.println("             " + (i + 1) + letter + "/ " + itemname);
                }
            }

            for (int j = 0; j < cat.items.size(); j++) {
                char letter = (char) ('a' + itemIndex++);
                String item = cat.items.get(j);
                String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                System.out.println("      " + (i + 1) + letter + "/ " + itemname);
            }
        }
    }

    // Displays the command menu and returns the command entered by the user.
    public static String print() {
        System.out.println("==========================================");
        System.out.println("Command list:");
        System.out.println("1. /mkcat");
        System.out.println("2. /mkloc");
        System.out.println("3. /open");
        System.out.println("4. /list");
        System.out.println("5. /search");
        System.out.println("6. /portfolio");
        System.out.println("7. /user");
        System.out.println("8. /quit");
        System.out.println("==========================================");
        System.out.print("Command: ");
        return input.nextLine().trim();
    }

    // Allows the user to create a new main category or add a subcategory.
    public static void mkcat() {
        if (categories.isEmpty()) {
            System.out.println("==========================================");
            String name = promptUniqueName();
            Category newCat = new Category(name);
            categories.add(newCat);
            names.add(name);
            lists.add(newCat.items);
            return;
        }

        boolean choosing = true;
        while (choosing) {
            System.out.println("==========================================");
            System.out.println("Do you want to create a new category or add a sub-category?");
            System.out.println("1. Create a new category");
            System.out.println("2. Add a sub-category to an existing category");
            System.out.print("Choice: ");
            String ans = input.nextLine().trim();

            if (ans.equals("1")) {
                System.out.println("==========================================");
                String name = promptUniqueName();
                Category newCat = new Category(name);
                categories.add(newCat);
                names.add(name);
                lists.add(newCat.items);
                choosing = false;
            } else if (ans.equals("2")) {
                addSubCategoryFlow();
                choosing = false;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again");
            }
        }
    }

    // Lets the user choose a main category and create a subcategory under it.
    public static void addSubCategoryFlow() {
        boolean ask = true;
        while (ask) {
            System.out.println("==========================================");
            System.out.println("Which category do you want to add a sub-category in?");
            ArrayList<Category> allCats = getAllCategories();
            for (int i = 0; i < allCats.size(); i++) {
                Category cat = allCats.get(i);
                if (cat.isSubcategory()) {
                    System.out.println((i + 1) + ". " + cat.name + " (sub-category of " + cat.parent.name + ")");
                } else {
                    System.out.println((i + 1) + ". " + cat.name);
                }
            }
            System.out.print("Category number: ");
            String choiceStr = input.nextLine().trim();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr) - 1;
            } catch (NumberFormatException e) {
                choice = -1;
            }

            if (choice >= 0 && choice < allCats.size()) {
                Category selected = allCats.get(choice);
                if (selected.isSubcategory()) {
                    // Tried 3rd degree!
                    handleThirdDegreeAttempt();
                    ask = false;
                } else {
                    System.out.println("==========================================");
                    String name = promptUniqueName();
                    Category subCat = new Category(name, selected);
                    selected.subcategories.add(subCat);
                    ask = false;
                }
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again");
            }
        }
    }

    // Handles the attempt to create a subcategory under another subcategory.
    public static void handleThirdDegreeAttempt() {
        boolean showThirdDegreeMsg = true;
        while (true) {
            System.out.println("==========================================");
            if (showThirdDegreeMsg) {
                System.out.println("It is not possible to add a 3rd degree category! Only 2nd degree is allowed.");
                System.out.println("==========================================");
            }
            System.out.println("Which category do you want to add a sub-category in or do you want to create a new one?");
            System.out.println("1. Create a new category");
            ArrayList<Category> allCats = getAllCategories();
            for (int i = 0; i < allCats.size(); i++) {
                Category cat = allCats.get(i);
                if (cat.isSubcategory()) {
                    System.out.println((i + 2) + ". " + cat.name + " (sub-category of " + cat.parent.name + ")");
                } else {
                    System.out.println((i + 2) + ". " + cat.name);
                }
            }
            System.out.print("Choice: ");
            String choiceStr = input.nextLine().trim();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                choice = -1;
            }

            if (choice == 1) {
                System.out.println("==========================================");
                String name = promptUniqueName();
                Category newCat = new Category(name);
                categories.add(newCat);
                names.add(name);
                lists.add(newCat.items);
                return;
            } else if (choice >= 2 && choice <= allCats.size() + 1) {
                Category selected = allCats.get(choice - 2);
                if (selected.isSubcategory()) {
                    showThirdDegreeMsg = true;
                    continue;
                } else {
                    System.out.println("==========================================");
                    String name = promptUniqueName();
                    Category subCat = new Category(name, selected);
                    selected.subcategories.add(subCat);
                    return;
                }
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again.");
                showThirdDegreeMsg = false;
            }
        }
    }

    // Adds a location item to a category or subcategory selected by the user.
    public static void location() {
        if (categories.isEmpty()) {
            System.out.println("==========================================");
            System.out.println("Create a category first using /mkcat");
            System.out.println("==========================================");
            return;
        }
        boolean ask = true;
        while (ask) {
            System.out.println("==========================================");
            System.out.println("Which category do you want to put this in?");
            printCategoryList();
            System.out.print("Category number: ");
        
            String choiceStr = input.nextLine().trim();
            Category selected = findCategoryByIdOrIndex(choiceStr);

            if (selected != null) {
                String name = promptUniqueName();
                
                System.out.println("Location?");
                String location = input.nextLine().trim();
                
                selected.items.add(location + "; " + name);
                System.out.println("Saved!");
                ask = false;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again."); 
            }
        }
    }

    // Lets the user select and open one of the main categories.
    public static void open() {
        if (categories.isEmpty()) {
            System.out.println("==========================================");
            System.out.println("No categories created yet. Create one first using /mkcat.");
            return;
        }

        boolean askCat = true;
        while (askCat) {
            System.out.println("==========================================");
            System.out.println("Which category do you want to open?");
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i).name);
            }
            System.out.print("Category number: ");
            String choiceStr = input.nextLine().trim();
            int catChoice = -1;
            try {
                catChoice = Integer.parseInt(choiceStr) - 1;
            } catch (NumberFormatException e) {
                catChoice = -1;
            }

            if (catChoice >= 0 && catChoice < categories.size()) {
                Category selectedCat = categories.get(catChoice);
                openCategory(selectedCat);
                askCat = false;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again.");
            }
        }
    }

    // Displays the subcategories or locations inside the selected main category.
    public static void openCategory(Category selectedCat) {
        boolean hasSubs = !selectedCat.subcategories.isEmpty();
        boolean hasItems = !selectedCat.items.isEmpty();

        if (!hasSubs && !hasItems) {
            System.out.println("==========================================");
            System.out.println("This category has no subcategories or locations.");
            return;
        }

        if (hasSubs && !hasItems) {
            boolean askSub = true;
            while (askSub) {
                System.out.println("==========================================");
                System.out.println("Which subcategory in that category?");
                for (int i = 0; i < selectedCat.subcategories.size(); i++) {
                    System.out.println((i + 1) + ". " + selectedCat.subcategories.get(i).name);
                }
                System.out.print("Subcategory number: ");
                String choiceStr = input.nextLine().trim();
                int subChoice = -1;
                try {
                    subChoice = Integer.parseInt(choiceStr) - 1;
                } catch (NumberFormatException e) {
                    subChoice = -1;
                }

                if (subChoice >= 0 && subChoice < selectedCat.subcategories.size()) {
                    Category selectedSub = selectedCat.subcategories.get(subChoice);
                    openSubcategory(selectedSub);
                    askSub = false;
                } else {
                    System.out.println("==========================================");
                    System.out.println("Invalid response. Try again.");
                }
            }
        } else if (!hasSubs && hasItems) {
            boolean askItem = true;
            while (askItem) {
                System.out.println("==========================================");
                System.out.println("Which location in that category?");
                for (int i = 0; i < selectedCat.items.size(); i++) {
                    String item = selectedCat.items.get(i);
                    String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                    System.out.println((i + 1) + ". " + itemname);
                }
                System.out.print("Location number: ");
                String choiceStr = input.nextLine().trim();
                int itemChoice = -1;
                try {
                    itemChoice = Integer.parseInt(choiceStr) - 1;
                } catch (NumberFormatException e) {
                    itemChoice = -1;
                }

                if (itemChoice >= 0 && itemChoice < selectedCat.items.size()) {
                    displayItem(selectedCat.items.get(itemChoice));
                    askItem = false;
                } else {
                    System.out.println("==========================================");
                    System.out.println("Invalid response. Try again.");
                }
            }
        } else {
            boolean askBoth = true;
            while (askBoth) {
                System.out.println("==========================================");
                System.out.println("Which subcategory in that category (or location)?");
                int optionNum = 1;
                System.out.println("Subcategories:");
                for (int i = 0; i < selectedCat.subcategories.size(); i++) {
                    System.out.println("  " + optionNum + ". " + selectedCat.subcategories.get(i).name);
                    optionNum++;
                }
                System.out.println("Locations:");
                for (int i = 0; i < selectedCat.items.size(); i++) {
                    String item = selectedCat.items.get(i);
                    String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                    System.out.println("  " + optionNum + ". " + itemname);
                    optionNum++;
                }
                System.out.print("Choice: ");
                String choiceStr = input.nextLine().trim();
                int choice = -1;
                try {
                    choice = Integer.parseInt(choiceStr);
                } catch (NumberFormatException e) {
                    choice = -1;
                }

                        // Counts the options so the program can tell whether the user chose a subcategory or location.
                int subCount = selectedCat.subcategories.size();
                int itemCount = selectedCat.items.size();

                if (choice >= 1 && choice <= subCount) {
                    Category selectedSub = selectedCat.subcategories.get(choice - 1);
                    openSubcategory(selectedSub);
                    askBoth = false;
                } else if (choice > subCount && choice <= subCount + itemCount) {
                    String selectedItem = selectedCat.items.get(choice - subCount - 1);
                    displayItem(selectedItem);
                    askBoth = false;
                } else {
                    System.out.println("==========================================");
                    System.out.println("Invalid response. Try again.");
                }
            }
        }
    }

    // Displays the locations saved inside the selected subcategory.
    public static void openSubcategory(Category sub) {
        if (sub.items.isEmpty()) {
            System.out.println("==========================================");
            System.out.println("This subcategory has no locations.");
            return;
        }

        boolean askLoc = true;
        while (askLoc) {
            System.out.println("==========================================");
            System.out.println("Which location in " + sub.name + "?");
            for (int i = 0; i < sub.items.size(); i++) {
                String item = sub.items.get(i);
                String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                System.out.println((i + 1) + ". " + itemname);
            }
            System.out.print("Location number: ");
            String choiceStr = input.nextLine().trim();
            int locChoice = -1;
            try {
                locChoice = Integer.parseInt(choiceStr) - 1;
            } catch (NumberFormatException e) {
                locChoice = -1;
            }

            if (locChoice >= 0 && locChoice < sub.items.size()) {
                displayItem(sub.items.get(locChoice));
                askLoc = false;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again.");
            }
        }
    }

    // Separates and displays the name and location information of an item.
    public static void displayItem(String item) {
        String location = "";
        String name = "";
        if (item.contains("; ")) {
            String[] parts = item.split("; ", 2);
            location = parts[0];
            name = parts[1];
        } else {
            name = item;
            location = "Unknown";
        }

        System.out.println("==========================================");
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
    }

    // Displays the full category and location list.
    public static void list() {
        System.out.println("==========================================");
        if (categories.isEmpty()) {
            System.out.println("No categories created yet. Create one first!");
        } else {
            printCategoryList();
        }
    }

    // Stores a search result together with its match score and original order.
    private static class SearchResult {
        String display;
        int score;
        int order;

        SearchResult(String display, int score, int order) {
            this.display = display;
            this.score = score;
            this.order = order;
        }
    }

    // Splits text into individual words and also separates camelCase words.
    private static ArrayList<String> splitWords(String text) {
        ArrayList<String> words = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                if (current.length() > 0) {
                    words.add(current.toString().toLowerCase());
                    current.setLength(0);
                }
            } else {
                if (current.length() > 0 && Character.isUpperCase(c)
                        && Character.isLowerCase(text.charAt(i - 1))) {
                    words.add(current.toString().toLowerCase());
                    current.setLength(0);
                }
                current.append(c);
            }
        }
        if (current.length() > 0) {
            words.add(current.toString().toLowerCase());
        }
        return words;
    }

    // Checks whether the query's letters appear in order and close together in a word.
    private static boolean isCompactSubsequence(String word, String query) {
        // Tracks the next character in the query that needs to be matched.
        int qi = 0;
        int firstMatch = -1;
        int lastMatch = -1;
        for (int wi = 0; wi < word.length() && qi < query.length(); wi++) {
            if (word.charAt(wi) == query.charAt(qi)) {
                if (firstMatch == -1) {
                    firstMatch = wi;
                }
                lastMatch = wi;
                qi++;
            }
        }
        if (qi < query.length()) {
            return false;
        }
        return (lastMatch - firstMatch + 1) <= query.length() * 2 + 1;
    }

    // Calculates how many character changes are needed to turn one string into another.
    private static int editDistance(String a, String b) {
        // Stores the minimum edit distance for each pair of string positions.
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= b.length(); j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                // Matching characters cost nothing; different characters require one change.
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(
                    Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                    dp[i - 1][j - 1] + cost
                );
                if (i > 1 && j > 1 && a.charAt(i - 1) == b.charAt(j - 2)
                        && a.charAt(i - 2) == b.charAt(j - 1)) {
                    dp[i][j] = Math.min(dp[i][j], dp[i - 2][j - 2] + 1);
                }
            }
        }
        return dp[a.length()][b.length()];
    }

    // Gives a score based on how closely the text matches the search query.
    public static int scoreMatch(String text, String query) {
        if (text == null || query == null) {
            return 0;
        }
        String t = text.trim().toLowerCase();
        String q = query.trim().toLowerCase();
        if (t.isEmpty() || q.isEmpty()) {
            return 0;
        }

        if (t.equals(q)) {
            return 100;
        }
        if (t.startsWith(q)) {
            return 90;
        }

        ArrayList<String> words = splitWords(text);
        for (String w : words) {
            if (w.startsWith(q)) {
                return 80;
            }
        }

        if (q.length() == 1) {
            return t.contains(q) ? 10 : 0;
        }

        if (t.contains(q)) {
            return 70;
        }

        String[] queryTokens = q.split("\\s+");
        if (queryTokens.length > 1) {
            boolean allMatched = true;
            for (String token : queryTokens) {
                if (!t.contains(token)) {
                    allMatched = false;
                    break;
                }
            }
            if (allMatched) {
                return 60;
            }
        }

        if (q.length() >= 3) {
            if (isCompactSubsequence(t.replaceAll("\\s+", ""), q)) {
                return 50;
            }
            for (String w : words) {
                if (isCompactSubsequence(w, q)) {
                    return 50;
                }
            }

            // Check initials for multi-word names (e.g. "lrw" -> "Living Room Window")
            if (words.size() > 1) {
                StringBuilder initials = new StringBuilder();
                for (String w : words) {
                    if (!w.isEmpty()) {
                        initials.append(w.charAt(0));
                    }
                }
                if (initials.toString().startsWith(q)) {
                    return 55;
                }
            }

            // Allows a small number of typing mistakes, depending on the query length.
            int maxDist = (q.length() <= 5) ? 1 : 2;
            if (Math.abs(t.length() - q.length()) <= maxDist) {
                int dist = editDistance(t, q);
                if (dist <= maxDist) {
                    return 45 - dist * 5;
                }
            }
            for (String w : words) {
                if (w.length() >= 2 && Math.abs(w.length() - q.length()) <= maxDist) {
                    int dist = editDistance(w, q);
                    if (dist <= maxDist) {
                        return 45 - dist * 5;
                    }
                }
            }
        }

        return 0;
    }

    // Sorts search results from the strongest match to the weakest match.
    private static void sortResults(ArrayList<SearchResult> results) {
        results.sort((a, b) -> {
            if (b.score != a.score) {
                return Integer.compare(b.score, a.score);
            }
            return Integer.compare(a.order, b.order);
        });
    }

    // Removes weak matches when a one-character search already has strong results.
    private static void filterSingleCharFallback(ArrayList<SearchResult> results, int minStrongScore) {
        results.removeIf(r -> r.score < minStrongScore);
    }

    // Asks the user for a search term and then searches the saved information.
    public static void search() {
        System.out.println("==========================================");
        if (categories.isEmpty() && portfolios.isEmpty() && userProfile == null) {
            System.out.println("No categories, locations, or portfolios created yet.");
            return;
        }

        System.out.print("Search term: ");
        String query = input.nextLine().trim();
        search(query);
    }

    // Searches categories, locations, portfolios, and the user profile.
    public static void search(String query) {
        if (categories.isEmpty() && portfolios.isEmpty() && userProfile == null) {
            System.out.println("==========================================");
            System.out.println("No categories, locations, or portfolios created yet.");
            return;
        }
        if (query == null || query.trim().isEmpty()) {
            System.out.println("==========================================");
            System.out.println("Search term cannot be empty.");
            return;
        }
        query = query.trim();

        // Keeps results separate so each type can be displayed under its own heading.
        ArrayList<SearchResult> matchedCats = new ArrayList<SearchResult>();
        ArrayList<SearchResult> matchedSubs = new ArrayList<SearchResult>();
        ArrayList<SearchResult> matchedLocs = new ArrayList<SearchResult>();
        ArrayList<SearchResult> matchedPortfolios = new ArrayList<SearchResult>();
        ArrayList<SearchResult> matchedUser = new ArrayList<SearchResult>();

        // Keeps track of the original order when two results have the same score.
        int order = 0;
        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            int catScore = scoreMatch(cat.name, query);
            if (catScore > 0) {
                matchedCats.add(new SearchResult(cat.name + " (" + (i + 1) + "/)", catScore, order++));
            }

            for (int s = 0; s < cat.subcategories.size(); s++) {
                Category sub = cat.subcategories.get(s);
                int subScore = scoreMatch(sub.name, query);
                if (subScore > 0) {
                    matchedSubs.add(new SearchResult(
                        (i + 1) + "." + (s + 1) + "/ " + sub.name + " (in " + (i + 1) + "/ " + cat.name + ")",
                        subScore,
                        order++
                    ));
                }

                for (int j = 0; j < sub.items.size(); j++) {
                    String item = sub.items.get(j);
                    String location = item.contains("; ") ? item.split("; ", 2)[0] : "Unknown";
                    String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                    int itemScore = Math.max(
                        scoreMatch(itemname, query),
                        Math.max(scoreMatch(location, query), scoreMatch(itemname + " " + location, query))
                    );
                    if (itemScore > 0) {
                        matchedLocs.add(new SearchResult(
                            itemname + " [Location: " + location + "] (in " + (i + 1) + "." + (s + 1) + "/ " + sub.name + ")",
                            itemScore,
                            order++
                        ));
                    }
                }
            }

            for (int j = 0; j < cat.items.size(); j++) {
                String item = cat.items.get(j);
                String location = item.contains("; ") ? item.split("; ", 2)[0] : "Unknown";
                String itemname = item.contains("; ") ? item.split("; ", 2)[1] : item;
                int itemScore = Math.max(
                    scoreMatch(itemname, query),
                    Math.max(scoreMatch(location, query), scoreMatch(itemname + " " + location, query))
                );
                if (itemScore > 0) {
                    matchedLocs.add(new SearchResult(
                        itemname + " [Location: " + location + "] (in " + (i + 1) + "/ " + cat.name + ")",
                        itemScore,
                        order++
                    ));
                }
            }
        }

        for (int i = 0; i < portfolios.size(); i++) {
            PortfolioEntry p = portfolios.get(i);
            int pScore = Math.max(
                Math.max(scoreMatch(p.name, query), scoreMatch(p.relationship, query)),
                Math.max(scoreMatch(p.notes, query), scoreMatch(p.name + " " + p.relationship, query))
            );
            if (pScore > 0) {
                matchedPortfolios.add(new SearchResult(
                    p.name + " (Age: " + p.age + ", Relationship: " + p.relationship + ", Notes: " + p.notes + ")",
                    pScore,
                    order++
                ));
            }
        }

        if (userProfile != null) {
            int uScore = Math.max(
                scoreMatch(userProfile.name, query),
                Math.max(scoreMatch(userProfile.notes, query), scoreMatch(userProfile.name + " " + userProfile.notes, query))
            );
            if (uScore > 0) {
                matchedUser.add(new SearchResult(
                    userProfile.name + " (Age: " + userProfile.age + ", Notes: " + userProfile.notes + ")",
                    uScore,
                    order++
                ));
            }
        }

        if (query.length() == 1) {
            boolean hasStrong = false;
            for (SearchResult r : matchedCats) {
                if (r.score >= 80) hasStrong = true;
            }
            for (SearchResult r : matchedSubs) {
                if (r.score >= 80) hasStrong = true;
            }
            for (SearchResult r : matchedLocs) {
                if (r.score >= 80) hasStrong = true;
            }
            for (SearchResult r : matchedPortfolios) {
                if (r.score >= 80) hasStrong = true;
            }
            for (SearchResult r : matchedUser) {
                if (r.score >= 80) hasStrong = true;
            }
            if (hasStrong) {
                filterSingleCharFallback(matchedCats, 80);
                filterSingleCharFallback(matchedSubs, 80);
                filterSingleCharFallback(matchedLocs, 80);
                filterSingleCharFallback(matchedPortfolios, 80);
                filterSingleCharFallback(matchedUser, 80);
            }
        }

        sortResults(matchedCats);
        sortResults(matchedSubs);
        sortResults(matchedLocs);
        sortResults(matchedPortfolios);
        sortResults(matchedUser);

        System.out.println("==========================================");
        if (matchedCats.isEmpty() && matchedSubs.isEmpty() && matchedLocs.isEmpty()
                && matchedPortfolios.isEmpty() && matchedUser.isEmpty()) {
            System.out.println("No results found for \"" + query + "\".");
        } else {
            System.out.println("Search results for \"" + query + "\":");
            if (!matchedCats.isEmpty()) {
                System.out.println("Categories:");
                for (SearchResult c : matchedCats) {
                    System.out.println("  - " + c.display);
                }
            }
            if (!matchedSubs.isEmpty()) {
                System.out.println("Subcategories:");
                for (SearchResult s : matchedSubs) {
                    System.out.println("  - " + s.display);
                }
            }
            if (!matchedLocs.isEmpty()) {
                System.out.println("Locations:");
                for (SearchResult l : matchedLocs) {
                    System.out.println("  - " + l.display);
                }
            }
            if (!matchedPortfolios.isEmpty()) {
                System.out.println("Portfolios:");
                for (SearchResult p : matchedPortfolios) {
                    System.out.println("  - " + p.display);
                }
            }
            if (!matchedUser.isEmpty()) {
                System.out.println("User:");
                for (SearchResult u : matchedUser) {
                    System.out.println("  - " + u.display);
                }
            }
        }
    }

    // Asks for a text field and allows the user to keep its existing value when editing.
    private static String promptField(String label, String existingValue, boolean allowEmptyDefaultNone) {
        while (true) {
            if (existingValue != null) {
                System.out.println(label + " [leave blank to keep \"" + existingValue + "\"]");
            } else {
                System.out.println(label);
            }
            String val = input.nextLine().trim();
            if (val.isEmpty()) {
                if (existingValue != null) {
                    return existingValue;
                }
                if (allowEmptyDefaultNone) {
                    return "None";
                }
                System.out.println("This field cannot be empty. Try again.");
                continue;
            }
            return val;
        }
    }

    // Asks for an age and checks that the input is a valid number.
    private static int promptAge(Integer existingAge) {
        while (true) {
            if (existingAge != null) {
                System.out.println("Age? [leave blank to keep \"" + existingAge + "\"]");
            } else {
                System.out.println("Age?");
            }
            String val = input.nextLine().trim();
            if (val.isEmpty() && existingAge != null) {
                return existingAge;
            }
            try {
                int age = Integer.parseInt(val);
                if (age >= 0 && age <= 150) {
                    return age;
                }
                System.out.println("Please enter a valid age (0-150).");
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Please enter a number.");
            }
        }
    }

    // Collects the information needed to create or update a portfolio entry.
    private static PortfolioEntry promptPortfolioEntry(PortfolioEntry existing, boolean isSelf) {
        String name = promptField("Name?", existing != null ? existing.name : null, false);
        int age = promptAge(existing != null ? existing.age : null);
        String relationship = isSelf ? "" : promptField("Relationship?", existing != null ? existing.relationship : null, false);
        String notesPrompt = isSelf ? "Notes (about yourself)?" : "Notes (about you and this person)?";
        String notes = promptField(notesPrompt, existing != null ? existing.notes : null, true);
        return new PortfolioEntry(name, age, relationship, notes);
    }

    // Displays the saved information for a person or the user's profile.
    private static void displayPortfolioEntry(PortfolioEntry entry, boolean isSelf) {
        System.out.println("==========================================");
        if (isSelf) {
            System.out.println("User Profile:");
        }
        System.out.println("Name: " + entry.name);
        System.out.println("Age: " + entry.age);
        if (!isSelf) {
            System.out.println("Relationship: " + entry.relationship);
        }
        System.out.println("Notes: " + entry.notes);
    }

    // Displays the portfolio menu and lets the user add, view, or edit people.
    public static void portfolio() {
        if (portfolios.isEmpty()) {
            System.out.println("==========================================");
            PortfolioEntry entry = promptPortfolioEntry(null, false);
            portfolios.add(entry);
            System.out.println("Saved!");
            displayPortfolioEntry(entry, false);
            return;
        }

        boolean choosing = true;
        while (choosing) {
            System.out.println("==========================================");
            System.out.println("Portfolio menu:");
            System.out.println("1. Add a new person");
            System.out.println("2. View saved portfolios");
            System.out.println("3. Edit a person");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println("==========================================");
                PortfolioEntry entry = promptPortfolioEntry(null, false);
                portfolios.add(entry);
                System.out.println("Saved!");
                displayPortfolioEntry(entry, false);
                choosing = false;
            } else if (choice.equals("2")) {
                viewPortfolios();
                choosing = false;
            } else if (choice.equals("3")) {
                editPortfolio();
                choosing = false;
            } else if (choice.equals("4")) {
                choosing = false;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again.");
            }
        }
    }

    // Lets the user select a saved person and returns that person's index in the list.
    private static int selectPortfolioIndex(String heading) {
        while (true) {
            System.out.println("==========================================");
            System.out.println(heading);
            for (int i = 0; i < portfolios.size(); i++) {
                PortfolioEntry p = portfolios.get(i);
                System.out.println((i + 1) + ". " + p.name + " (" + p.relationship + ", Age " + p.age + ")");
            }
            System.out.print("Select person number (or 0 to go back): ");
            String str = input.nextLine().trim();
            int idx = -1;
            try {
                idx = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                idx = -1;
            }

            if (idx == 0) {
                return -1;
            } else if (idx >= 1 && idx <= portfolios.size()) {
                return idx - 1;
            } else {
                System.out.println("==========================================");
                System.out.println("Invalid response. Try again.");
            }
        }
    }

    // Finds and displays the portfolio entry selected by the user.
    private static void viewPortfolios() {
        int idx = selectPortfolioIndex("Saved portfolios:");
        if (idx >= 0) {
            displayPortfolioEntry(portfolios.get(idx), false);
        }
    }

    // Lets the user select a person and update their saved information.
    private static void editPortfolio() {
        int idx = selectPortfolioIndex("Which person do you want to edit?");
        if (idx >= 0) {
            System.out.println("==========================================");
            PortfolioEntry updated = promptPortfolioEntry(portfolios.get(idx), false);
            portfolios.set(idx, updated);
            System.out.println("Updated!");
            displayPortfolioEntry(updated, false);
        }
    }

    // Creates, displays, or updates the user's own profile.
    public static void user() {
        if (userProfile == null) {
            System.out.println("==========================================");
            System.out.println("Create your user profile:");
            userProfile = promptPortfolioEntry(null, true);
            System.out.println("Saved!");
            displayPortfolioEntry(userProfile, true);
            return;
        }

        displayPortfolioEntry(userProfile, true);
        boolean asking = true;
        while (asking) {
            System.out.println("==========================================");
            System.out.println("Do you want to update your user profile? y/n");
            String yn = input.nextLine().trim();
            if (yn.equalsIgnoreCase("y") || yn.equalsIgnoreCase("yes")) {
                System.out.println("==========================================");
                userProfile = promptPortfolioEntry(userProfile, true);
                System.out.println("Updated!");
                displayPortfolioEntry(userProfile, true);
                asking = false;
            } else if (yn.equalsIgnoreCase("n") || yn.equalsIgnoreCase("no")) {
                asking = false;
            } else {
                System.out.println("Invalid response. Try again.");
            }
        }
    }
}
