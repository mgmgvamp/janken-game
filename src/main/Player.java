package main;

public abstract class Player {
	int hand;
	final String[] HANDS = {"グー", "チョキ", "パー"};
	String name;
	
	public void printHand() {
        System.out.println(this.name + "の手は" + this.hand + "です");
    }

}
