import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private Person choreographer;



    public Ballet(double duration, String title, Director director, ArrayList<Actor> listOfActors, Person musicAuthor,
                  String librettoText, Person choreographer) {
        super(duration, title, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    public Person getChoreographer() {
        return choreographer;
    }

    @Override
    public String toString() {
        return "Либретто балета - " + getLibrettoText();
    }

    public void setChoreographer(Person choreographer) {
        this.choreographer = choreographer;
    }
}
