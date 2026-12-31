package com.ralph.soccer;
import java.util.Random;

public class Validator {
    Random rd = new Random();

    // 이 메서드는 수비수 와 공격수 사이에서 성공 과 실패를 판단하는 역할
    public String validateAttackerAndDefender(String attackerSkill , String defenderType){
        // 공격자가 승리하는 경우
        if((attackerSkill.equals("헛다리 짚기")&&defenderType.equals("태클형"))||(attackerSkill.equals("치고 달리기")&&defenderType.equals("몸싸움형"))){
               return "Attacker";
        }
        // 수비수 타입이 무엇이든 간에 공격수 스킬이 알까기 이면 50% 확률 랜덤
        else if (attackerSkill.equals("알까기")){
            if(rd.nextInt(2)==0){
                return "Attacker";
            }else{
                return "Defender";
            }
        }else {
            return "Defender";
        }
    }

    public String validateAttackerAndGoalkeeper(String attackerDirection , String goalkeeperDirection){
        if(attackerDirection.equals(goalkeeperDirection)){
            return "Goalkeeper";
        }else{
            return "Attacker";
        }
    }
}
