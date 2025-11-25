package com.springBasic;

import org.springframework.stereotype.Component;

@Component
public class TataMotorsImpl implements TataMotors{

    @Override
    public int getManufacturingYear() {
        return 2024;
    }

    @Override
    public int getModel() {
        return 2024;
    }
}
