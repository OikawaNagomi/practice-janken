package io.github.oikawanagomi.janken;

public enum JankenResult {
    WIN("あなたの勝ち！"),  // 勝ち
    LOSE("あなたの負け・・・"),  // 負け
    DRAW("あいこです。もう一度！");  // あいこ

    private final String message;

    JankenResult(String message) {
        this.message = message;
    }

    public String getMessage() {  // この結果の表示メッセージを返す
        return message;
    }
}
