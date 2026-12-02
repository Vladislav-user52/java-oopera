import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private String choreographer;



    public Ballet(double duration, String title, Director director, ArrayList<Actor> listOfActors, String musicAuthor,
                  String librettoText, String choreographer) {
        super(duration, title, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    public String getChoreographer() {
        return choreographer;
    }

    @Override
    public String toString() {
        return "Либретто балета - " + getLibrettoText();
    }

    public void setChoreographer(String choreographer) {
        this.choreographer = choreographer;
    }
}
