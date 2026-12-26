package details;

abstract class BankAccount{
	private int amount;
	private int accountNumber;
	private String accountName;
	private double balance;
	  
	public void checkBalance() {
		System.out.println(getBalance());
	}
	  
	public void displayAccountDetails() {
		System.out.println("Account Number: " + getAccountNumber());
		System.out.println("Account Name: " + getAccountName());
		System.out.println("Balance: " + getBalance());
	}
	  
	BankAccount(int accountNumber, String accountName,double balance){
		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.balance = balance;
	}

	abstract void withdraw();
		public int getAmount() {
			return amount;  
		}
		public void setAmount(int amount) {
			this.amount = amount;
		}

		public int getAccountNumber(){
			return accountNumber;
		}
		public void setAccountNumber(int accountNumber){
			this.accountNumber = accountNumber;
		}
		public String getAccountName(){
			return accountName;
		}
		public void setAccountName(String accountName){
			this.accountName = accountName;
		}
		public double getBalance(){
			return balance;
		}
		public void setBalance(double balance){
			this.balance = balance;
		}
		public void deposit(){
			if(getAmount() > 0) {
				setBalance( getBalance() + getAmount());
			}else {
				System.out.println("Invalid deposit amount");
			}
		}
		interface Payment{
			void pay();
		}
}

//Saving Account
class SavingAccount extends BankAccount{
	@Override
	public void withdraw(){
		if(getAmount() > 0 && getAmount() <= getBalance()){
			System.out.println("Amount is withdrawal");
			setBalance(getBalance() - getAmount());
		}else {
			System.out.println("Insufficient Amount");
		}
	}
	  
	SavingAccount(int accountNumber, String accountName, double balance){
		super(accountNumber, accountName, balance);
	}
}

//Current Account
class CurrentAccount extends BankAccount{
	private int overdraftLimit;
	@Override
	 
	public void withdraw(){
		double maxAmount = getBalance() + overdraftLimit;
		if(getAmount() > 0 && getAmount() <= maxAmount) {
			setBalance(getBalance() - getAmount());
		}else {
			System.out.println("Withdrawal rejected: Overdraft limit exceeded");
		}
	}
	CurrentAccount(int accountNumber, String accountName, double balance, int overdraftLimit){
		super(accountNumber, accountName, balance);
		this.overdraftLimit = overdraftLimit;
	}
}


//UPI payment
class UpiPayment implements BankAccount.Payment{
	double paymentAmount;
	BankAccount account;
	UpiPayment(BankAccount account, double paymentAmount){
		this.account = account;
		this.paymentAmount = paymentAmount;
	}
	@Override
	public void pay() {
		if(paymentAmount > 0 && paymentAmount <= account.getBalance()) {
			account.setBalance(account.getBalance()- paymentAmount);
			System.out.println("Payment successfully by UPI");
			System.out.println("Updated Balance : " + account.getBalance());
		}else {
			System.out.println("Insufficient Balance");
		}
	}
}

//Card payment  
class CardPayment implements BankAccount.Payment{
	double paymentAmount;
	BankAccount account;
	CardPayment(BankAccount account, double paymentAmount){
		this.account = account;
		this.paymentAmount = paymentAmount;
	}
	@Override
	public void pay() {
		if(paymentAmount > 0 && paymentAmount <= account.getBalance()) {
			account.setBalance(account.getBalance()- paymentAmount);
			System.out.println("Pay by Card");
			System.out.println("Updated Balance : " + account.getBalance());
		}else {
			System.out.println("Insufficient Balance");
		}
	}
}

public class Main {

	public static void main(String[] args) {
		SavingAccount sa = new SavingAccount(101, "Arun", 10000.);
		CurrentAccount ca = new CurrentAccount(102, "Kumar", 5000., 3000);
		
		BankAccount.Payment upi = new UpiPayment(sa, 2000.);
		upi.pay();
		
		BankAccount.Payment card = new CardPayment(sa, 1000.);
		card.pay();
		
		sa.checkBalance();
		
		sa.setAmount(2000);
		sa.deposit();
		System.out.println("Deposite amount is " + sa.getBalance());
		ca.setAmount(7000);
		ca.withdraw();
		System.out.println("Current Amount: " + ca.getBalance());
	}

}
