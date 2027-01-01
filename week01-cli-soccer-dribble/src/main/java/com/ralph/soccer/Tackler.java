package com.ralph.soccer;


public class Tackler extends Defender {

    private static final String DEFENDER_TYPE = "태클형";

    Tackler(String name) {
        super(name);
    }

    @Override
    public String getDefenderType() {
        return DEFENDER_TYPE;
    }

    @Override
    public String getWeakSkill(){
        return "헛다리 짚기";
    }

}
