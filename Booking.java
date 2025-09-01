public class Booking {
    int id;
    char pickUp, drop;
    Cab cab;
    Client client;
    int fare;
    public Booking(int id, char pickUp, char drop, Client client, Cab cab, int fare){
        this.id = id;
        this.pickUp = pickUp;
        this.drop = drop;
        this.fare = fare;
        this.cab = cab;
        this.client = client;
    }
    @Override
    public String toString(){
        return String.format("%5d | %8s | %8s | %11s | %5d", id, pickUp, drop, client.name, fare);
    }
}
