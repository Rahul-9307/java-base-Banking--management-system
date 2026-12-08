package bank;


public abstract class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private String accountStatus;
    private String email;
    private String mobileNumber;
    private String ifscCode;
    private String branchName;
    protected double balance;

    public BankAccount() {

        this.accountNumber ="0";
        this.accountHolderName ="Nothing";
        this.accountStatus = "Active";
        this.email = "Nothing";
        this.mobileNumber = "0";
        this.ifscCode = "Nothing";
        this.branchName = "Nothing";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber,
                       String accountHolderName,
                       String accountStatus,
                       String email,
                       String mobileNumber,
                       String ifscCode,
                       String branchName,
                       double balance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountStatus = accountStatus;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.ifscCode = ifscCode;
        this.branchName = branchName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract boolean depositMoney(double amount);

    public abstract boolean withdrawMoney(double amount);

    public double checkBalance() {
        return balance;
    }

    public abstract void displayAccountDetails();

    public abstract void freezeAccount();

    public abstract void unfreezeAccount();

    public abstract double calculateInterest();
}

