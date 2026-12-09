package LAB3;

public class Book extends Media{
    private int stock;
    private Review[] reviews =new Review[30];

    public Book(){

    }
    public Book(String title,String auteur,String ISBN,double price,int stock ,Review[] reviews){
        super(title, auteur, ISBN, price);
        this.stock=stock;
        this.reviews= reviews;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Review[] getReviews() {
        return reviews;
    }

    public void setReviews(Review[] reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review r){
        for (int i=0;i<reviews.length;i++){
            if (reviews[i]==null){
                reviews[i]=r;
                System.out.println("Review add");
                return;
            }
        }
        System.out.println("Review is full");
    }

    public double getAverageRating(){
        double sum = 0;
        int cont = 0;
        for (int i=0;i<reviews.length;i++){
            if (reviews[i]!=null){
                sum+= reviews[i].getRating();
                cont++;
            }
        }
        if (cont==0){
            return 0;
        }
        double avr = sum / cont;
        return avr;
    }

    public void purchase(User user){
        if (stock>0){
            for (int i=0;i < user.getPurchaseMediaList().length;i++){
                if (user.getPurchaseMediaList()[i]==null){
                    user.getPurchaseMediaList()[i]=this;
                    stock--;
                    System.out.println("Purchase completed");
                    return;
                }
            }
            System.out.println("Purchase is full");
        }else {
            System.out.println("Book is out stock");
        }
    }

    public boolean isBestSeller(){
        return getAverageRating() >=4.5;
    }

    public void restock(int quantyity){
        stock+=quantyity;
        System.out.println("Book restock");
    }

    public String getMediaType(){
        if (getAverageRating()>=4.5){
            return "Bestselling Book";
        }
        return "Book";
    }

    public String toString(){
        return super.toString()+"\nStock: "+stock+"\nAverage rating: "+getAverageRating()+"\nMedia type: "+getMediaType();
    }
}