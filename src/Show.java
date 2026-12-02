import java.util.ArrayList;

public class Show {
    protected double duration;
    protected String title;
    protected Director director;
    protected ArrayList<Actor> listOfActors ;



    public Show(double duration, String title, Director director, ArrayList<Actor> listOfActors) {
        this.duration = duration;
        this.title = title;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void setListOfActors(ArrayList<Actor> listOfActors) {
        this.listOfActors = listOfActors;
    }

    public void printListOfActors() {
        if (listOfActors.isEmpty()) {
            System.out.println("Список актёров пуст.");
            return;
        }
        System.out.println("Актёры:");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void printDirector() {
        System.out.println(director);
    }

    public void addActor(Actor actor) {
        if (!listOfActors.contains(actor)) {
            listOfActors.add(actor);
        } else {
            System.out.println("Этот актер уже есть");
        }

    }

   //тут есть вопрос, в задании говорится что на вход идет только фамилия, но если вдруг есть однофамильцы
    public void changeActor(String actorOldSurname, Actor newActor, ArrayList<Actor> listOfActors ) {
        if (!listOfActors.isEmpty()) {
            for (Actor actor : listOfActors) {
                if (actor.getSurname().equals(actorOldSurname)) {
                    int index = listOfActors.indexOf(actor);
                    listOfActors.set(index, newActor);
                    return;
                }
            }
        }


    }
}
