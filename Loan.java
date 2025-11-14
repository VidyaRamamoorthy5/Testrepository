public abstract class Loan {
    protected String customerName;
    protected String accountNumber;
    protected long mobileNumber;
    protected String loanType;
    protected double interestRate;

    public Loan(String customerName, String accountNumber, long mobileNumber, String loanType, double interestRate) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.mobileNumber = mobileNumber;
        this.loanType = loanType;
        this.interestRate = interestRate;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public long getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(long mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public abstract double calculateLoanAmount();
    public abstract double calculateInterestToBePaid();
}