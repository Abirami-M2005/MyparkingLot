public class Main {
    public static void main(String[] args) throws InterruptedException {

        // 1. Create parking lot
        ParkingLot parkingLot = new ParkingLot();

        // 2. Create a floor
        ParkingFloor floor1 = new ParkingFloor(1);

        // 3. Add slots to the floor
        floor1.addSlot(new ParkingSlot("S1", SlotType.SMALL));
        floor1.addSlot(new ParkingSlot("M1", SlotType.MEDIUM));
        floor1.addSlot(new ParkingSlot("L1", SlotType.LARGE));

        // 4. Add floor to parking lot
        parkingLot.addFloors(floor1);

        // 5. Create a vehicle
        Vehicle car = new Car("KA-01-1234");

        // 6. Park vehicle
        ParkingTicket ticket = parkingLot.park(car);

        if (ticket == null) {
            System.out.println("Parking failed ");
            return;
        }

        System.out.println("Vehicle parked successfully!");

        // fake parking duration
        Thread.sleep(2000);

        // 7. Exit & pricing
        PricingStrategy pricing = new HourlyPricing();
        double amount = parkingLot.exit(ticket, pricing);

        // 8. Print bill
        System.out.println("Total parking fee: ₹" + amount);
    }
}
