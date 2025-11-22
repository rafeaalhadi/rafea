package Library;
/*
Abdulmalik Alghamdi - 446103494
Malik Ibrahim Alquraishi - 446106457
Rafae Fahad Farhan Alanazi - 446104530

*/

import java.util.Scanner;

public class LibrarySimulator {

    public static void main(String[] args) {
        // Create three Member objects
        Member member1 = new Member(1011223344, "Rafea", 2);
        Member member2 = new Member(1219235384, "Malik", 1);
        Member member3 = new Member(1352226662, "Abdulmalik", 4);
        
        Scanner input = new Scanner(System.in);
        boolean working = true;
        
        // Main menu loop
        while (working) {
            System.out.println("================================");
            System.out.println("Welcome to the library Simulator");
            System.out.println("================================");
            System.out.println("1-Select a user acccount");
            System.out.println("2-Login as Administrator");
            System.out.println("3-Exit the program");
            int choice = input.nextInt();
            
            // User page
            if (choice == 1) {
                // Accounts menu
                System.out.println("Select Your Account: ");
                System.out.println("_______________________________________________");
                System.out.printf("ID\t\tName\t\tBooksCurrently Borrowed : \n");
                System.out.println("1-\t" + member1.getId() + "\t" + member1.getName() + "\t" + member1.getBorrowedCount());
                System.out.println("2- \t" + member2.getId() + "\t" + member2.getName() + "\t" + member2.getBorrowedCount());
                System.out.println("3-\t" + member3.getId() + "\t" + member3.getName() + "\t" + member3.getBorrowedCount());
                System.out.println("_______________________________________________");
                int userChoice = input.nextInt();
                
                // Select the   member
                Member selectedMember = null;
                String[] bookList = null;
                
                if (userChoice == 1) {
                    selectedMember = member1;
                    bookList = new String[]{"Atomic Habits", "Finding Your Element", 
                                           "The Power of Habit", "The Power of Nowy", "Rich Dad Poor Dad"};
                } else if (userChoice == 2) {
                    selectedMember = member2;
                    bookList = new String[]{"Rich Dad Poor Dad", "The 7 Habits of Highly Efffective People",
                                           "The Power of Habit", "The Psychology of Money", "Start with Why"};
                } else if (userChoice == 3) {
                    selectedMember = member3;
                    bookList = new String[]{"Rich Dad Poor Dad", "The 7 Habits of Highly Efffective People",
                                           "The Power of Habit", "The Psychology of Money", "Start with Why"};
                } else {
                    System.out.println("Something went wrong...! Pick number from the list: ");
                    continue;
                }
                
                // User page loop
                boolean runningUserPage = true;
                while (runningUserPage) {
                    System.out.println("Choose form the following: ");
                    System.out.println("1- View Borrowed Books Count ");
                    System.out.println("2- Borrow Book ");
                    System.out.println("3- Return Book");
                    System.out.println("4- View Session Summary ");
                    System.out.println("5- Exit to Main Menu ");
                    
                    int choiceUP = input.nextInt();
                    
                    switch (choiceUP) {
                        case 1:
                            selectedMember.viewBorrowedCount();
                            break;
                            
                        case 2:
                            if (selectedMember.borrowOne()) {
                                System.out.println("Choose From The Following books to borrow: ");
                                for (int i = 0; i < bookList.length; i++) {
                                    System.out.println((i + 1) + "- " + bookList[i]);
                                 
                                }
                                int bookChoice = input.nextInt();
                                System.out.println("a book was borrowed sucessfully.");
                            }
                            break;
                            
                        case 3:
                            selectedMember.returnOne();
                            break;
                            
                        case 4:
                            selectedMember.displayStatistics();
                            break;
                            
                        case 5:
                            runningUserPage = false;
                            break;
                            
                        default:
                            System.out.println("Something went wrong...! Pick number from the list: ");
                    }
                }
            }
            // this will take you to the admin page
            else if (choice == 2) {
                boolean process = true;
                while (process) {
                    System.out.println("======================");
                    System.out.println("press 1 to view the total revenue");
                    System.out.println("======================");
                    System.out.println("press 2 to see the most frequent operation");
                    System.out.println("======================");
                    System.out.println("press 3 to exit to the main menu");
                    System.out.println("======================");
                    
                    int adminChoice = input.nextInt();
                    
                    if (adminChoice == 1) {
                        System.out.print(Member.TotalRevenue);
                    } else if (adminChoice == 2) {
                        if (Member.TotalBorrows > Member.TotalReturns) {
                            System.out.print("most books are borrowed");
                        } else if (Member.TotalBorrows < Member.TotalReturns) {
                            System.out.print("most books are returned");
                        } else {
                            System.out.println("books are equally borrowed and returned");
                        }
                    } else if (adminChoice == 3) {
                        process = false;
                        System.out.println("3");
                    } else {
                        System.out.println("Something went wrong...! Pick number from the list: ");
                    }
                }
            }
            // close program
            else if (choice == 3) {
                working = false;
                System.out.println("Thanks for using our Library Simulator. Goodbye! ");
            }
            // invalid choice
            else {
                System.out.println("invalid choice please try again");
            }
        }
        
        // Close scanner
        input.close();
    }
}