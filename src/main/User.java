package main;

public class User {
	int hand;
	String name;
	String[] hands = {"グー", "チョキ", "パー"};
	
	public User() {
		this.name = "ユーザー";
	}
	public void printHand() {
		System.out.println(this.name + "の手は" + hands[this.hand] + "です");
    }

}





