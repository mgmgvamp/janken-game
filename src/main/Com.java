package main;

public class Com {
	int hand;
	String name;
	String[] hands = {"グー", "チョキ", "パー"};
	
	public Com() {
		this.name = "コム";
	}
	public void printHand() {
        System.out.println(this.name + "の手は" + hands[this.hand] + "です");
    }

}
