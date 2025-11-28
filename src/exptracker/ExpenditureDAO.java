package exptracker;
import java.sql.*;
public class ExpenditureDAO 

{

    public static void addexpense(String category,int amount,String date,String note)
    {
        try 
        {
            if(category==null||category.trim().isEmpty()||category.matches("[0-9]+")) 
            
            {
                System.out.println("Invalid category!");
                return;
            }
            
            if(date==null||date.trim().isEmpty()||!date.matches("\\d{4}-\\d{2}-\\d{2}")) 
            
            {
                System.out.println("Invalid date! Use YYYY-MM-DD.");
                return;
            }
            
            
            if(amount<=0) 
            
            {
                System.out.println("Amount must be greater than 0!");
                return;
            }
            
            if(note != null && note.matches("[0-9]+"))
            
            {
                System.out.println("Note cannot contain only numbers!");
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
            PreparedStatement stat = con.prepareStatement("INSERT INTO expenditure (category, amount, date, note) VALUES (?, ?, ?, ?)");
            stat.setString(1, category);
            stat.setInt(2, amount);
            stat.setString(3, date);
            stat.setString(4, note);
            stat.executeUpdate();
            System.out.println("Expense added successfully....");
            con.close();
        } 
        
        catch(Exception e) 
        
        {
            System.out.println(e);
        }
    }

    public static void viewexpense() 
    
    {
        try 
        
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery("select *from expenditure");
            System.out.println("ID\tCategory\tAmount\tDate\t\tNote");
            
            while(rs.next())
            {
                System.out.println(rs.getInt("exp_id")+"\t" + rs.getString("category")+"\t" +rs.getInt("amount") + "\t" + rs.getString("date") + "\t" + rs.getString("note"));
            }
            con.close();
        } 
        
        catch(Exception e) 
        
        {
            System.out.println(e);
        }
    }

    public static void updateexpense(int exp_id, String category, int amount, String date, String note) 
    
    {
        try
        
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
            PreparedStatement stat = con.prepareStatement("update expenditure set category=?, amount=?, date=?, note=? WHERE exp_id=?");
            stat.setString(1, category);
            stat.setInt(2, amount);
            stat.setString(3, date);
            stat.setString(4, note);
            stat.setInt(5, exp_id);
            int rows = stat.executeUpdate();
            System.out.println("Expense updated successfully....");
            con.close();
        } 
        
        catch(Exception e) 
        
        {
            System.out.println(e);
        }
    }

    public static void deleteexpense(int exp_id) 
    
    {
        try
        
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
            PreparedStatement stat = con.prepareStatement("Delete from expenditure where exp_id=?");
            stat.setInt(1, exp_id);
            int rows = stat.executeUpdate();
            System.out.println("Expense deleted successfully...");
            con.close();
        } 
        
        catch(Exception e) 
        
        {
            System.out.println(e);
        }
    }

    public static void totalexpense() 
    
    {
        try 
        
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
            Statement stat = con.createStatement();
            ResultSet rs = stat.executeQuery("select sum(amount) from expenditure");
            
            if(rs.next())
            {
                System.out.println("Total Expense = " + rs.getInt(1));
            }
            
            con.close();
        } 
        
        catch(Exception e) 
        
        {
            System.out.println(e);
        }
    }
}




