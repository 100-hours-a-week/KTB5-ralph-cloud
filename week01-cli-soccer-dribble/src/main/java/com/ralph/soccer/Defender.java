package com.ralph.soccer;
import java.util.Random;

public class Defender extends Person{

    // 수비수 종류 : 태클형 , 몸싸움형
    private static final String[] TYPE = {"태클형","몸싸움형"};

    private final String defenderType;

    Random rd = new Random();

    Defender(String name){
        super(name);
        this.defenderType=TYPE[rd.nextInt(TYPE.length)];
    }

    @Override
    public void introduce(){
        System.out.println("수비수 "+ this.getName() + " 등장! 앞을 막아섭니다");
        System.out.println();
    }

    public String getDefenderType(){
        return defenderType;
    }
}
