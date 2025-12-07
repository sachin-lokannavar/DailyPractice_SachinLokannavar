class vehicle {
    void bike() {
        System.out.println("BIKES ARE FASTER");
    }
}

class bike extends vehicle {
    void sportsbike() {
        System.out.println("THESE BIKES ARE FASTER");
    }
}

public class UpDowncasting {
    public static void main(String[] args) {

        vehicle v = new bike();
        v.bike();

        bike b = (bike) v;
        b.sportsbike();

    }
}