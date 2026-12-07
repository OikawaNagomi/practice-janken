package io.github.oikawanagomi.janken;

import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

public class JankenService {

    // 入力で使う　Scannerクラスのオブジェクト(実体)を作って、scannerというフィールドに入れる
    private final Scanner scanner = new Scanner(System.in);
    // 乱数で使う
    private final Random random = new Random();

    // コンピューターの手(ランダム)
    public Hand getComputerHand() {
        Hand[] hands = Hand.values();  // handsという配列に、すべての手ROCK, SCISSORS, PAPERを取り出して入れる。
        return hands[random.nextInt(hands.length)];
    }

    // 勝敗の判定
    public JankenResult judge(Hand userHand, Hand computerHand) {  // ユーザーの手とコンピュータの手を受け取って、Result(勝敗結果)を返す
        if (userHand == computerHand) {  // 2つの手が同じなら、あいこ(DRAW)を返す
            return JankenResult.DRAW;
        }
        if (userHand.beats(computerHand)) {
            return JankenResult.WIN;  // beatsの条件の場合、勝ち(WIN)を返す
        }
        return JankenResult.LOSE;  // あいこでも勝ちでもなかったら負け(LOSE)を返す
    }

    // 入力を受け取れるか
    public Hand getUserHand() {
        while (true) {

            System.out.print("手を入力してください（" + Hand.choicesText() + "）: ");
            String input = scanner.nextLine();  // ユーザーがEnterを押すまで待ち、入力された1行を文字列としてinputに入れる

            try {
                int number = Integer.parseInt(input);
                Optional<Hand> hand = Hand.fromNumber(number);  // 番号に一致する手を探し、Optionalをhandに入れる
                if (hand.isPresent()) {
                    return hand.get();   // handの中に手が入っていれば手を取り出して返す
                }
            } catch (NumberFormatException e) {
                // エラーメッセージを表示
            }
            System.out.println("0～2のいずれかの整数を入力してください");
        }
    }
}
