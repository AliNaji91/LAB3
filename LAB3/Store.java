package LAB3;

public class Store {
    private User[] users =new User[30];
    private Media[] medias =new Media[30];

    public Store(){

    }
    public Store(User[] users,Media[] medias){
        this.users=users;
        this.medias=medias;
    }

    public User[] getUsers() {
        return users;
    }

    public void setUsers(User[] users) {
        this.users = users;
    }

    public Media[] getMedias() {
        return medias;
    }

    public void setMedias(Media[] medias) {
        this.medias = medias;
    }

    public void addUser(User user){
        for (int i=0;i<users.length;i++){
            if (users[i]==null){
                users[i]=user;
                System.out.println("User add");
                return;
            }
        }
        System.out.println("Users is full");
    }

    public void displayUsers(){
        for (int i=0;i<users.length;i++){
            if (users[i]!=null){
                System.out.println(users[i]);
                System.out.println("-----");
            }
        }
    }

    public void addMedia(Media media){
        for (int i=0;i<medias.length;i++){
            if (medias[i]==null){
                medias[i]=media;
                System.out.println("Media add");
                return;
            }
        }
        System.out.println("Medias is full");
    }

    public void displayMedias(){
        for (int i=0;i<medias.length;i++){
            if (medias[i]!=null){
                System.out.println(medias[i]);
                System.out.println("_____");
            }
        }
    }

    public Book searchBook(String title){
        for (int i=0;i<medias.length;i++){
            if (medias[i] instanceof Book && medias[i].getTitle().equals(title)){
                return (Book) medias[i];
            }
        }
        System.out.println("Book not found");
        return null;
    }
}