public class HourlyPricing implements PricingStrategy{

  public double calculatePrice(ParkingTicket ticket){
    long durationinMillis = ticket.duration();
    long hours = (long)Math.ceil(durationinMillis/(1000.0*60*60));
    VehicleType type = ticket.getVehicle().getvehicleType();
    double ratePerHour;
    switch(type){
      case BIKE:
        ratePerHour = 10;
        break;

      case CAR:
        ratePerHour = 20;
        break;
        
      case TRUCK:
        ratePerHour = 30; 
        break;
      default:
        ratePerHour = 20;   
    }

    double amount= ratePerHour*hours;

    return amount;




  }

  
}
