
package com.mycompany.movieticketsystem;


public class TicketClass {
    
    // fields
    private int numberOfTickets;
    private String ticketType;
    // base price is R75 per ticket
    private final double BASE_PRICE = 75.0;

    // constructor
    public TicketClass(int numberOfTickets, String ticketType) {
        this.numberOfTickets = numberOfTickets;
        this.ticketType = ticketType;
    }

    // getters and setters
    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int number) {
        // validate that tickets are between 1 and 10
        if (number > 1 && number <= 10) {
            this.numberOfTickets = number;
        } else {
            System.out.println("Error: Number of tickets must be between 1 and 10.");
        }
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String type) {
        this.ticketType = type;
    }

    /**
     * Checks if the number of tickets is valid (between 1 and 10).
     */
    public boolean isValidTicketNumber() {
        return (numberOfTickets > 1 && numberOfTickets <= 10);
    }
    /**
     * Calculates the total cost using the object's numberOfTickets.
     *
     */
    public double calculateTotal() {
    // first check if input is valid
    if (!isValidTicketNumber()) {
        System.out.println("Invalid number of tickets. Must be between 1 and 10.");
        return -1; // return -1 to show something went wrong
    }

    double pricePerTicket = BASE_PRICE;

    // apply discount if more than 5 tickets
    if (numberOfTickets > 5) {
        pricePerTicket = pricePerTicket - 10; // R10 discount
    }

    // now apply the ticket type pricing using switch
    switch (ticketType.toLowerCase()) {
        case "adult":
            // normal pricing, no changes needed
            break;
        case "child":
            // 50% discount for children
            pricePerTicket = pricePerTicket * 0.50;
            break;
        case "student":
            // 15% discount for students
            pricePerTicket = pricePerTicket * 0.85;
            break;
        case "vip":
            // 40% surcharge for VIP
            pricePerTicket = pricePerTicket * 1.40;
            break;
        default:
            System.out.println("Invalid ticket type! Please use Adult/ Child/ Student/VIP.");
            return -1;
    }
        
    // calculate the total
    double total = pricePerTicket * numberOfTickets;
            //max total R600
            
            if  (total> 600) {
                total = 600;
            }
            
          return total;
    }
    
    /*
    * Overloaded Method = Calculates total for agiven number of tickets.
    */
    public double calculateTotal(int number) {
    // temporarily set the number and calculate
    int originalNumber = this.numberOfTickets;
    this.numberOfTickets = number;
    
    double result = calculateTotal ();
    
    //put the original value back 
    this.numberOfTickets = originalNumber;
    
    return result;          

    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

