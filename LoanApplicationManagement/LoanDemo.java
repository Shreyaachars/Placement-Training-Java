package LoanApplicationManagement;

public class LoanDemo {

    public static void main(String[] args) {

        LoanService service = new LoanService(5, 3);

        service.applyLoan(0, "Personal Loan");
        service.applyLoan(0, "Business Loan");
        service.applyLoan(1, "Education Loan");

        service.viewLoan(0);

        service.cancelLoan(0);

        service.viewLoan(0);
    }
}
