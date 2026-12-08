
package bank;

import java.util.Iterator;

public class Bank {

    private String bankName;
    private String bankCode;
    private String branchName;
    private String branchAddress;
    private String ifscCode;

    private BankAccount[] accounts;
    private int accountCount;

    public Bank() {

        this.bankName = "Nothing";
        this.bankCode = "Nothing";
        this.branchName = "Nothing";
        this.branchAddress = "Nothing";
        this.ifscCode = "Nothing";

        this.accounts = new BankAccount[100];
        this.accountCount = 0;
    }

    public Bank(String bankName, String bankCode,
                String branchName, String branchAddress,
                String ifscCode) {

        this.bankName = bankName;
        this.bankCode = bankCode;
        this.branchName = branchName;
        this.branchAddress = branchAddress;
        this.ifscCode = ifscCode;

        this.accounts = new BankAccount[100];
        this.accountCount = 0;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getBranchAddress() {
        return branchAddress;
    }

    public void setBranchAddress(String branchAddress) {
        this.branchAddress = branchAddress;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public int getTotalAccounts() {
        return accountCount;
    }

    public BankAccount[] getAccounts() {
        return accounts;
    }

    public void setAccounts(BankAccount[] accounts) {
        this.accounts = accounts;
    }

    public int getAccountCount() {
        return accountCount;
    }

    public boolean addAccount(BankAccount account) {

        if (account == null || accountCount >= accounts.length) {
            return false;
        }

        if (checkAccountExists(account.getAccountNumber())) {
            return false;
        }

        accounts[accountCount] = account;
        accountCount++;

        return true;
    }
    public boolean checkAccountExists(String accountNumber) {
    	
    	return findAccount(accountNumber) != null;
    }
    public BankAccount findAccount(String accountNumber) {

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }

        return null;
    }


    
    public void displayAllAccounts(){
    	if (accountCount == 0) {
            System.out.println("No Accounts Available");
            return;
        }

        for (int i = 0; i < accountCount; i++) {
            accounts[i].displayAccountDetails();
        }
    }
    
    public void displayBankDetails() {

        System.out.println("Bank Name: " + bankName);
        System.out.println("Bank Code: " + bankCode);
        System.out.println("Branch Name: " + branchName);
        System.out.println("Branch Address: " + branchAddress);
        System.out.println("IFSC Code: " + ifscCode);
        System.out.println("Total Accounts: " + accountCount);
    }
    
    public boolean removeAccount(String accountNumber) {

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getAccountNumber().equals(accountNumber)) {

                for (int j = i; j < accountCount - 1; j++) {
                    accounts[j] = accounts[j + 1];
                }

                accounts[accountCount - 1] = null;
                accountCount--;

                return true;
            }
        }

        return false;
    }
   
}




   