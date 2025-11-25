package com.springBasic;

import org.springframework.stereotype.Component;

@Component
public class RangeRover implements TataMotors{

    @Override
    public int getManufacturingYear() {
        return 2025;
    }

    @Override
    public int getModel() {
        return 2025;
    }

    public String getCompany() {
        return "Range Rover";
    }
}
