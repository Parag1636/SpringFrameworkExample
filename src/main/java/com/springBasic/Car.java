package com.springBasic;

public class Car implements Vehicle{

    private TataMotors tataMotors;
    private String make;
    private Double price;

    public Car(TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }

    public Car() {
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setTataMotors(TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }

    @Override
    public String getMileage() {
        return "Mileage of Car : 30Kmpl";
    }

    @Override
    public String getFuelType() {
        return "Fuel Type of Car : Petrol + CNG";
    }

    @Override
    public int getModel() {
        return this.tataMotors.getModel();
    }

    @Override
    public int getManufacturingYear() {
        return this.tataMotors.getManufacturingYear();
    }
}
