package com.mycompany.movieticketsystem;

import java.util.Scanner;

public class MovieTicketSystem {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        //variable to track the total revenue
        double totalRevenue = 0;

        System.out.println("===Welcome to the Movie Theatre===");
        System.out.println();
        
        //promt the person for the amount of tickets
        System.out.print("Enter number of tickets (1-10): ");
        int numTickets = input.nextInt();
        input.nextLine(); 
// promt the ticket type
       // ask for the ticket type
System.out.print("Enter ticket type (Adult / Child / Student / VIP): ");
String type = input.nextLine();

// create a Ticket object with the user's input
TicketClass myTicket = new TicketClass(numTickets, type);

// check if the number is valid before calculating
if (myTicket.isValidTicketNumber()) {
    double totalPrice = myTicket.calculateTotal();
    
    if (totalPrice != -1) {
        System.out.println();
        System.out.println("--- Ticket Booking Summary ---");
        System.out.println("Tickets: " + numTickets);
        System.out.println("Type: " + type);
        System.out.printf("Total Price: R%.2f\n", totalPrice);
        // add to total revenue
        totalRevenue = totalRevenue + totalPrice;
        System.out.println();
        System.out.printf("Total Revenue Collected: R%.2f\n", totalRevenue);
    }
} else {
    System.out.println("Sorry, you can only buy between 1 and 10 tickets.");
}
input.close();
    }
}




