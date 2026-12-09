package LAB3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        Novel novel = new Novel("1984","Orwell","111",15,2,new Review[30],"Dystopia");
        AcademicBook acBook = new AcademicBook("Java","Deitel","222",40,1,new Review[30],"Programming");
        Movie movie1 = new Movie("Inception","Nolan","333",12,148);
        Movie movie2 = new Movie("Interstellar","Nolan","444",12,169);
        Music music1 = new Music("Song A","Adele","555",11,"Adele");
        Music music2 = new Music("Song B","Adele","666",8,"Adele");

        store.addMedia(novel);
        store.addMedia(acBook);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(music1);
        store.addMedia(music2);

        User user1 = new User("Ali","ali@mail.com",new Media[30],new Media[30]);
        User user2 = new User("Sara","sara@mail.com",new Media[30],new Media[30]);
        store.addUser(user1);
        store.addUser(user2);

        store.displayUsers();
        store.displayMedias();

        novel.addReview(new Review("Ali",5,"Great"));
        novel.addReview(new Review("Sara",4,"Good"));
        System.out.println("Average rating: "+novel.getAverageRating());
        System.out.println("Type: "+novel.getMediaType());

        user1.addToCart(novel);
        user1.addToCart(movie1);
        user1.addToCart(music1);
        user1.removeFromCart(music1);
        user1.checkout();

        user1.addToCart(acBook);
        user2.addToCart(acBook);
        user1.checkout();
        user2.checkout();
        acBook.restock(5);

        Book found = store.searchBook("1984");
        System.out.println(found);

        List<Movie> movies = new ArrayList<>();
        movies.add(movie1);
        movies.add(movie2);
        System.out.println(movie1.recommendSimilarMovies(movies));

        List<Music> songs = new ArrayList<>();
        songs.add(music1);
        songs.add(music2);
        System.out.println(music1.generatePlaylist(songs));

        movie2.watch(user2);
        music2.listen(user2);
    }
}