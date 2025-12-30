public class CabRide {

    private int rideId;
    private int fare;

    public CabRide(int rideId,int fare){//user defined contstructor
        this.rideId=rideId;
        this.fare=fare;
    }
    public CabRide(){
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
    public void startRide(int Destination){
        this.fare=50*Destination;
        System.out.println("Ride Started");
        System.out.println(this.fare);
    }
}