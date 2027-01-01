package com.ralph.soccer;

import java.util.Random;

public abstract class Defender extends Person {

    Random rd = new Random();

    Defender(String name) {
        super(name);
    }

    @Override
    public void introduce() {
        System.out.println("수비수 " + this.getName() + " 등장! 앞을 막아섭니다");
        System.out.println();
    }

    public abstract String getDefenderType();

    public abstract String getWeakSkill();

    public String block(String skill) {
        if (skill.equals("알까기")) {
            if (rd.nextInt(2) == 0) {
                return "Attacker";
            } else {
                return "Defender";
            }
        }else if(skill.equals(getWeakSkill())){
            return "Attacker";
        }else{
            return "Defender";
        }
    }
}
