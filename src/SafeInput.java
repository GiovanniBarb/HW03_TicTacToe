import java.util.Scanner;

public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();
                valid = true;
            } else {
                System.out.println("Invalid Input");
                pipe.nextLine();
            }

        }
        return retInt;

    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                valid = true;
            } else {
                System.out.println("Invalid Input");
                pipe.nextLine();
            }

        }
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();

                if (retInt >= low && retInt <= high) {
                    valid = true;
                } else {
                    System.out.println("Number is outside the range!");
                }
            } else {
                System.out.println("Invalid input");
                pipe.nextLine();
            }
        }
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                if (retDouble >= low && retDouble <= high) {
                    valid = true;
                } else {
                    System.out.println("Number is outside the range!");
                }
            } else {
                System.out.println("Invalid input");
                pipe.nextLine();
            }
        }
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retYN = false;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt + "Y/N ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("Yes")) {
                valid = true;
                retYN = true;
            } else if (response.equalsIgnoreCase("N") || response.equalsIgnoreCase("No")) {
                valid = true;
                retYN = false;
            } else {
                System.out.println("Invalid input");
            }
        }
        return retYN;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt + ": ");

            if (pipe.hasNext(regEx)) {
                retString = pipe.next();
                pipe.nextLine();
                valid = true;
            } else {
                System.out.println("Invalid input");
                pipe.nextLine();
            }
        }
        return retString;
    }
}
