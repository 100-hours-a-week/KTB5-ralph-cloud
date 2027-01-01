package com.ralph.soccer;
import java.util.Random;

public class Goalkeeper extends Person{

    private static final String[] DIRECTION = {"왼쪽","가운데","오른쪽"};
    Random rd = new Random();

    public Goalkeeper(String name){
        super(name);
    }

    @Override
    public void introduce(){
        System.out.println("마지막 관문! 골키퍼 "+ this.getName()+ " 등장!");
        System.out.println("골문 앞을 든든하게 지키고 있습니다. 이제 1대1 승부입니다!");
        System.out.println();
    }

    // 하나의 메서드는 하나의 역할만 담당
    public String selectDirection(){
        return DIRECTION[rd.nextInt(DIRECTION.length)];
    }

    public String block(String goalkeeperDirection,String attackerDirection){
        if(attackerDirection.equals(goalkeeperDirection)){
            return "Goalkeeper";
        }else{
            return "Attacker";
        }
    }
}

