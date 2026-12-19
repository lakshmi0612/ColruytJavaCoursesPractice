package com.example.configurationPractice;

import org.springframework.core.env.PropertySource;

public class AppConfigurationSource extends PropertySource<String> {
    public AppConfigurationSource(){
        super("appConfiguration");
    }

    @Override
    public Object getProperty(String name) {

        if(name.equalsIgnoreCase("app.owner")){
            return "lux";
        } else if (name.equalsIgnoreCase("app.department")) {

            return "CSE";

        } else if (name.equalsIgnoreCase("app.environment")) {

            return "Development";

        }
        return null;
    }
}
