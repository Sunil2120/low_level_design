import java.util.*;

/*
1) Can't do multiple undo/redo operations
2) ResumeEditor attributes are exposed to the outside world(public)
3) voilates encapsulation
4) no Caretaker, undo/redo is done in Client code
*/
/*class ResumeEditor{
    public String name;
    public String education;
    public String experience;

    public void printResume(){
        System.out.println("name : "+ name);
        System.out.println("education : "+ education);
        System.out.println("experience : "+ experience);
    }
}

class ResumeSnapshot{
    private String name;
    private String education;
    private String experience;

    public ResumeSnapshot(ResumeEditor resumeEditor){
        this.name = resumeEditor.name;
        this.education = resumeEditor.education;
        this.experience = resumeEditor.experience;
    }

    public void restore(ResumeEditor resumeEditor){
        resumeEditor.name = this.name;
        resumeEditor.education = this.education;
        resumeEditor.experience = this.experience;
    }
}*/

//Originator : class who internal state we want to store
class ResumeEditor{
    private String name;
    private String education;
    private String experience;

    public ResumeEditor(String name, String education, String experience){
        this.name = name;
        this.education = education;
        this.experience = experience;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setEducation(String education){
        this.education = education;
    }

    public void setExperience(String experience){
        this.experience = experience;
    }

    //Memento : which stores the internal state of the originator
    //Encapsulation is followed, everything is private here(constructor and properties)
    public static class Memento{
        private final String name;//final can't be edited outside
        private final String education;
        private final String experience;

        private Memento(String name, String education, String experience){
            this.name = name;
            this.education = education;
            this.experience = experience;
        }

         private String getName() {
            return name;
        }

        private String getEducation() {
            return education;
        }

        private String getExperience() {
            return experience;
        }

    }

    public Memento save(){
        return new Memento(name, education, experience);
    }

    public void restore(Memento memento){
        this.name = memento.getName();
        this.education = memento.getEducation();
        this.experience = memento.getExperience();
    }

    public void printResume(){
        System.out.println("name : "+ name);
        System.out.println("education : "+ education);
        System.out.println("experience : "+ experience);
        System.out.println();
    }
}

class ResumeHistory{
    private Stack<ResumeEditor.Memento> history = new Stack<>();

    public void save(ResumeEditor resumeEditor){
        history.push(resumeEditor.save());
    }

    public void undo(ResumeEditor resumeEditor){
        if(!history.isEmpty()){
            resumeEditor.restore(history.pop());
        }
    }
}





class Main{
    public static void main(String[] args){
        /*ResumeEditor resumeEditor = new ResumeEditor();
        
        resumeEditor.name = "Sunil M S";
        resumeEditor.experience = "2 years";
        resumeEditor.education = "B Tech";

        
        //first snapshot
        ResumeSnapshot snapshot = new ResumeSnapshot(resumeEditor);

        //Before restore
        resumeEditor.name = "Anil M S";
        resumeEditor.printResume();

        snapshot.restore(resumeEditor);
        //After restore
        resumeEditor.printResume();*/

        ResumeHistory resumeHistory = new ResumeHistory();
        ResumeEditor resumeEditor = new ResumeEditor("Sunil M S", "B.Tech", "2 Years");
        
        //first snapshot
        resumeHistory.save(resumeEditor);

        resumeEditor.setName("Anil M S");

        //second snapshot
        resumeHistory.save(resumeEditor);

        resumeEditor.setName("Sachin N B");
        resumeEditor.printResume();

        //first undo
        resumeHistory.undo(resumeEditor);
        resumeEditor.printResume();

        //second undo
        resumeHistory.undo(resumeEditor);
        resumeEditor.printResume();
    }
}