
// Number Patterns

import java.util.Scanner;

class Patterns {

    public static void main(String[] args) {
        ask();
    }

    public static void cont() {
        Scanner scn = new Scanner(System.in);
        System.out.print("Do you want to continue? (y/n): ");
        char cont = scn.next().charAt(0);
        System.out.println("\n\n\n");
        if (cont == 'y' || cont == 'Y') {
            ask();
        } else if (cont == 'n' || cont == 'N') {
            return;
        } else {
            cont();
        }
    }

    public static void ask() {
        Scanner scn = new Scanner(System.in);
        System.out.println("\n\n\n______     _   _                       \r\n" + //
                "| ___ \\   | | | |                      \r\n" + //
                "| |_/ /_ _| |_| |_ ___ _ __ _ __  ___  \r\n" + //
                "|  __/ _` | __| __/ _ \\ '__| '_ \\/ __| \r\n" + //
                "| | | (_| | |_| ||  __/ |  | | | \\__ \\ \r\n" + //
                "\\_|  \\__,_|\\__|\\__\\___|_|  |_| |_|___/ \r\n" + //
                "                                       \r\n" + //
                "                                       ");
        System.out
                .println(
                        "This is a number pattern.\n1. Static Numbers\n2. Increasing Numbers\n3. Decreasing Numbers");
        System.out.print("Please select any one(1,2,3): ");
        int choice = scn.nextInt();

        switch (choice) {
            case 1:
                stat();
                break;

            case 2:
                incr();
                break;

            case 3:
                decr();
                break;

            default:
                System.out.println("\n\n\nInvalid Input!!!!");
                ask();
        }
        cont();
    }

    public static void stat() {
        Scanner scn = new Scanner(System.in);
        System.out.println(
                "\n\n\nYou have selected Static Number Patterns:\n1. Pyramid\n2. Sand Clock\n3. Right ANgle Triangle\n4. Reverse Right Angle Pyramid");
        System.out.print("Please select any one option(1,2,3,4): ");
        int choice1 = scn.nextInt();
        if (choice1 == 1) {
            pyramid();
        } else if (choice1 == 2) {
            sandClock();
        } else if (choice1 == 3) {
            rightTriangle();
        } else if (choice1 == 4) {
            reverseRightTriangle();
        } else {
            System.out.println("Incorrect Choice!!!");
            stat();
        }
    }

    public static void incr() {
        Scanner scn = new Scanner(System.in);
        System.out.println(
                "\n\n\nYou have selected Increasing Number Patterns:\n1. Pyramid\n2. Sand Clock\n3. Right ANgle Triangle\n4. Reverse Right Angle Pyramid");
        System.out.print("Please select any one option(1,2,3,4): ");
        int choice2 = scn.nextInt();
        if (choice2 == 1) {
            iPyramid();
        } else if (choice2 == 2) {
            iSandClock();
        } else if (choice2 == 3) {
            iRightTriangle();
        } else if (choice2 == 4) {
            iReverseRightTriangle();
        } else {
            System.out.println("Incorrect Choice!!!");
            incr();
        }
    }

    public static void decr() {
        Scanner scn = new Scanner(System.in);
        System.out.println(
                "\n\n\nYou have selected Decreasing Number Patterns:\n1. Pyramid\n2. Sand Clock\n3. Right ANgle Triangle\n4. Reverse Right Angle Pyramid");
        System.out.print("Please select any one option(1,2,3,4): ");
        int choice3 = scn.nextInt();
        if (choice3 == 1) {
            dPyramid();
        } else if (choice3 == 2) {
            dSandClock();
        } else if (choice3 == 3) {
            dRightTriangle();
        } else if (choice3 == 4) {
            dReverseRightTriangle();
        } else {
            System.out.println("Incorrect Choice!!!");
            decr();
        }
    }

    public static void pyramid() {
        System.out.println("\n\n\nYou have selected static number pyramid");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void sandClock() {
        System.out.println("\n\n\nYou have selected static number sand clock");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void rightTriangle() {
        System.out.println("\n\n\nYou have selected static number right angled triangle");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void reverseRightTriangle() {
        System.out.println("\n\n\nYou have selected static number reverse right angled triangle");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void iPyramid() {
        System.out.println("\n\n\nYou have selected increasing number pyramid");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void iSandClock() {
        System.out.println("\n\n\nYou have selected increasing number sand clock");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void iRightTriangle() {
        System.out.println("\n\n\nYou have selected increasing number right angled triangle");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void iReverseRightTriangle() {
        System.out.println("\n\n\nYou have selected increasing number reverse right angled triangle");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void dPyramid() {
        System.out.println("\n\n\nYou have selected decreasing number pyramid");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 5; j >= 6 - i; j--) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void dSandClock() {
        System.out.println("\n\n\nYou have selected decreasing number sand clock");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 5; j >= 6 - i; j--) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 5; j >= 6 - i; j--) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void dRightTriangle() {
        System.out.println("\n\n\nYou have selected decreasing number right angled triangle");
        for (int i = 5; i >= 1; i--) {
            for (int j = 5; j >= i; j--) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }

    public static void dReverseRightTriangle() {
        System.out.println("\n\n\nYou have selected decreasing number reverse right angled triangle");
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= i; j--) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }
}