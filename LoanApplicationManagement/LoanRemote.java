package LoanApplicationManagement;

abstract class LoanRemote {

    public abstract void applyLoan(int applicantId, String loanType);

    public abstract void viewLoan(int applicantId);

    public abstract void cancelLoan(int applicantId);

    public void log(String message) {
        System.out.println(message);
    }
}