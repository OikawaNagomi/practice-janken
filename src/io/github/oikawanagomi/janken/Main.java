package io.github.oikawanagomi.janken;

public class Main {
    public static void main(String[] args) {
        // タイトルを表示する
        System.out.println("=== じゃんけんゲーム ===");

        JankenService jankenService = new JankenService();  // インスタンス生成

        while (true) {

            Hand userHand = jankenService.getUserHand();  // getUserHand()メソッドを呼び出し、戻り値(ユーザーの手)をuserHand変数に入れる
            Hand computerHand = jankenService.getComputerHand();  // getComputerHand()メソッドを呼び出し、戻り値(コンピュータの手)をcomputerHand変数に入れる

            System.out.println("あなたの手: " + userHand.getLabel());
            System.out.println("コンピュータの手: " + computerHand.getLabel());

            JankenResult result = jankenService.judge(userHand, computerHand);  // judge()メソッドにuserHandとcomputerHandを渡して呼び出し、戻り値(勝敗結果)をresult変数に入れる

            if (result == JankenResult.DRAW) {
                System.out.println("あいこです。もう一度！");
                System.out.println();
            } else if (result == JankenResult.WIN) {
                System.out.println("あなたの勝ち！");
                break;
            } else {
                System.out.println("あなたの負け・・・");
                break;
            }
        }
    }
}
