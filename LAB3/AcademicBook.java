package LAB3;

public class AcademicBook extends Book{
    private String subject;

    public AcademicBook(){

    }
    public AcademicBook(String title,String auteur,String ISBN,double price,int stock ,Review[] reviews,String subject){
        super(title, auteur, ISBN, price, stock, reviews);
        this.subject=subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMediaType(){
        if (getAverageRating()>=4.5){
            return "Bestselling AcademicBook";
        }
        return "AcademicBook";
    }

    public String toString(){
        return super.toString()+"\nSubject: "+subject;
    }
}