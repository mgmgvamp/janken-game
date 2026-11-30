package main;

import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		User user = new User();
		Com com = new Com();
		GameMaster gm = new GameMaster();
		System.out.println("これからわたしとじゃんけんをしましょう");
	    System.out.print("選んでください。0:グー 1:チョキ 2:パー > ");
	    user.hand = new Scanner(System.in).nextInt();   
	    com.hand = new Random().nextInt(3);
	    user.printHand();
	    com.printHand();
	    gm.judge(user, com);
	    
	}
}
