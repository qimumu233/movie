package object;

// Model class representing a Movie with core attributes (id, title, genre, year, rating).
public class Movies{
    private String id,title,genre;
    private int year;
    private double rating;

    public Movies(){}
    public Movies(String id, String title, String genre, int year, double rating){
        this.id = id; 
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }
    
    public String getId(){ 
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getGenre(){
        return genre;
    }
    public int getYear(){
        return year;
    }
    public double getRating(){
        return rating;
    }
    public String toString() {
    	return String.format("%s\t%-9s\t%d\t%.1f\t%s",id,genre,year,rating,title);
    }
}