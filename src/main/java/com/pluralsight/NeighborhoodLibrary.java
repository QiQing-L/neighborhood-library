package com.pluralsight;

import java.util.Scanner;

public class NeighborhoodLibrary {
    private static Book[] allBooks = new Book[50];
    Scanner inputs = new Scanner(System.in);
    long numOfBooks = 20;

    public static void main(String[] args) {
        allBooks[0] = new Book(1, "978-0000000001", "To Kill a Mockingbird",);
        allBooks[1] = new Book(2, "978-0000000002", "1984",);
        allBooks[2] = new Book(3, "978-0000000003", "The Great Gatsby",);
        allBooks[3] = new Book(4, "978-0000000004", "Pride and Prejudice",);
        allBooks[4] = new Book(5, "978-0000000005", "The Catcher in the Rye",);
        allBooks[5] = new Book(6, "978-0000000006", "Moby-Dick",);
        allBooks[6] = new Book();
        allBooks[7] = new Book();
        allBooks[8] = new Book();
        allBooks[9] = new Book();
        allBooks[10] = new Book();
        allBooks[11] = new Book();
        allBooks[12] = new Book();
        allBooks[13] = new Book();
        allBooks[14] = new Book();
        allBooks[15] = new Book();
        allBooks[16] = new Book();
        allBooks[17] = new Book();
        allBooks[18] = new Book();
        allBooks[19] = new Book();
        allBooks[20] = new Book();

/* Planning:
Requirements:
2. Add 20 books to the inventory under Books Array.
3. add scanner
4. The Store Home Screen Display list of options for users, if input is random default to exit:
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
    2. Show Checked Out Books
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
                call the methods with getters from Book class:
                    checkIn()
                Go back to the home screen

    3. Exit - closes out of the application
 */

        /* Neighborhood Library – Sample Inventory (20 books with ID listed 1-20)
           ID, Title and made-up ISBN:




            7, "978-0000000007", "The Hobbit"
            8, "978-0000000008", "Fahrenheit 451"
            9, "978-0000000009", "Jane Eyre"
            10, "978-0000000010", "Brave New World"
            11, "978-0000000011", "The Lord of the Rings"
            12, "978-0000000012", "Wuthering Heights"
            13, "978-0000000013", "Crime and Punishment"
            14, "978-0000000014", "The Odyssey"
            15, "978-0000000015", "War and Peace"
            16, "978-0000000016", "Animal Farm"
            17, "978-0000000017", "Les Misérables"
            18, "978-0000000018", "Dracula"
            19, "978-0000000019", "The Iliad"
            20, "978-0000000020", "The Picture of Dorian Gray"


         */
    }
}
