package com.IntelThread.Example;

public class Atm {
	int balance=1000;
	public synchronized void withdraw(int amount) {
		if(amount>balance) {
			System.out.println("Insufficient funds,Kindly Deposit");
			try {
				wait();
			} catch (InterruptedException e) {
			
				e.printStackTrace();
			}
		}
		balance=balance-amount;
		System.out.println("Amount after Withdrawal= "+balance);
	}
	public synchronized void deposit(int amount) {
		balance=balance+amount;
		System.out.println("Amount after Deposit= "+balance);
		notify();
	}

		
	}


