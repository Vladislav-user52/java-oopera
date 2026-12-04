import java.util.ArrayList;

public class Opera extends MusicalShow {
    private int choirSize;



    public Opera(double duration, String title,Director director, ArrayList<Actor> listOfActors, Person musicAuthor,
                 String librettoText, int choirSize) {
        super(duration, title, director, listOfActors, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }

    public int getChoirSize() {
        return choirSize;
    }

    public void setChoirSize(int choirSize) {
        this.choirSize = choirSize;
    }

    @Override
    public String toString() {
        return "Либретто оперы - " + getLibrettoText() ;
    }
}
