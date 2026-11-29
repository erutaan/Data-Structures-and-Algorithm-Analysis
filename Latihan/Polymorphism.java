class Pesawat {
    String aircraftRegistration;

    void takeoff() { // method tidak terhapus ketika dioveride
        System.out.println("Pesawat sedang takeoff");
    }

    void landing() { // method tidak terhapus ketika dioveride
        System.out.println("Pesawat sedang landing");
    }
}

class AirbusA320 extends Pesawat {
    @Override 
    void takeoff() { // overide class parent Pesawat untuk takeoff()
        System.out.println("Airbus A320 " + aircraftRegistration + " sedang takeoff");
    }

    @Override
    void landing() { // overide class parent Pesawat untuk landing()
        System.out.println("Airbus A320 " + aircraftRegistration + " sedang landing");
    }
}

class BoeingB737 extends Pesawat {
    @Override
    void takeoff() { // overide class parent Pesawat untuk takeoff()
        System.out.println("Boeing B737 " + aircraftRegistration + " sedang takeoff");
    }

    @Override
    void landing() { // overide class parent Pesawat untuk landing()
        System.out.println("Boeing B737 " + aircraftRegistration + " sedang landing");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Pesawat pesawat1 = new AirbusA320();
        Pesawat pesawat2 = new BoeingB737();
        Pesawat pesawat3 = new Pesawat();

        pesawat1.aircraftRegistration = "PK-GQN";
        pesawat2.aircraftRegistration = "PK-BBF";

        pesawat1.takeoff(); // overide class parent Pesawat
        pesawat2.takeoff(); // overide class parent Pesawat
        pesawat3.takeoff(); // mengikuti class parent

        pesawat1.landing(); // overide class parent Pesawat
        pesawat2.landing(); // overide class parent Pesawat
        pesawat3.landing(); // mengikuti class parent
    }
}
