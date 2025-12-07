interface camera {
    void takephoto();
}
interface phone {
    void call();
}
public class smartdevice implements camera, phone{
    public void takephoto() {
        System.out.println("Taking photo");
    }
    public void call() {
        System.out.println("Calling");
    }
    public static void main(String[] args) {
        smartdevice sd = new smartdevice();
        sd.takephoto();
        sd.call();
    }
}