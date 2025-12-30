public class Passenger{
    private int destination;
    private String rideType;
    private int rideId;
    private int fare;


    public Passenger(int destination,String rideType){//user defined constructor
        this.destination=destination;
        this.rideType=rideType;
    }
    public Passenger(){

    }
    public int getDestination() {
        return destination;
    }
    public void setDestination(int destination) {
        this.destination = destination;
    }
    public String getRideType() {
        return rideType;
    }
    public void setRideType(String rideType) {
        this.rideType = rideType;
    }
    public int getRideId() {
        return rideId;
    }
    public void setRideId(int rideId) {
        this.rideId = rideId;
    }
    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }
}