/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package bakery;

/**
 *
 * @author majos
 */
public class ICE3_project {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello World!");
        
        LittleGirl littleGirl = new LittleGirl();
        Bakery bakery = new Bakery(littleGirl);
        
        Client c1 = new Client("Paula");
        Client c2 = new Client("John");
        
        bakery.start();
        
        littleGirl.registerClient(c1);
        littleGirl.registerClient(c2);
        
        while(true){
            Thread.sleep(2000);
            System.out.println(c1.isDoing());
            System.out.println(c2.isDoing());
        }
    }
}
