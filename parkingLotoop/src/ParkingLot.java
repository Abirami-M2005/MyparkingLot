import java.util.ArrayList;
public class ParkingLot {
  ArrayList<ParkingFloor> parkingFloors = new ArrayList<>();
  public ParkingLot(){

    this.parkingFloors = new ArrayList<>();
  }

  void addFloors(ParkingFloor floor){
    parkingFloors.add(floor);
  }

  ParkingTicket park(Vehicle vehicleToPark){
    for(ParkingFloor floor:parkingFloors){
      ParkingSlot slot = floor.park(vehicleToPark);
      if(slot!=null){
        ParkingTicket ticket = new ParkingTicket(vehicleToPark,slot);
        return ticket;
      }
  

    }
    return null;
  }
  double exit(ParkingTicket ticket,PricingStrategy pricing ){
    ticket.closeTicket();
    ParkingSlot slot = ticket.getSlot();
    double amount = pricing.calculatePrice(ticket);
    slot.unpark();
    return amount;
  }


  
}
