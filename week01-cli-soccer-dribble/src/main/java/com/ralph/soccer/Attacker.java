package com.ralph.soccer;

public class Attacker extends Person{

    public Attacker(String name){
        super(name);
    }

    @Override
    public void introduce(){
        System.out.println();
        System.out.println("대한민국의 희망, " + this.getName() + " 선수가 공을 잡았습니다!");
        System.out.println("스페인 골문을 향해 달려갑니다!");
        System.out.println();
    }

    public String useSkill(String skill) {
        switch (skill){
            case "1": return "헛다리 짚기";
            case "2": return "치고 달리기";
            case "3": return "알까기";
            default: return "";
        }
    }

    public String askDirection(String direction){
        if(direction.equals("1")){
            return "왼쪽";
        } else if (direction.equals("2")) {
            return "가운데";
        }else if(direction.equals("3")) {
            return "오른쪽";
        }else{
            return "";
        }
    }

}
