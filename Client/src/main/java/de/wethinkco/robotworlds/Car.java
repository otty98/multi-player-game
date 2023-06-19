package de.wethinkco.robotworlds;




import org.codehaus.jackson.map.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class Car {

    private String color;
    private String type;

    private int price;

    public Car(String co, String types){
        this.color = co;
        this.type = types;
    }
    public Car(){

    }
    public void setColour(String colour){
        this.color = colour;
    }

    public void setType(String make) {
        this.type = make;
    }

    public String getColour() {
        return color;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public static void main(String[] args) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        Car car = new Car("Black", "BMW");
        car.setPrice(1000);

        String carString = objectMapper.writeValueAsString(car);
        System.out.println(carString);

        System.out.println(car.getColour());
        System.out.println(car.getType());
        System.out.println(car.getPrice());
//        Car car = new Car("yellow", "renault");
//        car.setPrice(1000);
//        objectMapper.writeValue(new File("car.json"), car);
//        String carAsString = objectMapper.writeValueAsString(car);
//        System.out.println(carAsString);
    }
}
