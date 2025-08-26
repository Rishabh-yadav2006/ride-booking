import java.util.*;
abstract class person{
    protected int id;
   protected  String name;
     protected String contact;
    person(int id,String name,String contact){
        this.id=id;
        this.name=name;
        this.contact=contact;
    }
    public abstract void display(); 
}
class customer extends person{
    protected String pickup;
    protected String drop;
    customer(int id,String name,String contact,String pickup,String drop){
        super(id,name,contact);
        this.pickup=pickup;
        this.drop=drop;
    }
   public  void display(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Contact: "+contact);
        System.out.println("Pickup Location: "+pickup);
        System.out.println("Drop Location: "+drop);
    }
}
class Driver extends person{
    protected String carNumber;
    protected String carModel;
    Driver(int id, String name, String contact, String carNumber, String carModel){
        super(id,name,contact);
        this.carNumber=carNumber;
        this.carModel=carModel;
    }
    public void display(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Contact: "+contact);
        System.out.println("Car Number: "+carNumber);
        System.out.println("Car Model: "+carModel);
    }   
}
class Ride {
    private int rideId;
    private customer customer;
    private Driver driver;
    private double fare;
  private Double distance;
  public static final double RATE_PER_KM = 20.0; // Example rate per kilometer //ye jar ik km ka 20 lega

    public Ride(int rideId, customer customer, Driver driver, double distance) {
        this.rideId = rideId;
        this.customer = customer;
        this.driver = driver;
        this.distance = distance;
        this.fare = distance*RATE_PER_KM;
      
    }

    public void startRide() {
     
        System.out.println("Ride started for customer " + customer.name + " with driver " + driver.name);
    }

    public void endRide() {
    
        System.out.println("Ride completed. Fare: Rs." + fare);
    }
}
public class rideBooking {
    public static void main(String[] args) {
        System.out.println("--------Customer Details:--------");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Customer ID: ");
        int id=sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.print("Enter customer Name:");
        String name=sc.nextLine();
        System.out.print("Enter customer Contact:");
        String contact=sc.nextLine();
        System.out.print("Enter Pickup Location:");
        String pickup=sc.nextLine();
         System.out.print("Enter Drop Location:");
        String drop=sc.nextLine();
        customer c=new customer(id, name, contact, pickup, drop);
       

        System.out.println("--------Driver Details:--------");
        System.out.print("Enter Driver ID: ");              
        int did=sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.print("Enter Driver Name:");
        String dname=sc.nextLine(); 
        System.out.print("Enter Driver Contact:");              
        String dcontact=sc.nextLine();
        System.out.print("Enter Car Number:");
        String carNumber=sc.nextLine();
        System.out.print("Enter Car Model:");           
        String carModel=sc.nextLine();
        Driver d=new Driver(did, dname, dcontact, carNumber, carModel);
          c.display();
        d.display();
        System.out.println("--------Ride Details:--------");
         System.out.print("Enter Distance (in km): ");
        double distance = sc.nextDouble();
        Ride ride=new Ride( 10, c, d,  distance);
        ride.startRide();   
        ride.endRide();

    }
}
    

