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
        } else {
            System.out.println("Актёры " + getTitle() + " :");
            for (Actor actor : listOfActors) {
                System.out.println(actor);
            }
            System.out.println();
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
   public void changeActor(String oldSurname, Actor newActor) {
       if (listOfActors.isEmpty()) {
           System.out.println("Список актёров пуст.");
           return;
       }

       int matchingIndex = -1;

       for (int i = 0; i < listOfActors.size(); i++) {
           if (listOfActors.get(i).getSurname().equals(oldSurname)) {
               if (matchingIndex != -1) {
                   System.out.println("Найдено несколько актёров с такой фамилией.");
                   return;
               }
               matchingIndex = i;
           }
       }

       if (matchingIndex == -1) {
           System.out.println("Такого актёра нет в списке.");
           return;
       }

       if (listOfActors.get(matchingIndex).equals(newActor)) {
           return;
       }

       if (listOfActors.contains(newActor)) {
           System.out.println("Этот актёр уже есть в составе.");
           return;
       }

       listOfActors.set(matchingIndex, newActor);
   }

}
