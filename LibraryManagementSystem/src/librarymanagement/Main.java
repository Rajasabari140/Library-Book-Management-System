package librarymanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Add Book");
            System.out.println("2.Register Member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Search Book");
            System.out.println("6.Member Report");
            System.out.println("7.Top Borrowers");
            System.out.println("8.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Copies: ");
                    int copies = sc.nextInt();
                    library.addBook(bid, title, author, copies);
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String mid = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    library.registerMember(mid, name);
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Book ID: ");
                    bid = sc.nextLine();
                    library.borrowBook(mid, bid);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Book ID: ");
                    bid = sc.nextLine();
                    library.returnBook(mid, bid);
                    break;

                case 5:
                    System.out.print("Keyword: ");
                    String key = sc.nextLine();
                    library.searchBook(key);
                    break;

                case 6:
                    System.out.print("Member ID: ");
                    mid = sc.nextLine();
                    library.memberReport(mid);
                    break;

                case 7:
                    library.topBorrowers();
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}