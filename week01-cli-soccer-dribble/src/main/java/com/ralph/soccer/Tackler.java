package com.ralph.soccer;

import java.util.Random;

public class Tackler extends Defender {

    private static final String DEFENDER_TYPE = "태클형";

    Random rd = new Random();

    Tackler(String name) {
        super(name);
    }

    @Override
    public String getDefenderType() {
        return DEFENDER_TYPE;
    }

    @Override
    public String block(String skill) {

        if (skill.equals("치고 달리기")) {
            return "Defender";
        } else if (skill.equals("알까기")) {
            if (rd.nextInt(2) == 0) {
                return "Attacker";
            } else {
                return "Defender";
            }
        } else {
            return "Attacker";
        }
    }

}
