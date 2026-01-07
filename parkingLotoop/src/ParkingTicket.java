public class ParkingTicket {
  private long entryTime;
  private long exitTime;
  private Vehicle vehicle;
  private ParkingSlot slot;

  public ParkingTicket(Vehicle vehicle,ParkingSlot slot){
    this.vehicle=vehicle;
    this.slot= slot;
    this.entryTime= System.currentTimeMillis();

  }
  public void closeTicket(){
    this.exitTime=System.currentTimeMillis();
  }

  public long duration(){
    return (exitTime-entryTime);
  }

  public Vehicle getVehicle(){
    return vehicle;
  }
  public ParkingSlot getSlot(){
    return slot;

  }
  

  
}
