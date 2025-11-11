
class StarPatterns {
    public static void main(String[] args) {

        System.out.println("Square");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*  ");
            }
            System.out.print("\n");
        }

        System.out.println("\n\n\n");
        System.out.println("Square Border");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 1 || i == 5 || j == 5) {
                    System.out.print("*  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println(" ");
        }

        System.out.println("\n\n\n");
        System.out.println("Rectangle");
        System.out.println("\n");
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*  ");
            }
            System.out.print("\n");
        }

        System.out.println("\n\n\n");
        System.out.println("Rectangle Border");
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 1 || i == 10 || j == 5) {
                    System.out.print("*  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println(" ");
        }

        System.out.println("\n\n\n");
        System.out.println("Right Angle Triangle");
        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j % i != 0; j++) {
                System.out.print("*  ");
            }
            System.out.print("\n");
        }

        System.out.println("\n\n\n");
        System.out.println("Reversed Right Angle Triangle");
        for (int i = 6; i >= 1; i--) {
            for (int j = 1; j % i != 0; j++) {
                System.out.print("*  ");
            }
            System.out.print("\n");
        }

    }
}