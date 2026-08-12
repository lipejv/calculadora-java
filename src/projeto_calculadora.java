import java.util.Scanner;


public class projeto_calculadora {
    static Scanner obj = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===============================");
        System.out.println("   Simple Calculator");
        System.out.println("===============================");

        int loop = 0;
        boolean parar = true;
        while (parar) {
            if (loop == 1) {
                break;
            } else {
                int option = option();
                boolean divZero = true;

                if (option == 5) {
                    System.out.println("Thank you for using the calculator! See you next time.");
                    break;
                } else if (option < 1 || option > 4) {
                    System.out.println("Invalid input. Please try again.");
                } else {
                    System.out.print("Enter the first number: ");
                    double number1 = obj.nextDouble();
                    obj.nextLine();
                    System.out.print("Enter the second number: ");
                    double number2 = obj.nextDouble();
                    obj.nextLine();
                    switch (option) {
                        case 1:
                            double calc1 = number1 + number2;
                            if (calc1 % 1 == 0) {
                                System.out.printf("Result: %.0f + %.0f = %d%n\n", number1, number2, (int) calc1);
                            } else {
                                if (number1 % 1 != 0) {
                                    System.out.printf("Result: %s + %.0f = %s\n", number1, number2, calc1);
                                } else {
                                    System.out.printf("Result: %.0f + %s = %s\n", number1, number2, calc1);
                                }
                            }
                            break;

                        case 2:
                            double calc2 = number1 - number2;
                            if (calc2 % 1 == 0) {
                                System.out.printf("Result: %.0f - %.0f = %d%n\n", number1, number2, (int) calc2);
                            } else {
                                if (number1 % 1 != 0 && number2 % 1 == 0) {
                                    System.out.printf("Result: %s - %.0f = %s\n", number1, number2, calc2);
                                } else if (number1 % 1 == 0 && number2 % 1 != 0) {
                                    System.out.printf("Result: %.0f - %s = %s\n", number1, number2, calc2);
                                } else {
                                    System.out.printf("Result: %s - %s = %s\n", number1, number2, calc2);
                                }
                            }
                            break;
                        case 3:
                            double calc3 = number1 * number2;
                            if (calc3 % 1 == 0) {
                                System.out.printf("Result: %.0f X %.0f = %d%n\n", number1, number2, (int) calc3);
                            } else {
                                if (number1 % 1 != 0 && number2 % 1 == 0) {
                                    System.out.printf("Result: %s X %.0f = %s\n", number1, number2, calc3);
                                } else if(number1 % 1 == 0 && number2 % 1 != 0) {
                                    System.out.printf("Result: %.0f X %s = %s\n", number1, number2, calc3);
                                }else{
                                    System.out.printf("Result: %s X %s = %s\n", number1, number2, calc3);
                                }
                            }
                            break;
                        case 4:
                            if (number2 == 0 || number1 == 0) {
                                System.out.println("Error: Division by zero is not allowed.\n");
                                System.out.println("Do you wish to perform another operation? (y/n): ");
                                String yerOrno = obj.next().toLowerCase();
                                if (yerOrno.equals("n")) {
                                    System.out.println("Thank you for using the calculator! See you next time.");
                                    divZero = false;
                                    loop = 1;
                                    break;
                                } else {
                                    continue;
                                }
                            } else {
                                double calc4 = number1 / number2;
                                if (calc4 % 1 == 0) {
                                    System.out.printf("Result: %.0f X %.0f = %d%n\n", number1, number2, (int) calc4);
                                } else {
                                    if (number1 % 1 != 0 && number2 % 1 == 0) {
                                        System.out.printf("Result: %s X %.0f = %s\n", number1, number2, calc4);
                                    } else if(number1 % 1 == 0 && number2 % 1 != 0) {
                                        System.out.printf("Result: %.0f X %s = %s\n", number1, number2, calc4);
                                    }else{
                                        System.out.printf("Result: %s X %s = %s\n", number1, number2, calc4);
                                    }
                                }
                                break;
                            }
                    }
                    if (loop == 0) {
                        if (divZero) {
                            while (parar) {
                                System.out.print("Do you want to perform another operation? (y/n): ");
                                String yerOrno = obj.next().toLowerCase();

                                if (yerOrno.equals("n")) {
                                    System.out.println("Thank you for using the calculator! See you next time.");
                                    parar = false;
                                    break;
                                } else if (yerOrno.equals("y")) {
                                    break;
                                }else{
                                    System.out.println("Invalid response. Please type 'y' for yes or 'n' for no.\n");
                                }

                            }
                        }
                    }
                }
            }
        }
    }

    public static int option() {
        System.out.println("Select an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        System.out.print("Option: ");
        int option = obj.nextInt();
        return option;
    }
}


