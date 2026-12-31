package com.ralph.soccer;
import java.io.*;

public class Main {

    public static Defender defender1 = new Defender("푸욜");
    public static Defender defender2 = new Defender("라모스");
    public static Goalkeeper goalkeeper = new Goalkeeper("카시야스");
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static Validator validator = new Validator();

    static void main() throws Exception{

        int chances ;

        // 0 . 게임 방법 및 상황 부여
        System.out.println(Message.GAME_TITLE);
        System.out.println(Message.GAME_RULE);
        System.out.println(Message.GAME_INTRO);


        // 1 . 사용자가 입장 + 사용자 이름 입력 받기
        System.out.print("선수 이름을 입력하세요 > ");
        String name =  br.readLine();
        Attacker attacker = new Attacker(name);
        attacker.introduce();
        chances=1;


        // 2. 첫 번째 수비수 등장 + 공격자가 어떤 개인기를 할지 입력
        String winner = playRound(defender1 , attacker);

        if(winner.equals("Attacker")) {
            System.out.println();
            System.out.println("이야~ "+name+"선수 , 푸욜 선수를 제칩니다!!");
            System.out.println("이제 남은 수비수는 단 한 명!");
        }
        else {
            chances-=1;
            System.out.println();
            System.out.println("아~ , " +name+ "선수, 푸욜 선수에게 막힙니다...");
            System.out.println("🏆 월드컵 우승의 꿈이 첫 관문에서 멈춥니다.");
        }

        // 3. 두 번째 수비수 등장 + 공격자가 어떤 개인기를 할지 입력
        if(chances==1){
            winner = playRound(defender2,attacker);

            if(winner.equals("Attacker")) {
                System.out.println();
                System.out.println("이야~ "+name+"선수 , 라모스 선수마저 제칩니다!!!");
                System.out.println("이제 골키퍼와 1대1 찬스!");
            }
            else {
                chances-=1;
                System.out.println();
                System.out.println("아~ , " +name+ "선수, 라모스 선수에게 막힙니다...");
                System.out.println("골키퍼를 눈앞에 두고 월드컵 우승의 꿈이 멈춥니다.");
            }
        }else {
            System.out.println();
            System.out.println("게임 종료");
        }



        // 4. 골키퍼 등장 + 공격자가 골대의 어디 방향으로 찰지 입력
        if(chances==1){
            goalkeeper.introduce();
            String goalkeeperDirection = goalkeeper.selectDirection();

            System.out.print(Message.DIRECTION_MENU);
            String attackerDirection = attacker.askDirection(br.readLine());

            while(attackerDirection.equals("")){
                System.out.println();
                System.out.println(Message.INVALID_NUMBER);
                System.out.print(Message.DIRECTION_MENU);
                attackerDirection = attacker.askDirection(br.readLine());
            }

            winner = validator.validateAttackerAndGoalkeeper(attackerDirection, goalkeeperDirection);

            // 결과가 나올 때 슛 방향과 골키퍼 방향 공개
            System.out.println();
            System.out.println("(슛 방향: " + attackerDirection + " / 카시야스가 몸을 날린 방향: " + goalkeeperDirection + ")");

            if(winner.equals("Attacker")) {
                System.out.println("골~~~!!!"+ name+"선수 , 해냈습니다!");
                System.out.println(" 🏆 스페인을 꺾고 대한민국이 월드컵 우승을 차지합니다!!!");
            }
            else {
                chances-=1;
                System.out.println("아~ "+name+"선수의 슛! 카시야스 골키퍼가 막아냅니다!");
                System.out.println("경기 종료! 대한민국, 😱 우승 문턱에서 아쉽게 멈춥니다.");
            }
        }

    }

    // 중복되는 코드를 없애기 위해 메서드를 생성
    public static String playRound(Defender defender , Attacker attacker) throws Exception{
        defender.introduce();
        String defenderType = defender.getDefenderType();
        String skill = selectSkill(attacker);

        // 결과가 나올 때 수비수 타입 공개
        System.out.println();
        System.out.println("(" + defender.getName() + " 선수는 " + defenderType + " 수비수였습니다)");
        return validator.validateAttackerAndDefender(skill , defenderType);
    }


    public static String selectSkill(Attacker attacker) throws Exception {
        System.out.print(Message.SKILL_MENU);
        String skill = attacker.useSkill(br.readLine());

        while(skill.equals("")){
            System.out.println();
            System.out.println(Message.INVALID_NUMBER);
            System.out.print(Message.SKILL_MENU);
            skill = attacker.useSkill(br.readLine());
        }
        return skill;
    }


}
