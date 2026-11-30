package main;

public class Com {
	int hand;
	String name = "コム";
	final String[] HANDS = {"グー", "チョキ", "パー"};
	
	
	public void printHand() {
        System.out.println(this.name + "の手は" + this.hand + "です");
    }

}
