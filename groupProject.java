package groupProject;

import java.util.Scanner;

public class TestLoan{
  /** Main method */
  public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Enter yearly interest rate
    System.out.print(
      "Enter annual interest rate, for example, 8.25: ");
    double annualInterestRate = input.nextDouble();

    // Enter number of years
    System.out.print("Enter number of years as an integer: ");
    int numberOfYears = input.nextInt();

    // Enter loan amount
    System.out.print("Enter loan amount, for example, 120000.95: ");
    double loanAmount =  input.nextDouble();
    
    //11/9
    // Enter extra payment amount
    System.out.print("Enter extra payment amount, for example, 1000.00: ");
    double extraPaymentAmount =  input.nextDouble();

    // Create Loan object
    Loan loan =
      new Loan(annualInterestRate, numberOfYears, loanAmount);

    // Display loan date, monthly payment, and total payment, and total interest
    System.out.printf("The loan was created on %s%n" +
      "The monthly payment is %.2f%nThe total payment is %.2f%nThe total interest is %.2f%n%n",
      loan.getLoanDate().toString(),
      loan.getMonthlyPayment(), 
      loan.getTotalPayment(),
      loan.getTotalInterest());
    
    extraPayFirstMonth(loan, extraPaymentAmount);
    System.out.println();
    extraPayEveryMonth(loan, extraPaymentAmount);
  }
  
  /** Extra payment first month only */
  public static void extraPayFirstMonth(Loan l, double extraPay) {
	  System.out.printf("Extra payment only first month $%.2f%n", extraPay);
	  double myLoanAmount =l.getLoanAmount();
	  double myMonthlyInterestRate = l.getAnnualInterestRate()/1200;
	  double myMonthlyPayment = l.getMonthlyPayment();
	  int month= 0;
	  double interest = 0.0;
	  double principal = 0.0;
	  double totalInterest = 0.0;

	  while (myLoanAmount >= myMonthlyPayment) {
		  
		interest =  myLoanAmount * myMonthlyInterestRate;
		
		//first month only add extra pay
		  if (month == 0){
		  principal = (myMonthlyPayment + extraPay) - interest;
		  }else{
		  principal = myMonthlyPayment  - interest;
		  }
		  
		  // calculate the new myLoanAmount after minus this month's principal
		  myLoanAmount -= principal;
		  // add the interest paid this month to totalInterest
		  totalInterest += interest;
		  // increment the month count
		  month++;
		  }
		  
	 
	  if (myLoanAmount < myMonthlyPayment) {
		 
		  // calculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  interest =  myLoanAmount * myMonthlyInterestRate; 
		  // add the interest paid this month to totalInterest
		  totalInterest += interest;
		  // increment the month count
		  month++;

	  }
	  double interestSaved = l.getTotalInterest() - totalInterest;

	  
	  
	  System.out.printf("Total interest $%.2f%nTotal interest saved $%.2f%nTotal months %d %n",
			  totalInterest, interestSaved, month);	  
  
  }
  
  
  
  
  
  /** Extra payment every month */
  public static void extraPayEveryMonth(Loan l, double extraPay) {
	  System.out.printf("Extra payment every month $%.2f%n", extraPay);
	  double myLoanAmount =l.getLoanAmount();
	  double myMonthlyInterestRate = l.getAnnualInterestRate()/1200;
	  double myMonthlyPayment = l.getMonthlyPayment();
	  int month= 0;
	  double interest = 0.0;
	  double principal = 0.0;
	  double totalInterest = 0.0;
	  
	  while (myLoanAmount >= (myMonthlyPayment + extraPay)) {
		  
		  // calculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  interest =  myLoanAmount * myMonthlyInterestRate; 
		  // calculate the principal paid this month from myMonthlyPayment minus the new month's interest
		  principal = (myMonthlyPayment + extraPay) - interest;
		  // calculate the new myLoanAmount after minus this month's principal, then minus extra payment
		  myLoanAmount -= principal;
		  // add the interest paid this month to totalInterest
		  totalInterest += interest;
		  // increment the month count
		  month++;

	  }
	  while (myLoanAmount >= myMonthlyPayment) {
		  // to do B2 same as B1
		  // calculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  interest =  myLoanAmount * myMonthlyInterestRate; 
		  // calculate the principal paid this month from myMonthlyPayment minus the new month's interest
		  principal = myMonthlyPayment  - interest;
		  // calculate the new myLoanAmount after minus this month's principal
		  myLoanAmount -= principal;
		  // add the interest paid this month to totalInterest
		  totalInterest += interest;
		  // increment the month count
		  month++;
	  }
	  if (myLoanAmount < myMonthlyPayment) {

		  // calculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  interest =  myLoanAmount * myMonthlyInterestRate; 
		  // add the interest paid this month to totalInterest
		  totalInterest += interest;
		  // increment the month count
		  month++;
	  }
	  double interestSaved = l.getTotalInterest() - totalInterest;
	  System.out.printf("Total interest $%.2f%nTotal interest saved $%.2f%nTotal months %d %n",
			  totalInterest, interestSaved, month);	  
  }
}
/*
Enter annual interest rate, for example, 8.25: 5.75
Enter number of years as an integer: 15
Enter loan amount, for example, 120000.95: 25000
The loan was created on Sat Oct 21 08:29:24 EDT 2023
The monthly payment is 207.60
The total payment is 37368.45
*/
/*
Enter annual interest rate, for example, 8.25: 5
Enter number of years as an integer: 4
Enter loan amount, for example, 120000.95: 20000
The loan was created on Sun Nov 09 13:57:33 EST 2025
The monthly payment is 460.59
The total payment is 22108.12
*/





package groupProject;

public class Loan {
	  private double annualInterestRate;
	  private int numberOfYears;
	  private double loanAmount;
	  private java.util.Date loanDate;

	  /** No-arg constructor */
	  public Loan() {
	    this(2.5, 1, 1000);
	  }

	  /** Construct a loan with specified annual interest rate,
	      number of years, and loan amount
	    */
	  public Loan(double annualInterestRate, int numberOfYears,
	      double loanAmount) {
	    this.annualInterestRate = annualInterestRate;
	    this.numberOfYears = numberOfYears;
	    this.loanAmount = loanAmount;
	    loanDate = new java.util.Date();
	  }

	  /** Return annualInterestRate */
	  public double getAnnualInterestRate() {
	    return annualInterestRate;
	  }

	  /** Set a new annualInterestRate */
	  public void setAnnualInterestRate(double annualInterestRate) {
	    this.annualInterestRate = annualInterestRate;
	  }

	  /** Return numberOfYears */
	  public int getNumberOfYears() {
	    return numberOfYears;
	  }

	  /** Set a new numberOfYears */
	  public void setNumberOfYears(int numberOfYears) {
	    this.numberOfYears = numberOfYears;
	  }

	  /** Return loanAmount */
	  public double getLoanAmount() {
	    return loanAmount;
	  }

	  /** Set a newloanAmount */
	  public void setLoanAmount(double loanAmount) {
	    this.loanAmount = loanAmount;
	  }

	  /** Find monthly payment */
	  public double getMonthlyPayment() {
	    double monthlyInterestRate = annualInterestRate / 1200;
	    double monthlyPayment = loanAmount * monthlyInterestRate / (1 -
	      (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)));
	    return monthlyPayment;    
	  }

	  /** Find total payment */
	  public double getTotalPayment() {
	    double totalPayment = getMonthlyPayment() * numberOfYears * 12;
	    return totalPayment;    
	  }
	  
	  // 11/9
	  /** Find total interest */
	  public double getTotalInterest() {
	    // to do
		// totalInterest is the difference of total payment minus loan amount
		 double totalInterest = getTotalPayment() - getLoanAmount();
	    return totalInterest;    
	  }

	  /** Return loan date */
	  public java.util.Date getLoanDate() {
	    return loanDate;
	  }
	  
	}
