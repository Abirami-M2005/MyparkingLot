
public class ParkingSlot { 
  private String slotId;
  private Vehicle parkedVehicle;
  private SlotType slottype;

  public ParkingSlot(String slotId,SlotType slottype){
    this.slotId= slotId;
    this.parkedVehicle = null;
    this.slottype = slottype;

  }

  boolean isFree(){
    return parkedVehicle == null;
  }
  boolean sizing(Vehicle vehicletopark){
    if(vehicletopark.getvehicleType()==VehicleType.BIKE&&slottype==SlotType.SMALL){
      return true;
    }
    if(vehicletopark.getvehicleType()==VehicleType.CAR&&slottype==SlotType.MEDIUM){
      return true;
    }
     if(vehicletopark.getvehicleType()==VehicleType.TRUCK&&slottype==SlotType.LARGE){
      return true;
    }
    return false;

  }

  void park(Vehicle vehicletopark){
    if(!isFree()){
      throw new IllegalStateException("Parking slot is occupied");
    }
    if(!sizing(vehicletopark)){
      throw new IllegalStateException("Vehicle does not fit here");

    }
    parkedVehicle= vehicletopark;

  }
  void unpark(){
    parkedVehicle = null;
  }
  
}
