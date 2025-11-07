package bakery;

import java.util.ArrayList;

public class LittleGirl {

	private ArrayList<Client> clients;

	public LittleGirl() {
            clients = new ArrayList<>();
	}

	public void registerClient(Client client) {
		this.clients.add(client);
	}

	public void recieveBread() {
		System.out.println("Little girl packages bread");
                Bread bread = new Bread();
                
                for(Client c : this.clients){
                    c.breadRecieved(bread);
                }
                
	}

}