import java.util.*;

public class Client {
    int id;
    String name;
    String username,password;
    List<Booking> rides = new ArrayList<>();
    public Client(int id, String username, String pass) {
        Scanner sc = new Scanner(System.in);
        this.username = username;
        this.password = pass;
        this.id = id;
        System.out.print("Enter your name: ");
        name = sc.next();
    }

    public boolean checkCred(String username, String pass) {
        return (this.username.equals(username) && Objects.equals(password, pass));
    }

    public void book(Booking booking) {
        rides.add(booking);
    }

    public void showRides() {
        if(rides == null){
            System.out.println("No Rides Yet!\n");
            return;
        }
        System.out.printf("\n%5s | %8s | %8s | %11s | %5s\n", "Id", "PickUp", "Drop", "Driver Name", "Fare");
        for(Booking ride: rides){
            System.out.printf("%5d | %8s | %8s | %11s | %5d\n", ride.id, ride.pickUp, ride.drop, ride.cab.name, ride.fare);
        }
        System.out.println();
    }
}
