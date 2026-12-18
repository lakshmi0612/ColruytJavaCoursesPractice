package com.pluralsight;

import org.jspecify.annotations.Nullable;
import org.springframework.core.env.PropertySource;

public class BootifulPropertySource extends PropertySource<String> {

    public BootifulPropertySource(){
        super("bootifull");
    }

    @Override
    public Object getProperty(String name) {

        if(name.equalsIgnoreCase("bootiful-message")){
            return "Hello from BootyfulPropertySource!";
        }
        return null;
    }
}
