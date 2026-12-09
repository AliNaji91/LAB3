package LAB3;

public class User {
    private String username;
    private String email;
    private Media[] purchaseMediaList =new Media[30];
    private Media[] shoppingCart =new Media[30];

    public User(){

    }
    public User(String username,String email,Media[] purchaseMediaList,Media[] shoppingCart){
        this.username=username;
        this.email=email;
        this.purchaseMediaList=purchaseMediaList;
        this.shoppingCart=shoppingCart;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Media[] getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(Media[] purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public Media[] getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(Media[] shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media){
        for (int i=0;i<shoppingCart.length;i++){
            if (shoppingCart[i]==null){
                shoppingCart[i]=media;
                System.out.println("Added to cart");
                return;
            }
        }
        System.out.println("Cart is full");
    }

    public void removeFromCart(Media media){
        for (int i=0;i<shoppingCart.length;i++){
            if (shoppingCart[i]==media){
                shoppingCart[i]=null;
                System.out.println("Removed from cart");
                return;
            }
        }
        System.out.println("Media not in cart");
    }

    public void checkout(){
        for (int i=0;i<shoppingCart.length;i++){
            if (shoppingCart[i]!=null){
                if (shoppingCart[i] instanceof Book){
                    ((Book) shoppingCart[i]).purchase(this);
                }else {
                    for (int j=0;j<purchaseMediaList.length;j++){
                        if (purchaseMediaList[j]==null){
                            purchaseMediaList[j]=shoppingCart[i];
                            break;
                        }
                    }
                }
                shoppingCart[i]=null;
            }
        }
        System.out.println("Checkout completed");
    }

    public String toString(){
        return "Username: "+username+"\nEmail: "+email;
    }
}