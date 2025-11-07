package bakery;

import java.util.Random;

class Bakery extends Thread {

	private LittleGirl littleGirl;

	public Bakery(LittleGirl lg) {
		this.littleGirl = lg;
	}

//	public void registerGirl() {
//		// TODO - implement Bakery.registerGirl
//		throw new UnsupportedOperationException();
//	}

//	public void bake() {
//		// TODO - implement Bakery.bake
//		throw new UnsupportedOperationException();
//	}
//
//	public void breadReady() {
//		// TODO - implement Bakery.breadReady
//		throw new UnsupportedOperationException();
//	}
        
        @Override
        public void run(){
            Random rand = new Random();
            while(true){
                System.out.println("\nThe baker has started preparing the next batch of bread");
                try{
                    Thread.sleep(5000 + rand.nextInt(5) * 1000);
                }catch(Exception exception){
                    System.out.println("Exception happened: " + exception.getMessage());
                }
                System.out.println("----------------------------------");
                System.out.println("Baker has finished baking bread and gives it to the little girl");
                littleGirl.recieveBread();
            }
        }

}