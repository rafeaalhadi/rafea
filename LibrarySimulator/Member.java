package Library;
public class Member {

    // Instance attributes
    private int id;
    private String name;
    private int borrowedCount;
    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    // Static (shared) attributes
    public static double TotalRevenue = 0;
    public static int TotalViewBorrowed = 0;
    public static int TotalBorrows = 0;
    public static int TotalReturns = 0;

    // Constructor
    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
        this.numViewBorrowed = 0;
        this.numBorrows = 0;
        this.numReturns = 0;
        this.sessionFees = 0.0;
    }

    // PRIVATE METHODS
    private boolean canBorrow() {
        return borrowedCount < 5;
    }

    private boolean canReturn() {
        return borrowedCount > 0;
    }

    // PUBLIC METHODS
    public void viewBorrowedCount() {
        numViewBorrowed++;
        TotalViewBorrowed++;
        System.out.println("Borrowed books: " + borrowedCount);
    }

    public boolean borrowOne() {
        if (!canBorrow()) {
            System.out.println("Cannot borrow more than 5 books.");
            return false;
        }

        borrowedCount++;
        numBorrows++;
        TotalBorrows++;
        sessionFees += 0.50;
        TotalRevenue += 0.50;

        return true;
    }

    public boolean returnOne() {
        if (!canReturn()) {
            System.out.println("You have no books to return.");
            return false;
        }

        borrowedCount--;
        numReturns++;
        TotalReturns++;

        System.out.println("Book returned successfully! No fee applied.");
        return true;
    }

    public void displayStatistics() {
        System.out.println("\n--- Session Statistics for " + name + " ---");
        System.out.println("Books currently borrowed: " + borrowedCount);
        System.out.println("Times viewed borrowed count: " + numViewBorrowed);
        System.out.println("Books borrowed this session: " + numBorrows);
        System.out.println("Books returned this session: " + numReturns);
        System.out.printf("Session fees: %.2f\n", sessionFees);
        System.out.println("-------------------------------------------\n");
    }

    public void reset() {
        numViewBorrowed = 0;
        numBorrows = 0;
        numReturns = 0;
        sessionFees = 0.0;
    }

    // GETTERS
    public int getId() { return id; }
    public String getName() { return name; }
    public int getBorrowedCount() { return borrowedCount; }
}
