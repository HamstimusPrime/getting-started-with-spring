package main;

import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;

@Component
public class ParrotOld {
    private String name;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @PostConstruct
    public void init() {
        this.name = "Musaaayy!!";
        System.out.println("initialized fuckers!");
    }
}
