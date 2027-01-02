package com.ralph.soccer;
import java.io.*;
import java.util.Random;

public class Main {

    public static Defender defender1;
    public static Defender defender2;
    public static Goalkeeper goalkeeper = new Goalkeeper("카시야스");
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static MatchTimer matchTimer = new MatchTimer();

    static void main() throws Exception{

        Thread thread = new Thread(matchTimer);

        // 0 . 게임 방법 및 상황 부여
        System.out.println(Message.GAME_TITLE);
        System.out.println(Message.GAME_RULE);
        System.out.println(Message.GAME_INTRO);


        // 1 . 사용자가 입장 + 사용자 이름 입력 받기
        System.out.print("선수 이름을 입력하세요 > ");
        matchTimer.setGameState("사용자 이름 입력 단계");
        String name =  br.readLine();
        matchTimer.setGameState("");
        Attacker attacker = new Attacker(name);
        attacker.introduce();

        thread.start();

        // 2. 첫 번째 수비수 등장 + 공격자가 어떤 개인기를 할지 입력
        defender1 = createDefender("푸욜");
        String winner = playRound(defender1, attacker);

        if(winner.equals("Attacker")) {
            System.out.println();
            System.out.println("이야~ "+name+"선수 , 푸욜 선수를 제칩니다!!");
            System.out.println("이제 남은 수비수는 단 한 명!");
        }
        else {
            thread.interrupt();
            System.out.println();
            System.out.println("아~ , " +name+ "선수, 푸욜 선수에게 막힙니다...");
            System.out.println("월드컵 우승의 꿈이 첫 관문에서 멈춥니다.");
            System.out.println();
            System.out.println("게임 종료");
            System.exit(0);
        }

        // 3. 두 번째 수비수 등장 + 공격자가 어떤 개인기를 할지 입력

            defender2=createDefender("라모스");
            winner = playRound(defender2,attacker);

            if(winner.equals("Attacker")) {
                System.out.println();
                System.out.println("이야~ "+name+"선수 , 라모스 선수마저 제칩니다!!!");
                System.out.println("이제 골키퍼와 1대1 찬스!");
            }
            else {
                thread.interrupt();
                System.out.println();
                System.out.println("아~ , " +name+ "선수, 라모스 선수에게 막힙니다...");
                System.out.println("골키퍼를 눈앞에 두고 월드컵 우승의 꿈이 멈춥니다.");
                System.out.println();
                System.out.println("게임 종료");
                System.exit(0);
            }

        // 4. 골키퍼 등장 + 공격자가 골대의 어디 방향으로 찰지 입력
            goalkeeper.introduce();
            String goalkeeperDirection = goalkeeper.selectDirection();

            System.out.print(Message.DIRECTION_MENU);
            matchTimer.setGameState("슛 할 방향 선택 단계");
            String attackerDirection = attacker.askDirection(br.readLine());
        matchTimer.setGameState("");

            while(attackerDirection.equals("")){
                System.out.println();
                System.out.println(Message.INVALID_NUMBER);
                System.out.print(Message.DIRECTION_MENU);
                attackerDirection = attacker.askDirection(br.readLine());
            }

            winner = goalkeeper.block(goalkeeperDirection,attackerDirection);

            // 결과가 나올 때 슛 방향과 골키퍼 방향 공개
            System.out.println();
            System.out.println("(슛 방향: " + attackerDirection + " / 카시야스가 몸을 날린 방향: " + goalkeeperDirection + ")");

            if(winner.equals("Attacker")) {
                System.out.println("골~~~!!!"+ name+"선수 , 해냈습니다!");
                System.out.println("스페인을 꺾고 대한민국이 월드컵 우승을 차지합니다!!!");
                System.exit(0);
            }
            else {
                thread.interrupt();
                System.out.println("아~ "+name+"선수의 슛! 카시야스 골키퍼가 막아냅니다!");
                System.out.println("경기 종료! 대한민국, 우승 문턱에서 아쉽게 멈춥니다.");
                System.out.println();
                System.out.println("게임 종료");
                System.exit(0);
            }
    }

    public static Defender createDefender(String name){
        Random rd = new Random();
        if(rd.nextInt(2)==0){
            return new Tackler(name);
        }else {
            return new Blocker(name);
        }
    }

    // 중복되는 코드를 없애기 위해 메서드를 생성
    public static String playRound(Defender defender , Attacker attacker) throws Exception{
        defender.introduce();
        String skill = selectSkill(attacker);

        // 결과가 나올 때 수비수 타입 공개
        System.out.println("(" + defender.getName() + " 선수는 " + defender.getDefenderType() + " 수비수였습니다)");
        return defender.block(skill);
    }


    public static String selectSkill(Attacker attacker) throws Exception {
        System.out.print(Message.SKILL_MENU);
        matchTimer.setGameState("사용할 스킬 입력 단계");
        String skill = attacker.useSkill(br.readLine());
        matchTimer.setGameState("");

        while(skill.equals("")){
            System.out.println();
            System.out.println(Message.INVALID_NUMBER);
            System.out.print(Message.SKILL_MENU);
            skill = attacker.useSkill(br.readLine());
        }
        return skill;
    }




}
