package main;

public class User {
	int hand;
	String name = "ユーザー";
	final String[] HANDS = {"グー", "チョキ", "パー"};
	
	
	public void printHand() {
		System.out.println(this.name + "の手は" + this.hand + "です");
    }

}





