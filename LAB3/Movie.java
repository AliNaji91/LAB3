package LAB3;

import java.util.ArrayList;
import java.util.List;

public class Movie extends Media{
    private int duration;

    public Movie(){

    }
    public Movie(String title,String auteur,String ISBN,double price,int duration){
        super(title, auteur, ISBN, price);
        this.duration=duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user){
        for (int i=0;i < user.getPurchaseMediaList().length;i++){
            if (user.getPurchaseMediaList()[i]==null){
                user.getPurchaseMediaList()[i]=this;
                System.out.println("Movie added to purchased list");
                return;
            }
        }
        System.out.println("Purchase is full");
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog){
        List<Movie> similar = new ArrayList<>();
        for (int i=0;i<movieCatalog.size();i++){
            Movie m = movieCatalog.get(i);
            if (m!=this && m.getAuteur().equals(getAuteur())){
                similar.add(m);
            }
        }
        return similar;
    }

    public String getMediaType(){
        if (duration>=120){
            return "Long Movie";
        }
        return "Movie";
    }

    public String toString(){
        return super.toString()+"\nDuration: "+duration+"\nMedia type: "+getMediaType();
    }
}