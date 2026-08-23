import java.util.*;


//Tightly Couple with each other
//Violates SRP
//Difficult to assign roles
//Difficult to manage interactions
/*class User{
    public String name;
    private List<User> users;

    public User(String name){
        this.name = name;
        users = new ArrayList<>();
    }

    public void addCollaborator(User user){
        users.add(user);
    }

    public void makeChange(String change){
        System.out.println(name + " made a change -> "+ change + " to the document");
        broadCastChange(change);
    }

    public void broadCastChange(String change){
        for(User user : users){
            user.receiveChange(change, this);
        }
    }

    public void receiveChange(String change, User sender){
        System.out.println(name + " received changge \"" + change + "\" from "+ sender.name);
    }
}*/

//Mediator Interface
interface DocumentSessionMediator{
    void join(User user);
    void broadCastChange(String change, User sender);
}

//Concerete Mediator
class CollaborativeMediator implements DocumentSessionMediator{
    private List<User> users = new ArrayList<>();

    @Override
    public void join(User user){
        users.add(user);
    }

    @Override
    public void broadCastChange(String change, User sender){
        for(User user : users){
            if(user != sender) user.receiveChange(change, sender);
        }
    }

}

//User concrete class
//User not interacting with other users directly
//Interaction is through a mediator object
//Loose coupling between objects
//User is only responsible for making a change and for receiving a change
class User{
    private String name;
    private DocumentSessionMediator mediator;

    public User(String name, DocumentSessionMediator mediator){
        this.name = name;
        this.mediator = mediator;
    }

    public void makeChange(String change){
        System.out.println(name + " made a change \"" + change + "\"");
        mediator.broadCastChange(change, this);
    }

    public void receiveChange(String change, User sender){
        System.out.println(name + " received changge \"" + change + "\" from "+ sender.name);
    }
}

class Main{
    public static void main(String[] args) {
        /*User alice = new User("alice");
        User bob = new User("bob");
        User mercy = new User("mercy");

        alice.addCollaborator(bob);
        alice.addCollaborator(mercy);

        alice.makeChange("Hello from Alice");

        bob.makeChange("Hello from BOb");*/

        DocumentSessionMediator mediator = new CollaborativeMediator();
        
        User alice = new User("Alice", mediator);
        User bob = new User("Bob", mediator);
        User merry = new User("Merry", mediator);

        mediator.join(alice);
        mediator.join(bob);
        mediator.join(merry);

        alice.makeChange("Hello from Alice");
        System.out.println();

        bob.makeChange("Hello from Bob");
        System.out.println();

        merry.makeChange("Hello from Merry");
    }
}