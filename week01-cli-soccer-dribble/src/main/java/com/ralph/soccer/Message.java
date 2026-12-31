package com.ralph.soccer;

public class Message {

    public static final String GAME_TITLE = """
            ========================================
            CLI 프로그램 제작 - ⚽ 축구 1대1 돌파 게임
            ========================================
            """;

    public static final String GAME_INTRO = """
            [경기 상황]
            🏆 월드컵 결승전 | 대한민국 vs 스페인
            ⏱ 후반 추가시간, 남은 공격은 단 한 번!
    
            역습 찬스! 대한민국 공격수가 공을 잡았습니다!
            앞에는 수비수 푸욜과 라모스, 그리고 골키퍼 카시야스.
            이 공격에 월드컵 우승이 걸려 있습니다!
            """;

    public static final String GAME_RULE = """
            [게임 방법]
            - 수비수 2명을 뚫고 골키퍼를 이기면 승리!
            - 한 번이라도 막히면 바로 끝!
            - 헛다리 짚기는 태클형 수비수 에게, 치고 달리기는 몸싸움형 수비수 에게 통한다
            - 알까기는 누구에게나 50%
            """;

    public static final String INVALID_NUMBER = """
            1부터 3 사이의 숫자를 적어주세요""";
    public static final String SKILL_MENU = """
            어떤 개인기를 사용할까요? [1] 헛다리 짚기   [2] 치고 달리기   [3] 알까기
            번호 입력 (1~3) : \s""";

    public static final String DIRECTION_MENU = """
            어떤 방향으로 찰까요? [1] 왼쪽   [2] 가운데   [3] 오른쪽
            번호 입력 (1~3) : \s""";
}
