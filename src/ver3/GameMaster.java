package ver3;

public class GameMaster {
    public void judge(User user, Com com) {
    	int kekka = (user.hand - com.hand + 3) % 3;
        if (kekka == 0) {
            System.out.println("あいこ");
        } else if (kekka == 2) {
            System.out.println("あなたの勝ち");
        } else {
            System.out.println("わたしの勝ち");
        }
    }
}