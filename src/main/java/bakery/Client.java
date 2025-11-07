package bakery;

import java.util.Random;

public class Client {

	private String name;

	public Client(String name) {
		this.name = name;
	}

	public void breadRecieved(Bread b) {
		System.out.println("  - "+name+" has recieved bread");
                System.out.println("     - "+b.getBread());
	}
        
        public String isDoing(){
            Random rand = new Random();
            String activity = " - "+ this.name + " is ";
            activity += switch (rand.nextInt(4)){
                case 0 -> "eating";
                case 1 -> "reading";
                case 2 -> "working";
                default -> "doing nothing";
            };
            return activity;
        }

}