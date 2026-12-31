package com.ralph.soccer;
import java.util.Random;

public class Defender extends Person{

    Random rd = new Random();

    // 수비수 종류 : 태클형 , 몸싸움형
    String[] type = {"태클형","몸싸움형"};


    @Override
    public void introduce(String name){
        System.out.println("수비수 "+ name + " 등장! 앞을 막아섭니다");
        System.out.println();
    }

    // 하나의 메서드는 하나의 역할만 담당
    public String selectDefenderType(){
        return type[rd.nextInt(type.length)];
    }
}
