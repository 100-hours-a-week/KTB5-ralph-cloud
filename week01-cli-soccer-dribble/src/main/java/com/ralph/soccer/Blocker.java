package com.ralph.soccer;

import java.util.Random;

public class Blocker extends Defender{

    private static final String DEFENDER_TYPE = "몸싸움형";

    Random rd = new Random();

    Blocker(String name){
        super(name);
    }

    @Override
    public String getDefenderType(){
        return DEFENDER_TYPE;
    }

    @Override
    public String block(String skill){

        if(skill.equals("헛다리 짚기")){
            return "Defender";
        } else if(skill.equals("알까기")){
            if(rd.nextInt(2)==0){
                return "Attacker";
            }else{
                return "Defender";
            }
        }else {
            return "Attacker";
        }

    }

}
