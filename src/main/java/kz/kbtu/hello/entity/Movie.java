package kz.kbtu.hello.entity;

public class Movie {
    private Long id;
    private String title;
    private int year;
    private double rating;

    public Movie(Long id, String title, int year, double rating){
        this.id = id;
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    public Movie(){
    }

    public Long getId() {return id; }
    public String getTitle() {return title; }
    public int getYear() {return year; }
    public double getRating() {return rating;}

    public void setId(Long id) {this.id = id;}
    public void setTitle(String title) {this.title = title;}
    public void setYear(int year ) {this.year = year;}
    public void setRating(double rating) {this.rating = rating; }

}
