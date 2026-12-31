package service;

import dao.FineDAO;
import dao.IssueDAO;
import model.Fine;
import model.Issue;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class FineService {

    private FineDAO fineDAO = new FineDAO();
    private IssueDAO issueDAO = new IssueDAO();

    private static final double DAILY_FINE = 50.00;

    public boolean calculateFine(int issueId) {

        Issue issue = issueDAO.getIssueById(issueId);

        if (issue == null) {
            return false;
        }

        LocalDate returnDate = LocalDate.now();

        long lateDays = ChronoUnit.DAYS.between(
                issue.getDueDate(), returnDate
        );

        if (lateDays <= 0) {
            return false;
        }

        double fineAmount = lateDays * DAILY_FINE;

        Fine fine = new Fine(
                0,
                issueId,
                fineAmount,
                "Unpaid",
                null
        );

        return fineDAO.addFine(fine);
    }

    public List<Fine> getAllFines() {
        return fineDAO.getAllFines();
    }

    public boolean payFine(int fineId) {

        if (fineId <= 0) {
            return false;
        }

        return fineDAO.updatePaymentStatus(
                fineId,
                "Paid",
                java.sql.Date.valueOf(LocalDate.now())
        );
    }
}