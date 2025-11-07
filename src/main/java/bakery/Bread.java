/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bakery;

/**
 *
 * @author majos
 */
public class Bread {
    private String breadName;
    
    public Bread(){
        this.breadName = "Sourdough";
    }
    
    public String getBread(){
        return "Today's Bread is "+ breadName;
    }
}
