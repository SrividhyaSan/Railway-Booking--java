public class Passenger {
    int id,age;
    static int pid=0;
    String name,berthPreference,allotedBerth;
    int seatNo;
    Passenger(String name,int age,String berthPreference){
        pid++;
        id=pid;
        this.name=name;
        this.age=age;
        this.berthPreference=berthPreference;
        this.allotedBerth="";
        this.seatNo=0;
    }

}
