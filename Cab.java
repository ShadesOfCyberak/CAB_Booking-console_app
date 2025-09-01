import java.util.*;

public class Cab {
    int id;
    String name;
    String username, password;
    List<Booking> rides = new ArrayList<>();
    String carType;
    char currentPoint = 'A';
    String reg_num = "";
    int earnings;
    public Cab(int id,String username,String pass, String reg_num){
        this.id = id;
        this.username = username;
        this.password = pass;
        this.reg_num = reg_num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Driver Name: ");
        name = sc.next();
        carType = getCabType();
    }

    private String getCabType(){
        Scanner sc = new Scanner(System.in);
        boolean valid_type = false;
        String cabType = "";
        do {
            System.out.print("Enter Cab Type(1. Mini, 2. Sedan, 3. SUV): ");
            int typeNum = sc.nextInt();
            if (typeNum < 1 || typeNum > 3) {
                System.out.println("Invalid Cab Type");
            } else {
                valid_type = true;
                cabType = (typeNum == 1 ? "Mini" : (typeNum == 2 ? "Sedan" : "SUV"));
            }
        } while (!valid_type);
        return cabType;
    }

    public boolean checkCred(String username, String pass) {
        return (Objects.equals(this.username, username) && Objects.equals(password, pass));
    }

    public void book(Booking booking) {
        rides.add(booking);
        earnings += booking.fare;
        currentPoint = booking.drop;
    }

    public void showRides(){
        if(rides == null){
            System.out.println("No Rides Yet!\n");
            return;
        }
        System.out.printf("\n%5s | %8s | %8s | %8s | %5s\n", "Id", "PickUp", "Drop", "Client Name", "Fare");
        for(Booking ride: rides){
            System.out.println(ride);
        }
        System.out.println();
    }

    public void showDetails() {
        System.out.println("Driver Name : "+name);
        System.out.println("Total Rides : "+rides.size());
        System.out.println("Earnings : "+earnings);
        if(!rides.isEmpty()) {
            showRides();
        }
    }

    @Override
    public String toString(){
        return String.format("%9s | %12s | %12s | %9s",username,name,rides.size(),earnings);
    }
}
