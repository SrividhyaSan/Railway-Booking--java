import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    boolean loop=true;
        Booking bk=new Booking();
        while(loop){
        System.out.println("\n 1 Available Tickets\n 2 Book Ticket\n 3 Reserved Passenger details\n 4 Cancel Ticket\n 5 Exit\nenter ur choice : ");
        Scanner sc=new Scanner(System.in);
        int choice=sc.nextInt();
       switch(choice){
           case 5:{
               loop=false;
               break;
           }
           case 1:{
               bk.getAvailableSeat();
               break;
           }
           case 2:{
               System.out.println("Enter Passenger Name : ");
               String name=sc.next();
               System.out.println("Enter Passenger Age : ");
               int age=sc.nextInt();
               System.out.println("Enter Passenger Berth (l or m or u): ");
               String berthPreference=sc.next();
               Passenger p =new Passenger(name,age,berthPreference);
               bk.bookTicket(p,p.berthPreference);
                break;
           }
           case 3:{
               bk.viewPassengerDetails();
               break;
           }
           case 4:{
               System.out.println("Enter Passenger ID: ");
               bk.cancelTicket(sc.nextInt());
               break;
           }
       }
    }
    }

}