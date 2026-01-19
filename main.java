import java.util.Scanner;

class Country {
    String name;
    int rating1;
    int rating2;
    int rating3;
    int maxPoints;

}

class cyclingRelay {
    public static void main(String[] param) {
        counrtyDetails();
        return;
    }

    // create a country record and set the feilds with the given values
    // returning the completed record value
    //
    public static Country createCountry(String given_name, int given_foundRating1, int given_foundRating2,
            int given_foundRating3, int given_maxPoints) {
        Country c = new Country();

        c.name = given_name;
        c.maxPoints = given_maxPoints;
        c.rating1 = 5;
        c.rating2 = 5;
        c.rating3 = 5;

        return c;
    }

    // Collects user input, Builds country record, Updates ratings, Prints final
    // message
    //
    public static void counrtyDetails() {
        int foundMaxPoints = askMaxPoints();
        String foundName = askName();
        int[] foundRatings = ratings();

        // Create country with initial ratings set to 5 (unrated and not legal)
        Country country = createCountry(foundName, foundRatings[0], foundRatings[1], foundRatings[2], foundMaxPoints);

        // Use setRatings accessor method to set the disability ratings
        setRatings(country, foundRatings[0], foundRatings[1], foundRatings[2]);

        printFinalMessage(country);
    }

    // Asks the user for the race's maximum allowed points and validates the input.
    //
    public static int askMaxPoints() {
        int answer;
        answer = inputInt("What is the point limit for the relay?");

        while (answer < 3) {
            System.out.println("This is not a valid input. Enter a value >=3");
            answer = inputInt("What is the point limit for the relay?");
        }

        return answer;
    }

    // Asks the user for a country name and ensures it isn’t blank.
    //
    public static String askName() {
        String answer;
        answer = inputString("whats the name of the country?");

        while (answer.isEmpty() || answer.equals("\"\"")) {
            System.out.println("This is not a valid input. Enter a name");
            answer = inputString("whats the name of the country");
        }
        return answer;

    }

    // Collects three disability ratings from the user, validating each one (1–5).
    //
    public static int[] ratings() {
        final int TEST_NUMBER = 3;
        int[] foundRatings = new int[TEST_NUMBER];
        for (int i = 0; i <= 2; i++) {
            int scores;
            scores = inputInt("What is the disablity rating of cyclist " + (i + 1) + "?");

            while (!(scores >= 1 && scores <= 5)) {
                System.out.println("This is not a valid input. Enter a value >=1 & <=5");
                scores = inputInt("What is the disablity rating of cyclist " + (i + 1) + "?");
            }

            foundRatings[i] = scores;
        }

        return foundRatings;
    }

    // Sets the disability ratings for a country object
    //
    public static void setRatings(Country c, int rating1, int rating2, int rating3) {
        c.rating1 = rating1;
        c.rating2 = rating2;
        c.rating3 = rating3;
    }

    // Prints the final message for a country
    //
    public static void printFinalMessage(Country c) {
        int total = c.rating1 + c.rating2 + c.rating3;
        int maxPoints = c.maxPoints;
        String name = c.name;

        String message = name + " has cyclists with ratings D" + c.rating1 + ", D" + c.rating2 + ", and D" + c.rating3;

        if (total <= maxPoints) {
            message += ". This is legal for a " + maxPoints + " point race.";
        } else {
            message += ". This is not legal for a " + maxPoints + " point race.";
        }

        System.out.println(message);
    }

    // Prints a message and returns the user's text input.
    //
    public static String inputString(String message) {
        Scanner scanner = new Scanner(System.in);
        String answer;

        System.out.println(message);
        answer = scanner.nextLine();
        return answer;
    }

    // Prints a message and returns the user's integer input.
    //
    public static int inputInt(String message) {
        Scanner scanner = new Scanner(System.in);
        int answer;

        System.out.println(message);
        answer = Integer.parseInt(scanner.nextLine());
        return answer;
    }

}