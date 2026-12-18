package org.tnsif.cg.c2tc.interfacedemo;

public interface Bank {
	void deposit(double amount);
	void withdraw(double amount);
	double getInterestRate();
}
