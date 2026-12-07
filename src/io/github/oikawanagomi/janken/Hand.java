package io.github.oikawanagomi.janken;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public static String choicesText() {  // 「0:グー, 1:チョキ, 2:パー」の形の文字列を作って返す
        List<String> choices = new ArrayList<>();
        for (Hand hand : Hand.values()) {
            choices.add(hand.getNumber() + ":" + hand.getLabel());
        }
        return String.join(", ", choices);  // リストの中身を「, 」でつなげて、1つの文字列にして返す
    }

    public static Optional<Hand> fromNumber(int number) {  // 入力された番号を受け取って手が入ったOptionalを返す
        for (Hand hand : Hand.values()) {  // じゃんけんの手を一つずつ取り出す
            if (hand.number == number) {  // 番号が一致するか比較する
                return Optional.of(hand);     // 一致したらその手をOptionalに入れて返す
            }
        }
        return Optional.empty();    // 最後まで一致しなければ、空のOptionalを返す
    }

    public int getNumber() {  // 自分のnumberの箱に入っている値を返す
        return number;
    }

    public String getLabel() {  // 自分のlabelの箱に入っている値を返す
        return label;
    }

    public boolean beats(Hand other) {
        return (this == ROCK && other == SCISSORS) // ユーザがグーで、コンピュータがチョキ
                || (this == SCISSORS && other == PAPER) // ユーザがチョキで、コンピュータがパー
                || (this == PAPER && other == ROCK); // ユーザがパーで、コンピュータがグー
    }
}
