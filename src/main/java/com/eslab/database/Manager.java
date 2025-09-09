package com.eslab.database;
import com.eslab.database.Category;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Manager {
    String url = "jdbc:sqlite:DataBase.db";
    void connect(){
        try(Connection conn = DriverManager.getConnection(url)){
        }catch(SQLException ignore){}
    }
    void put_category(Category category){

    }
}