
/*
    Student Names/IDs:  
    bader mohammed alshihre/446102136 (Leader) 
    Salman Khalid Alakasi/446106901
    Abdulaziz mohammed Aldawish/446103796 
*/


public class Member {
    private int id;
    private String name;
    private int borrowedCount;
    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    public double TotalRevenue;
    public int TotalViewBorrowed;
    public int TotalBorrows;
    public int TotalReturns;
    public static final double FEE = 0.5;
    
    public int setID(int id){
        this.id = id;
        return id;
    }
    public int getID(){
        return id;
    }
    public String setName(String name){
        this.name = name;
        return name;
    }
    public String getName(){
        return name;
    }
    public int setBorrowedCount(int borrowedCount){
        this.borrowedCount = borrowedCount;
        return borrowedCount;
    }
    public int getBorrowedCount(){
        return borrowedCount;
    }
    public int setNumViewBorrowed( int numViewBorrowed){
        this.numViewBorrowed = numViewBorrowed;
        return numViewBorrowed;
    }
    public int getNumViewBorrowed(){
        return numViewBorrowed;
    }
    public int setNumBorrows(int numBorrows){
        this.numBorrows = numBorrows;
        return numBorrows;
    }
    public int getNumBorrows(){
        return numBorrows;
    }
    public int setNumReturns(int numReturns){
        this.numReturns = numReturns;
        return numReturns;
    }
    public int getNumReturns(){
        return numReturns;
    }
    public double setSessionFees(double sessionFees){
        this.sessionFees = sessionFees;
        return sessionFees;
    }
    public double getSessionFees(){
        return sessionFees;
    }
    public double calculateFees(){
        this.sessionFees = numBorrows * FEE;
        TotalRevenue += sessionFees;
        return sessionFees;
    }
    
    public Member(int id , String name, int borrowedCount){
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
        
    }
    public Member(){
        this.id = 0;
        this.name = " ";
        this.borrowedCount = 0;
        
    
    }
   
    private boolean canBorrow(){
        return borrowedCount < 5;
    }
   
    private boolean canReturn(){
        return borrowedCount > 0;
    }
   
    public void viewBorrowedCount(){
        numViewBorrowed++;
        TotalViewBorrowed++;
    }
   
    public boolean borrowOne(){
        if(canBorrow()){
            borrowedCount++;
            numBorrows++;
            TotalBorrows++;
            calculateFees();
            return true;

        }
        return false;
    }
   
    public boolean returnOne(){
        if(canReturn()){
            borrowedCount--;
            numReturns++;
            TotalReturns++;
            return true;

        }
        return false;
    }


    public void displayStatistics(){
        System.out.println("Member ID: " + id);
        System.out.println("Member Name: " + name);
        System.out.println("Current Borrowed Count: " + borrowedCount);
        System.out.println("Number of Times Viewed Borrowed Count: " + numViewBorrowed);
        System.out.println("Number of Borrows: " + numBorrows);
        System.out.println("Number of Returns: " + numReturns);
        System.out.println("Session Fees: $" + String.format("%.2f", sessionFees));
    }
    public void displayIDName(){
        System.out.println("Member ID: " + id + ", Name: " + name);
    }

    public void reset(){
        borrowedCount = 0;
        numViewBorrowed = 0;
        numBorrows = 0;
        numReturns = 0;
        sessionFees = 0.0;
    }

   
}
