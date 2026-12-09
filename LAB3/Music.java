package LAB3;

import java.util.ArrayList;
import java.util.List;

public class Music extends Media{
    private String artist;

    public Music(){

    }
    public Music(String title,String auteur,String ISBN,double price,String artist){
        super(title, auteur, ISBN, price);
        this.artist=artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user){
        System.out.println(user.getUsername()+" is listening to "+getTitle());
    }

    public List<Music> generatePlaylist(List<Music> musicCatalog){
        List<Music> playlist = new ArrayList<>();
        for (int i=0;i<musicCatalog.size();i++){
            Music m = musicCatalog.get(i);
            if (m!=this && m.getAuteur().equals(getAuteur())){
                playlist.add(m);
            }
        }
        return playlist;
    }

    public String getMediaType(){
        if (getPrice()>=10){
            return "Premium Music";
        }
        return "Music";
    }

    public String toString(){
        return super.toString()+"\nArtist: "+artist+"\nMedia type: "+getMediaType();
    }
}