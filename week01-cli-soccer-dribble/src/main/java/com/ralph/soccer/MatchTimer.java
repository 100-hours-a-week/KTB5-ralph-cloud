package com.ralph.soccer;

public class MatchTimer implements Runnable{

    private String gameState;

    public MatchTimer(){
        this.gameState="";
    }

    public void setGameState(String gameState){
        this.gameState=gameState;
    }

    // 이 스레드의 역할은 타이머 스레드
    // 20초를 시작으로 1초씩 줄어들 다가 10초가 남았을 때는 "남은 시간 10초!" , 5초가 남았을 때는 "남은 시간 5초!" , 0초가 남았을 때는 "삐삐삐 , 시간 초과 경기 종료"

    @Override
    public void run(){
        System.out.println("게임 시작 (스레드 시작)");

        for(int i=20;i>=0;i--) {
            if(i==10){
                System.out.println();
                System.out.println("남은 시간 10초! (스레드)");
                System.out.println();
                switchCaseGameState(gameState);
            }else if(i==5){
                System.out.println();
                System.out.println("남은 시간 5초! (스레드)");
                System.out.println();
                switchCaseGameState(gameState);
            }else if(i==0){
                System.out.println();
                System.out.println("삐삐삐 , 시간 초과 경기 종료 (스레드)");
                System.exit(0);
            }
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                return;
            }
        }

    }
    public void switchCaseGameState(String gameState){
        switch (gameState){
            case "사용자 이름 입력 단계" : System.out.print("선수 이름을 입력하세요 > "); break;
            case "사용할 스킬 입력 단계" : System.out.print(Message.SKILL_MENU); break;
            case "슛 할 방향 선택 단계" : System.out.print(Message.DIRECTION_MENU); break;
        }
    }
}
