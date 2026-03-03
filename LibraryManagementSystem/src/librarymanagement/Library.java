package librarymanagement;

import java.time.LocalDate;
import java.util.*;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    // Add Book
    public void addBook(String id, String title, String author, int copies) {
        for (Book b : books) {
            if (b.getBookId().equals(id)) {
                System.out.println("Book ID already exists!");
                return;
            }
        }
        books.add(new Book(id, title, author, copies));
        System.out.println("Book added successfully.");
    }

    // Register Member
    public void registerMember(String id, String name) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) {
                System.out.println("Member ID already exists!");
                return;
            }
        }
        members.add(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    // Borrow Book
    public void borrowBook(String memberId, String bookId) {

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found!");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Member cannot borrow more than 3 books.");
            return;
        }

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId().equals(bookId)) {
                System.out.println("Cannot borrow same book twice.");
                return;
            }
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        book.decreaseCopy();
        member.addBorrowRecord(new BorrowRecord(book));
        System.out.println("Book borrowed successfully.");
    }

    // Return Book
    public void returnBook(String memberId, String bookId) {

        Member member = findMember(memberId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        BorrowRecord recordToRemove = null;

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId().equals(bookId)) {
                recordToRemove = br;
                break;
            }
        }

        if (recordToRemove == null) {
            System.out.println("Book not borrowed by this member.");
            return;
        }

        LocalDate today = LocalDate.now();
        long overdueDays = today.toEpochDay() - recordToRemove.getDueDate().toEpochDay();

        if (overdueDays > 0) {
            System.out.println("Fine: Rs." + (overdueDays * 2));
        } else {
            System.out.println("No fine.");
        }

        recordToRemove.getBook().increaseCopy();
        member.removeBorrowRecord(recordToRemove);

        System.out.println("Book returned successfully.");
    }

    // Search Book
    public void searchBook(String keyword) {
        keyword = keyword.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword)
                    || b.getAuthor().toLowerCase().contains(keyword)) {
                System.out.println(b.getBookId() + " - " + b.getTitle() + " by " + b.getAuthor());
            }
        }
    }

    // Member Report
    public void memberReport(String memberId) {
        Member m = findMember(memberId);
        if (m == null) {
            System.out.println("Member not found!");
            return;
        }

        for (BorrowRecord br : m.getBorrowedBooks()) {
            System.out.println(br.getBook().getTitle()
                    + " | Borrowed: " + br.getBorrowDate()
                    + " | Due: " + br.getDueDate());
        }
    }

    // Top Borrowers
    public void topBorrowers() {
        members.sort((a, b) ->
                b.getTotalBooksBorrowed() - a.getTotalBooksBorrowed());

        for (Member m : members) {
            System.out.println(m.getName() + " - " + m.getTotalBooksBorrowed());
        }
    }

    private Member findMember(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    private Book findBook(String id) {
        for (Book b : books) {
            if (b.getBookId().equals(id)) return b;
        }
        return null;
    }
}