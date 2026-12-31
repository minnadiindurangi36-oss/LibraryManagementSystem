package service;

import dao.IssueDAO;
import dao.BookDAO;
import model.Issue;
import model.Book;

import java.time.LocalDate;
import java.util.List;

public class IssueService {

    private IssueDAO issueDAO = new IssueDAO();
    private BookDAO bookDAO = new BookDAO();

    public boolean issueBook(String bookId, String memberId) {

        if (bookId == null || bookId.trim().isEmpty()) {
            System.out.println("Book ID cannot be empty!");
            return false;
        }

        if (memberId == null || memberId.trim().isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return false;
        }

        Book book = bookDAO.getBookById(bookId);

        if (book == null || book.getQuantity() <= 0) {
            System.out.println("Book is not available!");
            return false;
        }

        boolean quantityUpdated = bookDAO.decreaseQuantity(bookId);

        if (!quantityUpdated) {
            return false;
        }

        Issue issue = new Issue(
                0,
                bookId,
                memberId,
                LocalDate.now(),
                LocalDate.now().plusDays(14),
                "Issued"
        );

        boolean issueAdded = issueDAO.addIssue(issue);

        if (!issueAdded) {
            bookDAO.increaseQuantity(bookId);
            return false;
        }

        return true;
    }

    public List<Issue> getAllIssues() {
        return issueDAO.getAllIssues();
    }

    public boolean returnBook(int issueId) {

        if (issueId <= 0) {
            return false;
        }

        Issue issue = issueDAO.getIssueById(issueId);

        if (issue == null || !issue.getStatus().equals("Issued")) {
            return false;
        }

        boolean returned = issueDAO.updateIssueStatus(issueId, "Returned");

        if (returned) {
            bookDAO.increaseQuantity(issue.getBookId());
            return true;
        }

        return false;
    }
}