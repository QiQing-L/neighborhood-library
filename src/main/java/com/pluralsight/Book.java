package com.pluralsight;

public class Book {
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;

    public Book(int id, String isbn, String title, boolean isCheckedOut, String checkedOutTo) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedOut = false;
        this.checkedOutTo = "";
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        isCheckedOut = checkedOut;
    }



    /*
    Methods
    - checkOut(name)
     1. checkedOutTo variable should be set to the name
     2. isCheckedOut variable should be set to true

    - checkIn()
       1.  checkedOutTo variable should be set to ""
       2. isCheckedOut variable should be set to false
       3. Check in the book with the specified id

    add toString() method for displaying Books in NeighborhoodLibrary.

     */


}