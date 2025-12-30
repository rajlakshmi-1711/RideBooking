public class Main{
    public static void main(String[] args){
        Passenger passenger=new Passenger(12,"Cab");
        Passenger passenger1=new Passenger();
        passenger1.setDestination(32);
        passenger1.setRideType("Auto");

        if(passenger.getRideType()=="cab"){
            CabRide cabride=new CabRide();
            passenger.setRideId(cabride.getRideId());
            passenger.setFare(cabride.getFare());
            System.out.println(passenger.getRideId());
            cabride.startRide(passenger.getDestination());
        }
        if(passenger1.getRideType()=="Auto"){
            AutoRide autoride=new AutoRide();
            autoride.setRideId(1234);
            passenger1.setRideId(autoride.getRideId());
            passenger1.setFare(autoride.getFare());
            System.out.println(passenger1.getRideId());
            autoride.startRide(passenger1.getDestination());
        }
    }
}
