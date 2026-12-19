package LoanApplicationManagement;

import java.util.Arrays;

class LoanService extends LoanRemote {

    private String[][] loans;

    public LoanService(int applicants, int loanSlots) {
        loans = new String[applicants][loanSlots];
    }

    @Override
    public void applyLoan(int applicantId, String loanType) {
        for (int i = 0; i < loans[applicantId].length; i++) {
            if (loans[applicantId][i] == null) {
                loans[applicantId][i] = loanType;
                log("Loan applied: " + loanType + " for applicant " + applicantId);
                return;
            }
        }
        log("No loan slots available for applicant " + applicantId);
    }

    @Override
    public void viewLoan(int applicantId) {
        System.out.println("Applicant " + applicantId + " loans: "
                + Arrays.toString(loans[applicantId]));
    }

    @Override
    public void cancelLoan(int applicantId) {
        for (int i = 0; i < loans[applicantId].length; i++) {
            loans[applicantId][i] = null;
        }
        log("Loans cancelled for applicant " + applicantId);
    }
}