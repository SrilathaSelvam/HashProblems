public class Problem8_ParkingLotHashing {

    String[] parking = new String[500];

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % parking.length;
    }

    public void parkVehicle(String plate) {

        int index = hash(plate);

        while (parking[index] != null) {
            index = (index + 1) % parking.length;
        }

        parking[index] = plate;

        System.out.println("Parked at spot " + index);
    }

    public static void main(String[] args) {

        Problem8_ParkingLotHashing lot = new Problem8_ParkingLotHashing();

        lot.parkVehicle("ABC123");
        lot.parkVehicle("XYZ999");
    }
}