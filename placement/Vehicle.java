class Vehicle {

    String plate, type, ownerName;

    Vehicle(String plate) {
        this(plate, "Car", "Unknown");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    long ratePerHourPaise(String type) {

        return type.equalsIgnoreCase("Bike") ? 2000 :
               type.equalsIgnoreCase("Truck") ? 8000 : 4000;
    }

    long feeForMinutes(long minutes, Vehicle v, int extras) {

        long hourlyRate = ratePerHourPaise(v.type);

        long base = (minutes * hourlyRate + 59) / 60;

        long extra = ((extras & VALET) != 0 ? 1000 : 0)
                   + ((extras & COVERED) != 0 ? 500 : 0)
                   + ((extras & EV_CHARGING) != 0 ? 1500 : 0);

        return base + extra;
    }

    long calculateFee(int hours, Vehicle v) {
        return feeForMinutes(hours * 60L, v, 0);
    }

    long calculateFee(long minutes, Vehicle v) {
        return feeForMinutes(minutes, v, 0);
    }

    long calculateFee(long entry, long exit, Vehicle v) {

        if (exit < entry)
            throw new IllegalArgumentException("Exit before entry");

        return feeForMinutes(exit - entry, v, 0);
    }

    long calculateFee(long minutes, Vehicle v, String code) {

        long fee = feeForMinutes(minutes, v, 0);

        return code.equals("SAVE10") ?
                (fee * 90 + 50) / 100 : fee;
    }

    String money(long paise) {
        return "Rs. " + (paise / 100) + "." +
                String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        ParkingTicket p = new ParkingTicket();

        Vehicle[] vehicles = {
            new Vehicle("TN01A1111"),
            new Vehicle("TN02B2222", "Bike"),
            new Vehicle("TN03C3333", "Truck", "Ravi"),
            new Vehicle("TN04D4444", "Car", "Meena"),
            new Vehicle("TN05E5555", "Bike", "Kumar")
        };

        System.out.println(moneyStatic(p.calculateFee(2, vehicles[0])));

        System.out.println(p.money(p.calculateFee(90L, vehicles[1])));

        System.out.println(p.money(p.calculateFee(100L, vehicles[2], "SAVE10")));

        System.out.println(p.money(p.feeForMinutes(120, vehicles[3], VALET | COVERED)));

        System.out.println(p.money(p.calculateFee(30L, vehicles[4])));
    }

    static String moneyStatic(long p) {
        return "Rs. " + (p / 100) + "." +
                String.format("%02d", p % 100);
    }
}
