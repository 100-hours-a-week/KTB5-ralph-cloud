package com.ralph.soccer;
import java.util.Random;

public abstract class Defender extends Person {

    Defender(String name) {
        super(name);
    }

    @Override
    public void introduce() {
        System.out.println("수비수 " + this.getName() + " 등장! 앞을 막아섭니다");
        System.out.println();
    }

    public abstract String getDefenderType();

    public abstract String block(String skill);
}
