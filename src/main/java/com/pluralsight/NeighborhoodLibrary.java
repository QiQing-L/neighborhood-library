package com.pluralsight;

public class NeighborhoodLibrary {
    private static Book[] allBooks = new Book[50];

    public static void main(String[] args) {
/* Planning:
Requirements:
1.array to hold an inventory of at least 20 books.
        should have an array[20]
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
            Title and made-up ISBN:
        ID: 1 — To Kill a Mockingbird — ISBN: 978-0000000001
        ID: 2 — 1984 — ISBN: 978-0000000002
        ID: 3 — The Great Gatsby — ISBN: 978-0000000003
        ID: 4 — Pride and Prejudice — ISBN: 978-0000000004
        ID: 5 — The Catcher in the Rye — ISBN: 978-0000000005
        ID: 6 — Moby-Dick — ISBN: 978-0000000006
        ID: 7 — The Hobbit — ISBN: 978-0000000007
        ID: 8 — Fahrenheit 451 — ISBN: 978-0000000008
        ID: 9 — Jane Eyre — ISBN: 978-0000000009
        ID: 10 — Brave New World — ISBN: 978-0000000010
        ID: 11 — The Lord of the Rings — ISBN: 978-0000000011
        ID: 12 — Wuthering Heights — ISBN: 978-0000000012
        ID: 13 — Crime and Punishment — ISBN: 978-0000000013
        ID: 14 — The Odyssey — ISBN: 978-0000000014
        ID: 15 — War and Peace — ISBN: 978-0000000015
        ID: 16 — Animal Farm — ISBN: 978-0000000016
        ID: 17 — Les Misérables — ISBN: 978-0000000017
        ID: 18 — Dracula — ISBN: 978-0000000018
        ID: 19 — The Iliad — ISBN: 978-0000000019
        ID: 20 — The Picture of Dorian Gray — ISBN: 978-0000000020
         */
    }
}
