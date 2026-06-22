package movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MovieDAO {
	
	Connection con = DBconnection.getConnection();
	
	//i am adding movie
	public void addMovie(Movie m) {
		try {
			String sql="insert into movie(id,name,genre,rating)values(?,?,?,?)";
			PreparedStatement pstmt=con.prepareStatement(sql);
			
			
			pstmt.setInt(1,m.getid());
			pstmt.setString(2,m.getName());
			pstmt.setString(3,m.getGenre());
			pstmt.setDouble(4,m.getRating());
			
			int row = pstmt.executeUpdate();

            if (row > 0)
                System.out.println("Movie Added");
			
		}catch(Exception e) {
			 e.printStackTrace();
		}
	}
	
	//wanna to view movies 
	public void viewMovie() {
		try {
			Statement stmt=con.createStatement();
			ResultSet rs = stmt.executeQuery("select * from movie");
			System.out.println("movie viewed");
			while (rs.next()){
				System.out.println(rs.getInt("id")+" "+ rs.getString("name")+" "+ rs.getString("genre")+" "+rs.getDouble("rating"));
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
		//search moive
	    public void searchMovie(String name) {
	    	try {
	    		String sql ="select * from movie where name=?";

	    		PreparedStatement pstmt =con.prepareStatement(sql);
	    		pstmt.setString(1, name);
	    		ResultSet rs = pstmt.executeQuery();
	
	    		if (rs.next()) {

	                System.out.println(rs.getInt("id") + " "+ rs.getString("name") + " "+ rs.getString("genre") + " "+ rs.getDouble("rating"));
	            } else {

	                System.out.println("Movie Not Found");
	            }

	    	}catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    }
	    
	 // Recommend Movie
	    public void recommendMovie(String genre) {
	    	try {
	    		String sql="select * from movie where genre=?";
	    		PreparedStatement pstmt=con.prepareStatement(sql);
	    		pstmt.setString(1,genre);
	    		
	    		ResultSet rs=pstmt.executeQuery();
	    		System.out.println("movie recomended: ");
	    		while (rs.next()){
	    			System.out.println(rs.getString("name")+" "+ rs.getDouble("rating"));
	    			
	    		}
	    	}catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    }
	    	
	    	 public void topRatedMovie() {
	    		 
	    		
	    		try {
	    			String sql="select * from movie where rating>=4";
	    			PreparedStatement pstmt=con.prepareStatement(sql);
	    			ResultSet rs=pstmt.executeQuery();
	    			System.out.println("Top Rtaed Movie");
	    			while (rs.next()) {

	                    System.out.println(rs.getString("name")+ " - " + rs.getDouble("rating"));
	    			
	    		}
	    		}
	    			catch(Exception e) {
	    			e.printStackTrace();
	    		}
	    	}
	    	 
	    	//Delete Movie
	    	 public void DeleteMovie(int Id) {
	    		 
	    		 try{

	    			 String sql ="delete from movie where id=?";
	    			 PreparedStatement pstmt=con.prepareStatement(sql);
	    			 pstmt.setInt(1,Id);
	    			 int row=pstmt.executeUpdate();
	    			 if (row > 0)
	                    System.out.println("Movie Deleted");
	                else
	                    System.out.println("Movie Not Found");
	    	        

	    		 } catch(Exception e) {
	    			 e.printStackTrace();
	    		 }
	    	 }
	    
	
}

