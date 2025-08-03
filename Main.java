import java.util.*;

public class Main 
{

    public static void bookTicket(Passenger p)
    {
        TicketBooker booker=new TicketBooker();
        if(TicketBooker.availableWaitingList==0){
            System.out.println("No ticket available");
            return;
        }
        if((p.berth.equals("L")&& TicketBooker.availableLowerBerths>0)||
        (p.berth.equals("U")&& TicketBooker.availableUpperBerths>0)||
        (p.berth.equals("M")&& TicketBooker.availableMiddleBerths>0))
        {
            System.out.println("Preferred Berth Available");
            if(p.berth.equals("L")){
                System.out.println("Lower Berth Given");
                booker.bookTicket(p,TicketBooker.lowerBerthsPositions.get(0),"L");
                TicketBooker.lowerBerthsPositions.remove(0);
                TicketBooker.availableLowerBerths--;
            }

            else if(p.berth.equals("M")){
                System.out.println("Middle Berth Given");
                booker.bookTicket(p,TicketBooker.middleBerthsPositions.get(0),"M");
                TicketBooker.middleBerthsPositions.remove(0);
                TicketBooker.availableMiddleBerths--;
            }

            else if(p.berth.equals("U")){
                System.out.println("Upper Berth Given");
                booker.bookTicket(p,TicketBooker.upperBerthsPositions.get(0),"U");
                TicketBooker.upperBerthsPositions.remove(0);
                TicketBooker.availableUpperBerths--;
            }
        }

            else if(TicketBooker.availableLowerBerths>0){
                System.out.println("Lower Berth Given");
                booker.bookTicket(p,(TicketBooker.lowerBerthsPositions.get(0)),"L");
                //remove the booked position from available positions and also decrease available seats of that
                // particular type
                TicketBooker.lowerBerthsPositions.remove(0);
                TicketBooker.availableLowerBerths--;
            }

            else if(TicketBooker.availableMiddleBerths > 0){
                System.out.println("Middle Berth Given");
            //call booking function in the TicketBooker class
            booker.bookTicket(p,(TicketBooker.middleBerthsPositions.get(0)),"M");
            //remove the booked position from available positions and also decrease available seats of that
            // particular type
            TicketBooker.middleBerthsPositions.remove(0);
            TicketBooker.availableMiddleBerths--;
            }

            else if(TicketBooker.availableUpperBerths > 0)
            {
            System.out.println("Upper Berth Given");
            //call booking function in the TicketBooker class
            booker.bookTicket(p,(TicketBooker.upperBerthsPositions.get(0)),"U");
            //remove the booked position from available positions and also decrease available seats of that
            // particular type
            TicketBooker.upperBerthsPositions.remove(0);
            TicketBooker.availableUpperBerths--;
            
             }

             else if(TicketBooker.availableRacTickets>0){
                System.out.println("RAC available");
                booker.addToRAC(p,(TicketBooker.racPositions.get(0)),"RAC" );
                // TicketBooker.racPositions.remove(0); // optional but needed if you're maintaining position tracking
                // TicketBooker.availableRacTickets--; 
             }

             else if(TicketBooker.availableWaitingList>0){
                System.out.println("Added to Waiting List");
                booker.addToWaitingList(p,(TicketBooker.waitingListPositions.get(0)),"WL");
            
             }


        }

    

    public static void cancelTicket(int id){
        TicketBooker booker=new TicketBooker();
        if(!booker.passengers.containsKey(id)){
            System.out.println("Passenger detail Unknown");
        }

        else{
            booker.cancelTicket(id);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean loop=true;
        while(loop){
            System.out.println(" 1. Book Ticket \n 2. Cancel Ticket \n 3. Available Tickets \n 4. Booked Tickets \n 5. Exit");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                {
                    System.out.println("Enter Passenger name,age and berth preference (L,M or U)");
                    String name=sc.next();
                    int age=sc.nextInt();
                    sc.nextLine();
                    String berth=sc.next();
                    Passenger p=new Passenger(name, age, berth);
                    bookTicket(p);
                }
                break;

                case 2:
                {
                    System.out.println("Enter passenger Id to cancel");
                    int id = sc.nextInt();
                    cancelTicket(id);
                }
                break;
                //cancel ticket
                
                //available tickets print
                case 3:
                {
                    TicketBooker booker = new TicketBooker();
                    booker.printAvailable();
                }
                break;
                //occupied tickets print
                case 4:
                {
                    TicketBooker booker = new TicketBooker();
                    booker.printPassengers();
                }
                break;
                //exit
                case 5:
                {
                    loop = false;
                }
                break;
                default:
                break;
            }
        }
    }
}
