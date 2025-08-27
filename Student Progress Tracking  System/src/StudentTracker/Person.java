/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */
public class Person {
    //Encapsulation :private fields
            private String name;
            private String email;
    //constructor
           public Person(String name, String email){
        this.name=name;
        this.email=email;
           
    }
    //Getters and Setters
           public String GetName(){
                return name;
        }
    public void SetName(String name){
        this.name=name;
        }
    public String GetEmail() {
        return email;
    }
    //Polymorphism support-common display method
    public void displayInfo(){
        System.out.println("Name:"+name+",Email:"+email);
    }
}