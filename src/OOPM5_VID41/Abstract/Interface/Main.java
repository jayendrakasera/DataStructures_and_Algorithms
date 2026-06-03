package OOPM5_VID41.Abstract.Interface;

public class Main {
    public static void main(String[] args) {

        Car car = new Car();
         car.start();
         car.acc();
         car.brake();
         car.stop();



         NiceCar newCar = new NiceCar();
         newCar.start();
         newCar.startMusic();
         newCar.upgradeEngine();
        newCar.start();
    }
}
