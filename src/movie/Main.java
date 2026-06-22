package movie;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		MovieDAO dao = new MovieDAO();

	     int choice;
	     
	     do {
	    	 System.out.println("\n===== MOVIE RECOMMENDATION SYSTEM =====");

	            System.out.println("1. Add Movie");
	            System.out.println("2. View Movies");
	            System.out.println("3. Search Movie");
	            System.out.println("4. Recommend Movies");
	            System.out.println("5. Top Rated Movies");
	            System.out.println("6. Delete Movie");
	            System.out.println("7. Exit");

	            while(true) {
	                System.out.print("Enter Choice : ");

	                if(sc.hasNextInt()) {
	                    choice = sc.nextInt();
	                    break;
	                } else {
	                    System.out.println("Please enter a valid number.");
	                    sc.next();
	                }
	            }
	
	            switch(choice) {
	            case 1:
	            	int id;

	            	while (true) {
	            	    System.out.print("Enter ID : ");
	            	    id = sc.nextInt();

	            	    if (id > 0) {
	            	        break;
	            	    } else {
	            	        System.out.println("ID must be greater than 0.");
	            	    }
	            	}

	            	sc.nextLine();
	            	
	            	System.out.print("Enter Name : ");
	                String name = sc.nextLine();

	                System.out.print("Enter Genre : ");
	                String genre = sc.nextLine();

	                double rating;

	                while(true) {
	                    System.out.print("Enter Rating (0-5) : ");

	                    if(sc.hasNextDouble()) {
	                        rating = sc.nextDouble();

	                        if(rating >= 0 && rating <= 5) {
	                            break;
	                        }

	                        System.out.println("Rating must be between 0 and 5.");
	                    } else {
	                        System.out.println("Please enter a valid number.");
	                        sc.next();
	                    }
	                }
	            	
	            	
	            	Movie m =new Movie(id, name, genre, rating);

	                dao.addMovie(m);
	                
	                break;
	            case 2:
	            	
	            	dao.viewMovie();
	            	
	            	
	            	break;
	            	
	            case 3:
	            	sc.nextLine();

	            	String name1;

	            	while(true) {
	            	    System.out.print("Enter Name : ");
	            	    name1 = sc.nextLine();

	            	    if(!name1.trim().isEmpty()) {
	            	        break;
	            	    }
	            	    System.out.println("Name cannot be empty.");
	            	}

	                dao.searchMovie(name1);

	                break;
	            	
	            	
	            case 4: 
	            	
	            	sc.nextLine();

	                System.out.print("Enter Genre : ");
	                String searchGenre = sc.nextLine();

	                dao.recommendMovie(searchGenre);

	                
	            	break;
	            	
	            case 5:
	            	dao.topRatedMovie();

	                break;
	            	
	            	
	            	
	            case 6:
	            	
	            	  System.out.print("Enter Movie ID : ");
	                  int deleteId = sc.nextInt();

	                  dao.DeleteMovie(deleteId);
	            	break;
	            	
	            case 7:
	            	 System.out.println("Thank You");
	            	
	            break;
	            default:
	            	System.out.println("invalid choice");
	            }
	     }while (choice != 7);

	        sc.close();
	}

}
