package hust.soict.dsai.aims.media;
import java.util.List;
import java.util.ArrayList;
public class Book extends Media{
    private List<String> authors = new ArrayList<String>();

    public Book(){
        //TODO Auto-generated constructor stub
    };
    @Override
    public String toString() {
        return "Book - [" + getTitle() + "] - [" + getCategory() + "] : [" + getCost() + "] $";
    }
    public List<String> getAuthors() {
        return authors;
    }
}