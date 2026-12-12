//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
interface Transport{
    void move();
}
class Car implements Transport{
    public void move(){
        System.out.println("машина едет");
    }
        }
class Bike implements Transport{
    public void move(){
        System.out.println("велосипед едет");
    }
}
class TransportManager{
    public void startTransport(Transport transport){
        transport.move();
    }
}
public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();
        TransportManager c= new TransportManager();
        c.startTransport(car);
        c.startTransport(bike);
    }
}