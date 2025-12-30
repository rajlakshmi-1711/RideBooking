public  class AutoRide {
    private int rideId;
    private int fare;

    public AutoRide(int rideId,int fare){//user defined constructor
        this.rideId=rideId;
        this.fare=fare;
    }

    public AutoRide(){//default constructor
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
    public void startRide(Passenger passenger){
        this.fare=50*passenger.getDestination();
        System.out.println("Ride Started");
        System.out.println(this.fare);
    }
}