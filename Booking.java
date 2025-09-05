import java.util.*;

public class Booking {
    static int totalLowerSeat=1, totalUpperSeat=1,totalMiddleSeat=1,totalRacSeat=2,totalWLSeat=1;

    static List<Integer> BookedPid=new  ArrayList<>();
    static Queue<Integer> RacPid=new LinkedList<>();
    static Queue<Integer> WLPid=new LinkedList<>();

    static List<Integer>AvlLowerPos=new ArrayList<>(Arrays.asList(1));
    static List<Integer>AvlUpperPos=new ArrayList<>(Arrays.asList(1));
    static List<Integer>AvlMiddlePos=new ArrayList<>(Arrays.asList(1));
    static List<Integer> AvlRacPos= new ArrayList<>(Arrays.asList(1,2));
    static List<Integer> AvlWLPos =new ArrayList<>(Arrays.asList(1));

   static Map<Integer,Passenger> map=new HashMap<>();

        public void getAvailableSeat() {
            System.out.println("Available lower berth :"+AvlLowerPos);
            System.out.println("Available upper berth :"+AvlUpperPos);
            System.out.println("Available Middle berth :"+AvlMiddlePos);
            System.out.println("Available Rac :"+AvlRacPos);
            System.out.println("Available WL :"+ AvlWLPos);
    }

    public void bookTicket(Passenger p,String berthPreference) {
//            if(totalWLSeat==0) {
//                System.out.println("NO AVAILABLE SEAT");
//            }
//            else {
                map.put(p.id,p);
             if (berthPreference.equals("l") && totalLowerSeat > 0) {
                    System.out.println("Lower seat is given");
                    p.seatNo = AvlLowerPos.get(0);
                    p.allotedBerth = "l";
                    AvlLowerPos.remove(0);
                    totalLowerSeat--;
                     BookedPid.add(p.id);
             }
            else if (berthPreference.equals("m") && totalMiddleSeat > 0) {
                    System.out.println("Middle seat is given");
                    p.seatNo = AvlMiddlePos.get(0);
                    p.allotedBerth = "m";
                    AvlMiddlePos.remove(0);
                    totalMiddleSeat--;
                 BookedPid.add(p.id);
             }
            else if (berthPreference.equals("u") && totalUpperSeat > 0) {
                    System.out.println("Upper seat is given");
                    p.seatNo = AvlUpperPos.get(0);
                    p.allotedBerth = "u";
                    AvlUpperPos.remove(0);
                    totalUpperSeat--;
                 BookedPid.add(p.id);
             }
            else if (totalLowerSeat > 0) {
                    System.out.println("preferred Berth not Available");
                    bookTicket(p, "l");
                } else if (totalMiddleSeat > 0) {
                    System.out.println("preferred Berth not Available");
                    bookTicket(p, "m");
                } else if (totalUpperSeat > 0) {
                    System.out.println("preferred Berth not Available");
                    bookTicket(p, "m");
                } else if (totalRacSeat > 0) {
                    p.seatNo = AvlRacPos.get(0);
                    p.allotedBerth = "Rac";
                    AvlRacPos.remove(0);
                    totalRacSeat--;
                    RacPid.add(p.id);
                    System.out.println("Preferred Berth not Available \n RAC is given");
                } else if (totalWLSeat > 0) {
                    p.seatNo = AvlWLPos.get(0);
                    p.allotedBerth = "WL";
                    AvlWLPos.remove(0);
                    totalWLSeat--;
                 WLPid.add(p.id);
                 System.out.println("Preferred Berth not Available \n Moved to WL");
                }
//            }
    }

    public void viewPassengerDetails() {
            if(map.size()==0){
                System.out.println("No passengers is Booked");
            }
//            for(Integer i:map.keySet()){
//                Passenger p= map.get(i);
                for(Passenger p: map.values()){
                    System.out.println("Passenger id: "+ p.id+" Name: " + p.name + " Age: " + p.age + " AllotedBerth: " + p.seatNo + p.allotedBerth
                    +" BerthPreference: " + p.berthPreference);
                }
    }

    public void cancelTicket(int Pid) {
            if(!map.containsKey(Pid))
                System.out.println("No Cancellation due to No passengers is Booked");
            else{
                if(BookedPid.contains(Pid)) {
                    System.out.println(" Booked ticket Cancelled");
                    Passenger p = map.get(Pid);
                    BookedPid.remove(Integer.valueOf(Pid));
                    map.remove(Integer.valueOf(Pid));

                    if (p.allotedBerth.equals("l")) {
                        totalLowerSeat++;
                        AvlLowerPos.add(p.seatNo);
                    } else if (p.allotedBerth.equals("m")) {
                        totalMiddleSeat++;
                        AvlMiddlePos.add(p.seatNo);
                    } else if (p.allotedBerth.equals("u")) {
                        totalUpperSeat--;
                        AvlUpperPos.add(p.seatNo);
                    }
                }

                if(RacPid.size()>0 && !WLPid.contains(Pid)) {
                    System.out.println(" rac Cancelled");
                    int RacId=RacPid.poll();
                    Passenger RacPassenger=map.get(RacId);
                    totalRacSeat++;
                    AvlRacPos.add(RacPassenger.seatNo);
                    RacPid.remove(Integer.valueOf(RacPassenger.id));
                    map.remove(Integer.valueOf(RacPassenger.id));
                    if(!RacPid.contains(Pid)) {
                        bookTicket(RacPassenger,RacPassenger.berthPreference);
                    }
                }
                if(WLPid.size()>0 ||WLPid.contains(Pid)) {
                    System.out.println(" wl  Cancelled");
                    int WLId=WLPid.poll();
                    Passenger WLPassenger=map.get(WLId);
                    totalWLSeat++;
                    AvlWLPos.add(WLPassenger.seatNo);
                    WLPid.remove(Integer.valueOf(WLPassenger.id));
                    map.remove(Integer.valueOf(WLPassenger.id));
                    if (!WLPid.contains(Pid))
                        bookTicket(WLPassenger,WLPassenger.berthPreference);
                }
            }
    }
}
