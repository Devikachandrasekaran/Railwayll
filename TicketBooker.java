import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class TicketBooker {
    static int availableLowerBerths=1;
    static int availableMiddleBerths = 1;//normally 21
    static int availableUpperBerths = 1;
    static int availableRacTickets = 1;//normally 18
    static int availableWaitingList = 1;

    static Queue<Integer> waitingList=new LinkedList<>();
    static Queue<Integer> racList=new LinkedList<>();
    static List<Integer> bookedTicketList=new ArrayList<>();

    
    static List<Integer> lowerBerthsPositions = new ArrayList<>(Arrays.asList(1));//normally 1,2,...21
    static List<Integer> middleBerthsPositions = new ArrayList<>(Arrays.asList(1));//normally 1,2,...21
    static List<Integer> upperBerthsPositions = new ArrayList<>(Arrays.asList(1));//normally 1,2,...21
    static List<Integer> racPositions = new ArrayList<>(Arrays.asList(1));//normally 1,2,...18
    static List<Integer> waitingListPositions = new ArrayList<>(Arrays.asList(1));//normally 1,2,...10

    static Map<Integer,Passenger> passengers=new HashMap<>();

    public void bookTicket(Passenger p, int berthnum,String berth){
        p.allocated=berth;
        p.seatnum=berthnum;

        passengers.put(p.passengerId,p);
        bookedTicketList.add(p.passengerId);
        System.out.println("--------------------------Booked Successfully");
    }

    public void addToRAC(Passenger p,int berthnum,String berth){
        p.allocated=berth;
        p.seatnum=berthnum;
        passengers.put(p.passengerId,p);
        racList.add(p.passengerId);
        availableRacTickets--;
        racPositions.remove(0);
        System.out.println("--------------------------added to RAC Successfully");
    }

    public void addToWaitingList(Passenger p,int berthnum,String berth){
        p.allocated=berth;
        p.seatnum=berthnum;
        passengers.put(p.passengerId,p);
        waitingList.add(p.passengerId);
        availableWaitingList--;
        waitingListPositions.remove(0);

        System.out.println("-------------------------- added to Waiting List Successfully");
    }


    public void cancelTicket(int passengerId){
        Passenger p=passengers.get(passengerId);
        passengers.remove(passengerId);
        bookedTicketList.remove(Integer.valueOf(passengerId));
        int positionBooked = p.seatnum;

        System.out.println("---------------cancelled Successfully");

        if(p.allocated.equals("L")){
            availableLowerBerths++;
          lowerBerthsPositions.add(positionBooked);
        }
        else if(p.allocated.equals("M"))
        { 
          availableMiddleBerths++;
          middleBerthsPositions.add(positionBooked);
        }
        else if(p.allocated.equals("U"))
        { 
          availableUpperBerths++;
          upperBerthsPositions.add(positionBooked);
        }

        if(racList.size()>0){
            Passenger passengerFromRAC=passengers.get(racList.poll());
            int positionRac=passengerFromRAC.seatnum;
            racPositions.add(positionRac);
            racList.remove(Integer.valueOf(passengerFromRAC.passengerId));
            availableRacTickets++;

            if(waitingList.size()>0){
                Passenger passengerFromWaitingList = passengers.get(waitingList.poll());
                int positionWL = passengerFromWaitingList.seatnum;
                waitingListPositions.add(positionWL);
                waitingList.remove(Integer.valueOf(passengerFromWaitingList.passengerId));
                passengerFromWaitingList.seatnum = racPositions.get(0);
                passengerFromWaitingList.allocated= "RAC";
                racPositions.remove(0);
                racList.add(passengerFromWaitingList.passengerId);
                
                availableWaitingList++;
                availableRacTickets--;
            }
            Main.bookTicket(passengerFromRAC);
        }

    }



    public void printAvailable()
    {
        System.out.println("Available Lower Berths "  + availableLowerBerths);
        System.out.println("Available Middle Berths "  + availableMiddleBerths);
        System.out.println("Available Upper Berths "  + availableUpperBerths);
        System.out.println("Availabel RACs " + availableRacTickets);
        System.out.println("Available Waiting List " + availableWaitingList);
        System.out.println("--------------------------");
    }

    //print all occupied passengers from all types including WL
    public void printPassengers()
    {
        if(passengers.size() == 0)
        {
            System.out.println("No details of passengers");
            return;
        }
        for(Passenger p : passengers.values())
        {
            System.out.println("PASSENGER ID " + p.passengerId );
            System.out.println(" Name " + p.name );
            System.out.println(" Age " + p.age );
            System.out.println(" Status " + p.seatnum + p.allocated);
            System.out.println("--------------------------");
        }
    }
}


