package com.springBasic;

public class Bus implements Vehicle{

    private TataMotors tataMotors;
    private String make;
    private Double price;

    public Bus() {
    }

    public Bus(TataMotors tataMotors) {
        this.tataMotors = tataMotors;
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
        return "Mileage of Bus : 18Kmpl";
    }

    @Override
    public String getFuelType() {
        return "Fuel Type of Bus : Diesel";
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
