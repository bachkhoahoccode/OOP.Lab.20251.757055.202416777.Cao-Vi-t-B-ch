package hust.soict.dsai.aims.media;
import java.util.Comparator;

import hust.soict.dsai.aims.media.utilities.*;

public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
    
    public int getId() {
        return id;
    }   
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public float getCost() {
        return cost;
    }
    public void setCost(float cost) {
        this.cost = cost;
    }
    @Override
    public boolean equals (Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Media other = (Media) obj;
        return title.equalsIgnoreCase(other.title);
    }
    public boolean isMatch(String title) {
        return getTitle().equalsIgnoreCase(title);
    }
    public String toString() {
        return "Media - [" + getTitle() + "] - [" + getCategory() + "] : [" + getCost() + "] $";
    }
    
}
