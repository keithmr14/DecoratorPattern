public class GSave implements BankAccountDecorator {
    private BankAccount bankAccount;
    public GSave(BankAccount bankAccount) { setBankAccount(bankAccount); }
    public void setBankAccount(BankAccount bankAccount) { this.bankAccount = bankAccount; }
    public String showAccountType() { return "GSave"; }
    public Double getInterestRate() { return 0.025; }
    public Double getBalance() { return bankAccount.getBalance(); }
    public String showBenefits() { return bankAccount.showBenefits() + ", GCash Transfer"; }
    public Double computeBalanceWithInterest() {
        Double balance = bankAccount.getBalance();
        return balance + balance * getInterestRate();
    }
    public String showInfo() { return bankAccount.showInfo(); }
}
