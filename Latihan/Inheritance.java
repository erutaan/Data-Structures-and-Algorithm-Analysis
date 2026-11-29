class Pesawat {
    String aircraftRegistration;

    void takeoff() {
        System.out.println("Pesawat dengan registrasi " + aircraftRegistration + " sudah takeoff");
    }
    void landing() {
        System.out.println("Pesawat dengan registrasi " + aircraftRegistration + " sudah landing");
    }
}

class AirbusA320 extends Pesawat { //class ini mempunyai extend dari class Pesawat
    void tampilkanTipe() {
        System.out.println("Ini adalah Airbus A320 dengan registrasi " + aircraftRegistration);
    }
}

class BoeingB737 extends Pesawat { //class ini mempunyai extend dari class Pesawat
    void tampilkanTipe() {
        System.out.println("Ini adalah Boeing B737 dengan registrasi " + aircraftRegistration);
}
}

public class Inheritance {
    public static void main(String[] args) {
        AirbusA320 pesawat1 = new AirbusA320();
        BoeingB737 pesawat2 = new BoeingB737();

        pesawat1.aircraftRegistration = "PK-GQN";
        pesawat2.aircraftRegistration = "PK-BBF";

        pesawat1.tampilkanTipe();
        pesawat1.takeoff(); //class ini mempunyai extend dari class Pesawat
        
        pesawat2.tampilkanTipe();
        pesawat2.takeoff(); //class ini mempunyai extend dari class Pesawat

        pesawat1.landing(); //class ini mempunyai extend dari class Pesawat
        pesawat2.landing(); //class ini mempunyai extend dari class Pesawat
    }
}
