package edu.hut.zh.Vehicles;

public class Test {
    public static void main(String[] args) {

        Car car = new Car("奔驰", "白色", 5);
        Truck truck = new Truck("福田", "红色", 6.5);
        car.showCar();
        truck.showTruck();


        Vehicles[] vehicles = new Vehicles[]{
                new Car("奔驰", "白色", 5),
                new Car("奔驰2", "蓝色", 6),
                new Truck("福田", "红色", 6.5)
        };

        for (Vehicles vehicle : vehicles) {
            System.out.println(vehicle.getBrand() + "车是否可以充电:" + isChargable(vehicle));
        }
    }

    public static boolean isChargable(Vehicles vehicle) {
        return vehicle instanceof chargeable;
    }
}
