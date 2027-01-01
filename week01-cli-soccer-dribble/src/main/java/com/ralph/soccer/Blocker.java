package com.ralph.soccer;


public class Blocker extends Defender{

    private static final String DEFENDER_TYPE = "몸싸움형";

    Blocker(String name){
        super(name);
    }

    @Override
    public String getDefenderType(){
        return DEFENDER_TYPE;
    }

    @Override
    public String getWeakSkill(){
        return "치고 달리기";
    }

}
