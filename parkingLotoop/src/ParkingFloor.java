import java.util.ArrayList;
public class ParkingFloor {
  private int floorNumber;
  private ArrayList<ParkingSlot>slots = new ArrayList<>();

  public ParkingFloor(int floorNumber){
    this.floorNumber = floorNumber;
    this.slots = new ArrayList<>();
  }

  void addSlot(ParkingSlot slotToAdd){

    slots.add(slotToAdd);
  }

  ParkingSlot findASlot(Vehicle vehicleToPark){

    for(ParkingSlot slot:slots){
      if(slot.isFree()&&slot.sizing(vehicleToPark)){
        return slot;
      }

    }
    return null;
  }

  ParkingSlot park(Vehicle vehicleToPark){

    ParkingSlot slot = findASlot(vehicleToPark);

    if (slot==null){
      return null;
    }
    slot.park(vehicleToPark);
    return slot;

  }
  
  
}
