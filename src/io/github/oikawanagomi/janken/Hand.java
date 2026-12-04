package io.github.oikawanagomi.janken;

public enum Hand {
    ROCK(0, "グー"),
    SCISSORS(1, "チョキ"),
    PAPER(2, "パー");

    private final int number; // 入力で使う番号　Handの中だけで使える、変えられない整数の箱をnumberという名前で用意する
    private final String label; // 画面に表示される名前　文字列の箱をlabelという名前で用意する

    Hand(int number, String label) {  // Handの値を作るときに、番号intと表示名Stringを受け取る
        this.number = number;  // 受け取った番号を自分のnumberの箱に入れる
        this.label = label;  // 受け取った番号を自分のlabelの箱に入れる
    }

    public static Hand fromNumber(int number) {  // 入力された番号を受け取ってHand(Enum)を返す
        for (Hand hand : Hand.values()) {  // じゃんけんの手を一つずつ取り出す
            if (hand.number == number) {  // 番号が一致するか比較する
                return hand;     // 一致したらその手を返す
            }
        }
        return null;    // どれとも一致しなかったらnullを返す
    }

    public int getNumber() {  // 自分のnumberの箱に入っている値を返す
        return number;
    }

    public String getLabel() {  // 自分のlabelの箱に入っている値を返す
        return label;
    }
}
