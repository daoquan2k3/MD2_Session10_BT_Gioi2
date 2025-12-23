package ss10;

import java.util.Scanner;

public class ss10_gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car c = new Car();
        c.printStatus();
    }
    public static class Car {
        private int currentSpeed = 0;
        public int accelerate () {
            return currentSpeed += 10;
        }
        public int accelerate (int speed) {
            return currentSpeed += speed;
        }
        public int accelerate (int speed, int second) {
            return currentSpeed += speed * second;
        }

        public void printStatus() {
            System.out.println("Car accelerates by default: +10 km/h");
            System.out.printf("Current speed: %d km/h\n", accelerate());
            System.out.println("Car accelerates by +20 km/h");
            System.out.printf("Current speed: %d km/h\n", accelerate(20));
            System.out.println("Car accelerates +20 km/h (speed x time)");
            System.out.printf("Current speed: %d km/h\n", accelerate(10, 2));
        }
    }
}
