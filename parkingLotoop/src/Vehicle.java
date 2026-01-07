public abstract class Vehicle {
  private String registrationNumber;
  private VehicleType type;

  Vehicle(String registrationNumber,VehicleType type){
    this.registrationNumber = registrationNumber;
    this.type = type;
 
  }
  String getregistrationNumber(){
    return registrationNumber;
  }

  VehicleType getvehicleType(){
    return type;

  }
  
}
