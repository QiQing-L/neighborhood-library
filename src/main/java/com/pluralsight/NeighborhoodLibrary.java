package com.pluralsight;

import java.util.Locale;
import java.util.Scanner;


public class NeighborhoodLibrary {
    private static Book[] allBooks = new Book[50];
    private static Scanner inputs = new Scanner(System.in);
    private static int numOfBooks = 20;
    private static int numOfAvailableBook = 20;
    private static int checkOutNum = numOfBooks - numOfAvailableBook;


    public static void main(String[] args) {

        // 20 Books in the allBooks array:
        allBooks[0] = new Book(1, "978-0000000001", "To Kill a Mockingbird",false,"");
        allBooks[1] = new Book(2, "978-0000000002", "1984",false,"");
        allBooks[2] = new Book(3, "978-0000000003", "The Great Gatsby",false,"");
        allBooks[3] = new Book(4, "978-0000000004", "Pride and Prejudice",false,"");
        allBooks[4] = new Book(5, "978-0000000005", "The Catcher in the Rye",false,"");
        allBooks[5] = new Book(6, "978-0000000006", "Moby-Dick",false,"");
        allBooks[6] = new Book(7, "978-0000000007", "The Hobbit",false,"");
        allBooks[7] = new Book(8, "978-0000000008", "Fahrenheit 451",false,"");
        allBooks[8] = new Book(9, "978-0000000009", "Jane Eyre",false,"");
        allBooks[9] = new Book(10, "978-0000000010", "Brave New World",false,"");
        allBooks[10] = new Book(11, "978-0000000011", "The Lord of the Rings",false,"");
        allBooks[11] = new Book(12, "978-0000000012", "Wuthering Heights",false,"");
        allBooks[12] = new Book(13, "978-0000000013", "Crime and Punishment",false,"");
        allBooks[13] = new Book(14, "978-0000000014", "The Odyssey",false,"");
        allBooks[14] = new Book(15, "978-0000000015", "War and Peace",false,"");
        allBooks[15] = new Book(16, "978-0000000016", "Animal Farm",false,"");
        allBooks[16] = new Book(17, "978-0000000017", "Les Misérables",false,"");
        allBooks[17] = new Book( 18, "978-0000000018", "Dracula",false,"");
        allBooks[18] = new Book(19, "978-0000000019", "The Iliad",false,"");
        allBooks[19] = new Book(20, "978-0000000020", "The Picture of Dorian Gray",false,"");

        //The Store Home Screen Display:
        boolean isDone = false;

        while(!isDone) {

            System.out.println("\n==========      Home Screen     ==========\n");
            System.out.println("1. Show Available Books ");
            System.out.println("2. Show Checked Out Books ");
            System.out.println("3. Exit ");
            System.out.println("What would you like to do? Enter a number (1-3) according to the menu above.");
            int command = inputs.nextInt();
            inputs.nextLine();

            switch (command) {
                case 1:
                    showAvailableBooks(inputs);
                    break;

                case 2:
                    showCheckedOutBooks(inputs);
                    break;

                case 3:
                    System.out.println("Have a nice day! goodbye! ");
                    isDone = true;
                    break;

                default:
                    System.out.println("Invalid command. Please only enter a number according to the menu.");
                    break;
            }


        }
    }

    /*
    1. Show Available Books
        1. Displays all books in Books Array with isCheckedOut false:
            with Id, ISBN and Title of the book.

        2. Prompt the user to either select a book to check out,
           or exit to go back to the home screen

           1.1 add switch case: prompt for String selection, with default to reenter if input is random.
                1.1 If the user wants to check out a book, prompt them for their name.
                        prompt name, use scanner , add trim(),
                1.2 check out the book:
                        call the methods with getters from Book class:
                            checkOut(name)
                       Methods
                       - checkOut(name)
                         1. checkedOutTo variable should be set to the name
                         2. isCheckedOut variable should be set to true
     */
    public static void showAvailableBooks(Scanner scanner) {
        System.out.println("\nAvailable Books:\n");
        boolean haveBooks = false;
        for (int i = 0; i < numOfBooks; i++) {
            if (!allBooks[i].isCheckedOut()) {
                    System.out.println(allBooks[i]);
                    haveBooks = true;
            }
        }

        if (haveBooks){
            checkOutPrompt(scanner, numOfAvailableBook);
        }

        if (!haveBooks) {
            System.out.println("No books are available. Please come back later.");
        }
    }
    public static void checkOutPrompt(Scanner scanner, int numOfAvailableBook){
        if (numOfAvailableBook > 0 ){
            System.out.println("\nTo select a book to check out enter 'Y'' \n" +
                    "To go back to the home screen enter 'X'");
            String choice = scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "y":
                    System.out.print("Please enter your name: ");
                    String name = scanner.nextLine().trim();
                    checkOut(scanner, name);
                    break;

                case "x":
                    System.out.println("Exit to home screen. ");
                    break;

                default:
                    System.out.println("Invalid command. Return to home screen. ");
                    break;

            }
        }




    }
    public static int checkOut(Scanner scanner, String name){
        System.out.println("Enter the ID of the book you want to check out. ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;
        for (int i = 0; i < numOfBooks; i++) {
            if (id == allBooks[i].getId() && !allBooks[i].isCheckedOut()){
                allBooks[i].setCheckedOut(true);
                allBooks[i].setCheckedOutTo(name);
                numOfAvailableBook -= 1;

                found = true;
                System.out.println("Hi " + name + ", You have successfully checked out " + allBooks[i].getTitle() + ".");
            }
        }
        if (!found){
            System.out.println("Invalid id. Return to home screen.");
        }
        return numOfAvailableBook;
    }


/* 2. Show Checked Out Books
        1. Displays all books in Books Array with isCheckedOut true :
    with Id, ISBN, Title of the book and Name of person with the checked out book.
            2.Prompt the user to either select a book to check in,
    or exit to go back to the home screen
            1.1 add switch case: prompt for String selection, with default to reenter if input is random:
    C - to Check In a book
    X - to go back to the home screen
            1.2 Check In a book:
    Prompt the user for the ID of the book they want to check in.
    Check in the book with the specified id
    checkIn()
    - checkIn()
       1.  checkedOutTo variable should be set to ""
       2. isCheckedOut variable should be set to false
       3. Check in the book with the specified id

    Go back to the home screen

 */

    public static void showCheckedOutBooks(Scanner scanner) {
        System.out.println("\nChecked Out Books:\n");
        boolean haveBooks = false;
        for (int i = 0; i < checkOutNum; i++) {
            if (allBooks[i].isCheckedOut()) {
                System.out.println(allBooks[i].toStringWName());
                haveBooks = true;

                if (checkOutNum == i+1){
                    checkInPrompt(scanner, numOfAvailableBook, i);
                }
            }
        }
        if (!haveBooks) {
            System.out.println("No books are currently checked out.");
        }
    }
    public static void checkInPrompt(Scanner scanner, int numOfAvailableBook, int i){
        if (numOfAvailableBook > 0 ){
            System.out.println("\nTo select a book to check in enter 'C'' \n" +
                    "To go back to the home screen enter 'X'");
            String choice = scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "c":
                    checkIn(scanner);
                    break;

                case "x":
                    System.out.println("Exit to home screen. ");
                    break;

                default:
                    System.out.println("Invalid command. Return to home screen. ");
                    break;

            }
        }

    }
    public static int checkIn(Scanner scanner){
        System.out.print("Enter the ID of the book you want to check in. ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;
        for (int i = 0; i < checkOutNum; i++) {
            if (id == allBooks[i].getId() && allBooks[i].isCheckedOut()){
                allBooks[i].setCheckedOut(false);
                allBooks[i].setCheckedOutTo("");
                numOfAvailableBook += 1;

                found = true;
                System.out.println("Thank you! You have successfully checked in " + allBooks[i].getTitle() + ".");
            }
        }
        if (!found){
            System.out.println("Invalid id. Return to home screen.");
        }
        return numOfAvailableBook;
    }
}
