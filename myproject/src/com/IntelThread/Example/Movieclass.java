package com.IntelThread.Example;

public class Movieclass {
	int availableTicket=100;
	
	public synchronized void movieTicket(int ticket ) {
		if(ticket>availableTicket) {
			System.out.println("Insufficient Ticket");
			try {
				wait();
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
		}
		availableTicket=availableTicket-ticket;
		System.out.println("Available= "+availableTicket);
	}
	public synchronized void addshow(int ticket) {
		availableTicket=availableTicket+ticket;
		System.out.println("Next show= "+ticket);
		notify();
	}
}
