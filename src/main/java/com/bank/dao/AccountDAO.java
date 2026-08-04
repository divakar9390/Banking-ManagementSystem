package com.bank.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bank.model.Account;
import com.bank.util.DBConnection;
public class AccountDAO{
    public boolean createAccount(Account account){
        try {
            Connection con = DBConnection.getConnection();
            String sql = " insert into account(account_no,name,balance,pin) values(?,?,?,?) ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1,account.getAccountNo());
            ps.setString(2,account.getAccountHolderName());
            ps.setDouble(3,account.getBalance());
            ps.setInt(4,account.getPin());


            int rows =ps.executeUpdate();
            ps.close();
            con.close();

            if(rows>=1){
               return true;
            }
            else{
                return false;
            }
           

        } catch (SQLException e) {
            
           
            e.printStackTrace();
           
            
        }
         return false;
    }
    public boolean deposit(long AccountNo,double balance){
          try {
              Connection con = DBConnection.getConnection();
              String sql = "update account set balance = balance + ? where account_no = ?";
              PreparedStatement ps  = con.prepareStatement(sql);
              ps.setDouble(1,balance);
              ps.setLong(2,AccountNo);
              int rows = ps.executeUpdate();
              ps.close();
              con.close();
              if(rows>=1){
                return true;
              }
              else{
                return false;
              }
              

          } catch (Exception e) {
             e.printStackTrace();
             return false;
          }
    }
    public Account search(long AccountNo){
        try {
            Connection con = DBConnection.getConnection();
            String sql = "select * from account where account_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1,AccountNo);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Account account = new Account(rs.getLong("account_no"),rs.getString("name"),rs.getDouble("balance"),rs.getInt("pin"));
                return account;

            }
             return null;
            

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public boolean withdraw(long AccountNo,double Amount){
        try {
            Connection con = DBConnection.getConnection();
            String sql = "update account set balance = balance - ? where account_no = ?";
            PreparedStatement ps = con.prepareCall(sql);
            ps.setDouble(1,Amount);
            ps.setLong(2,AccountNo);
            int rows = ps.executeUpdate();
            
            if(rows>=1){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean transfer(long AccountNo1,long AccountNo2,double Amount){
        Connection con = null;
        try {
            
            con = DBConnection.getConnection();
            con.setAutoCommit(false);
            String sql1 = "update account set balance = balance - ? where account_no = ? ";
            String sql2 = "update account set balance = balance + ? where account_no = ? ";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps1.setDouble(1,Amount);
            ps1.setLong(2,AccountNo1);


            ps2.setDouble(1,Amount);
            ps2.setLong(2,AccountNo2);

            int rows1 = ps1.executeUpdate();
            int rows2 = ps2.executeUpdate();

            if(rows1>=1 && rows2>= 1){
                   con.commit();
                   return true;
            }else{
                con.rollback();
                return false;
            }





        } catch (SQLException e) {
             try {
                    if (con != null) {
                        con.rollback();
                    }
            } catch (SQLException ex) {
                    ex.printStackTrace();
            }

            e.printStackTrace();
            return false;
        
        }
    }
    public boolean changeName(long AccountNo,String name){
        try {
            Connection con = DBConnection.getConnection();
            String sql = "update account set name = ? where account_no =?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,name);
            ps.setLong(2,AccountNo);

            int rows = ps.executeUpdate();
            if(rows>=1){
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean changePin(long AccountNo,int pin){
        try {
            Connection con = DBConnection.getConnection();
            String sql = "update account set  pin = ? where account_no =?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,pin);
            ps.setLong(2,AccountNo);

            int rows = ps.executeUpdate();
            if(rows>=1){
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean deleteAccount(long AccountNo){
        try {
            Connection con = DBConnection.getConnection();
            String sql = "delete from account where account_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1,AccountNo);

            int rows = ps.executeUpdate();
            if(rows>=1){
                return true;
            }
            return false;

            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}



