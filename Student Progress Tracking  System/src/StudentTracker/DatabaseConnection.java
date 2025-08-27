/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

  import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

package StudentTracker;

    public static void main(String[]args){
        //database credentials
        String url="jdbc:mysql://localhost:3306/studentdb";
        String user= "root";//default user in xammp
        String password=""; //default password is empty in xammp
        
        try{
            //try to connect
            Connection connection =DriverManager.getConnection(url,user,password);
            System.out.println("connected to my sql succesfully!");
            
            //close connection after use
            con.close();
        }catch (SQLExeption e) {
            System.out.println("connection failed!");
            e.printStackTrace();
        }
    }
}
 
 




