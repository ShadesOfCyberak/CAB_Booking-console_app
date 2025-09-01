import java.util.*;

public class CABBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Cab> cabs = new ArrayList<>();
    static List<Client> clients = new ArrayList<>();
    static List<Booking> allBookings = new ArrayList<>();
    static int totalCabs = 0;
    static int totalClients = 0;
    static int totalbookings = 0;

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.printf("%31s\n","Byte Rush'25");
        System.out.println("==================================================");
        while(true) {
            System.out.print("\n1. New User Sign Up\n2. Existing User Login\n3. Exit\nEnter your choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1 -> signUp();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    private static void signUp() {
        System.out.print("1. Register as Client\n2. Register your cab\nEnter your choice: ");
        int choice = sc.nextInt();
        switch (choice){
            case 1 -> {
                String username = getUsername();
                System.out.print("Enter your new Password: ");
                String pass = sc.next();
                clients.add(new Client(++totalClients,username,pass));
                System.out.println("User Registration Successful!\n");
            }
            case 2 -> {
                String username = getUsername();
                System.out.print("Enter your new Password: ");
                String pass = sc.next();
                boolean invalid_reg = false;
                String reg_num;
                do {
                    System.out.print("Enter RTO number (\"TN00XX0000\"): ");
                    reg_num = sc.next();
                    if(reg_num.length() <9 || reg_num.length() >10){
                        System.out.println("Invalid Registration number.");
                    }else {
                        invalid_reg = true;
                    }
                }while(!invalid_reg);
                boolean already_exist = ExistReg_number(reg_num);
                if(!already_exist) {
                    cabs.add(new Cab(++totalCabs, username, pass, reg_num));
                    System.out.println("Cab Registration Successful!\n");
                }
            }
            default -> System.out.println("Invalid Choice!");
        }
    }

    private static boolean ExistReg_number(String reg_num) {
        for(Cab cab:cabs){
            if(Objects.equals(cab.reg_num, reg_num)){
                System.out.println("Registration Number already exists.\n\n");
                return true;
            }
        }
        return false;
    }

    private static String getUsername(){
        String username;
        boolean already_exist = false;
        while (true) {
            System.out.print("Enter your new username (without space between): ");
            username = sc.next();
            for(Cab user: cabs){
                if(Objects.equals(user.username, username)) {
                    System.out.println("Username Already exists.");
                    already_exist = true;
                }
            }
            for(Client user: clients){
                if(Objects.equals(user.username, username)) {
                    System.out.println("Username Already exists.");
                    already_exist = true;
                }
            }
            if(username.equals("admin")){
                System.out.println("Cannot create username as admin");
            }
            if(!already_exist)
                return username;
            already_exist = false;
        }
    }

    private static void login() {
        int maxAttempts = 3;
        while(maxAttempts>0) {
            System.out.print("Enter username: ");
            String username = sc.next();
            System.out.print("Enter password: ");
            String pass = sc.next();
            for (Client user : clients) {
                if(user.checkCred(username,pass)){
                    System.out.println("Login Successful!\n\n\n");
                    clientDashboard(user);
                    return;
                }
            }
            for (Cab user : cabs) {
                if(user.checkCred(username,pass)){
                    System.out.println("Login Successful!\n\n\n");
                    driverDashboard(user);
                    return;
                }
            }
            if(username.equals("admin") && pass.equals("admin123")){
                System.out.println("Login Successful!\n\n\n");
                adminDashboard();
                return;
            }
            System.out.println("Invalid Credentials.");
            maxAttempts--;
            if(maxAttempts>0)
                System.out.println("Try Again.");
        }
        System.out.println("Max Login Attempts reached!\n");
    }

    private static void clientDashboard(Client user) {
        System.out.println("\n-----------------------------------");
        System.out.printf("%25s\n","Client Dashboard");
        System.out.println("-----------------------------------");
        System.out.println("Hello, "+user.name+" !\n");
        while(true){
            System.out.print("1. Book Cab\n2. My Rides\n3.Logout\nEnter your choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1 -> {
                    boolean valid_pickUp = false;
                    char pickUp;
                    do {
                        System.out.print("Enter pickUp Location (A-G): ");
                        pickUp = sc.next().toUpperCase().charAt(0);
                        if(pickUp>'G'){
                            System.out.println("Invalid Location");
                        }else{
                            valid_pickUp = true;
                        }
                    }while(!valid_pickUp);
                    boolean valid_drop = false;
                    char drop;
                    do{
                        System.out.print("Enter Drop Location (A-G): ");
                        drop = sc.next().toUpperCase().charAt(0);
                        if(pickUp==drop){
                            System.out.println("PickUp location cannot be your drop location");
                        }else if(drop>'G'){
                            System.out.println("Invalid Location");
                        }else{
                            valid_drop = true;
                        }
                    }while(!valid_drop);
                    Cab cab = getCabType(pickUp);
                    if(cab == null){
                        System.out.println("Cancelling Booking...\n");
                        break;
                    }
                    String cabType = cab.carType;
                    int fare = calculateFare(pickUp, drop, cabType);
                    sc.reset();
                    System.out.print("Your Fare will be Rs. "+fare+"\nEnter 'Y' to confirm booking: ");
                    char confirm = sc.next().toUpperCase().charAt(0);
                    if(confirm == 'Y') {
                        Booking booking = new Booking(++totalbookings, pickUp, drop, user, cab, fare);
                        user.book(booking);
                        cab.book(booking);
                        allBookings.add(booking);
                        System.out.println("Booking Successful");
                        System.out.println("Id: "+totalbookings+"\nPickUp Location: "+pickUp+"\nDrop Location: "+drop+"\nCabType: "+cabType+"\nCab Registration Number: "+cab.reg_num+"\nCab Owner: "+cab.name+"\n");
                    }else{
                        System.out.println("Cancelling Booking...\n");
                    }
                }
                case 2 -> user.showRides();
                case 3 -> {
                    System.out.println("Logging Out...\n");
                    return;
                }
                default -> System.out.println("Invalid Choice!\n");
            }
        }
    }

    private static Cab getCabType(char pickUp){
        boolean confirmed;
        Cab cab;
        do {
            confirmed = true;
            boolean valid_type = false;
            String cabType = "";
            do {
                System.out.print("Enter Cab Type(1. Mini, 2. Sedan, 3. SUV, 4. Go Back): ");
                int typeNum = sc.nextInt();
                if(typeNum == 4){
                    return null;
                }
                if (typeNum < 1 || typeNum > 3) {
                    System.out.println("Invalid Cab Type");
                } else {
                    valid_type = true;
                    cabType = (typeNum == 1 ? "Mini" : (typeNum == 2 ? "Sedan" : "SUV"));
                }
            } while (!valid_type);
            cab = checkNearbyCab(pickUp, cabType);
            if (cab == null) {
                System.out.println("No " + cabType + " Cabs found\n");
                confirmed = false;
            }
        }while(!confirmed);
        return cab;
    }

    private static int calculateFare(char pickUp, char drop, String cabType) {
        int distance = Math.abs(pickUp - drop);
        if(cabType.equals("Mini"))
            return distance*15;
        else if(cabType.equals("Sedan"))
            return distance*20;
        return distance*25;
    }

    private static Cab checkNearbyCab(char pickUp, String cabType) {
        Cab nearby_cab = null;
        int min_distance = Integer.MAX_VALUE;
        for(Cab cab: cabs){
            if(cab.carType.equals(cabType)) {
                int distance = Math.abs(pickUp - cab.currentPoint);
                if (nearby_cab == null) {
                    nearby_cab = cab;
                    min_distance = distance;
                }else{
                    if(distance<min_distance || (distance == min_distance && cab.earnings<nearby_cab.earnings)){
                        nearby_cab = cab;
                        min_distance = distance;
                    }
                }
            }
        }
        return nearby_cab;
    }

    private static void driverDashboard(Cab user) {
        System.out.println("\n-----------------------------------");
        System.out.printf("%25s\n","Driver Dashboard");
        System.out.println("-----------------------------------");
        System.out.println("Hello, "+user.name+" !\n");
        while(true) {
            System.out.print("1. My Rides\n2. Logout\nEnter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> user.showRides();
                case 2 -> {
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void adminDashboard() {
        System.out.println("\n***********************************");
        System.out.printf("%25s\n","Admin Dashboard");
        System.out.println("***********************************");
        System.out.println("Welcome, Admin !\n");
        while(true) {
            System.out.print("1. Show Bookings\n2. Specific Driver Report\n3. Overall Report\n4. Remove Driver\n5. Logout\nEnter your choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1 -> {
                    System.out.printf("\n%5s | %8s | %8s | %8s | %5s\n", "Id", "PickUp", "Drop", "Client Name", "Fare");
                    for(Booking ride: allBookings){
                        System.out.println(ride);
                    }
                    System.out.println("\n");
                }
                case 2 -> {
                    boolean valid_user = false;
                    do {
                        System.out.print("Enter driver username: ");
                        String username = sc.next();
                        for (Cab driver : cabs) {
                            if (Objects.equals(driver.username, username)) {
                                driver.showDetails();
                                valid_user = true;
                            }
                        }
                        if(!valid_user)
                            System.out.println("Invalid Username!");
                    }while(!valid_user);
                }
                case 3 -> {
                    System.out.println("\nOverall Report");
                    System.out.println("Total Driver/Cabs: "+cabs.size());
                    System.out.println("Total Earnings: "+calculateTotalEarnings());
                    System.out.printf("\n%9s | %12s | %12s | %9s\n","username","Driver Name","Total Rides","Earnings");
                    for(Cab driver:cabs){
                        System.out.println(driver);
                    }
                }
                case 4 -> {
                    boolean valid_user = false;
                    do {
                        System.out.print("Enter driver username: ");
                        String username = sc.next();
                        for (Cab driver : cabs) {
                            if (Objects.equals(driver.username, username)) {
                                cabs.remove(driver);
                                System.out.println("Removed username: "+username+"\n");
                                valid_user = true;
                            }
                        }
                        if(!valid_user)
                            System.out.println("Invalid Username!");
                    }while(!valid_user);
                }
                case 5 -> {
                    return;
                }
                default -> System.out.println("Invalid Choice\n");
            }
        }
    }

    private static int calculateTotalEarnings() {
        int total = 0;
        for(Cab driver:cabs){
            total += driver.earnings;
        }
        return total;
    }
}
