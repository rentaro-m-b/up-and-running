package com.example.up_and_running;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "greeting")
public class Greeting {
    private String name;
    private String coffee;

    public String getName() {
        return this.name;
    }

    public String getCoffee() {
        return this.coffee;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCoffee(String coffee) {
        this.coffee = coffee;
    }
}
