import java.util.*;

class Light{

    public void on(){
        System.out.println("Light Turned ON");
    }

    public void off(){
        System.out.println("Light Turned OFF");
    }
}

class AC{

    public void on(){
        System.out.println("AC Turned ON");
    }

    public void off(){
        System.out.println("AC Turned OFF");
    }
}

//Command interface - separate object for each request
interface Command{
    void execute();
    void undo();
}

//Command Concrete Classes
class LightOnCommand implements  Command{
    private Light light;

    public LightOnCommand(Light light){
        this.light = light;
    }

    @Override
    public void execute(){
        light.on();
    }

    @Override
    public void undo(){
        light.off();
    }
}

class LightOffCommand implements  Command{
    private Light light;

    public LightOffCommand(Light light){
        this.light = light;
    }

    @Override
    public void execute(){
        light.off();
    }

    @Override
    public void undo(){
        light.on();
    }
}

class AcOnCommand implements  Command{
    private AC ac;

    public AcOnCommand(AC ac){
        this.ac = ac;
    }

    @Override
    public void execute(){
        ac.on();
    }

    @Override
    public void undo(){
        ac.off();
    }
}

class AcOffCommand implements  Command{
    private AC ac;

    public AcOffCommand(AC ac){
        this.ac = ac;
    }

    @Override
    public void execute(){
        ac.off();
    }

    @Override
    public void undo(){
        ac.on();
    }
}

//Sender/Invoker class
class RemoteControl{//no tight coupling between sender and receiver
    private Command[] buttons  = new Command[4];
    private Stack<Command> commandHistory = new Stack<>();

    public void setCommand(int slot, Command command){
        this.buttons[slot] = command;
    }

    public void pressButton(int slot){
        if(this.buttons[slot] != null){
            this.buttons[slot].execute();
            this.commandHistory.push(this.buttons[slot]);
        }
        else{
            System.out.println("Slot not set");
        }
    }

    public void pressUndo(){
        if(!commandHistory.isEmpty()){
            commandHistory.pop().undo();
        }
        else{
            System.out.println("No commands to undo.");
        }
    }
}



/*class RemoteControl{
    private AC ac;
    private Light light;
    private String lastAction;

    public RemoteControl(AC ac, Light light){
        this.ac = ac;
        this.light = light;
    }

    public void pressLightOn(){
        light.on();
        lastAction = "LIGHT_ON";
    }

    public void pressLightOff(){
        light.off();
        lastAction = "LIGHT_OFF";
    }

    public void pressAcOn(){
        ac.on();
        lastAction = "AC_ON";
    }

    public void pressAcOff(){
        ac.off();
        lastAction = "AC_OFF";
    }

    public void undo(){
        switch(lastAction){
            case "LIGHT_ON" : {
                light.off();
                lastAction = "LIGHT_OFF";
                break;
            }
            case "LIGHT_OFF" : {
                light.on();
                lastAction = "LIGHT_ON";
                break;
            }
            case "AC_ON" : {
                ac.off();
                lastAction = "AC_OFF";
                break;
            }
            case "AC_OFF" : {
                ac.on();
                lastAction = "AC_ON";
                break;
            }
            default: System.out.println("No action to undo."); break;
        };
    }


}*/


class Main{
    public static void main(String[] args){
        /*Light light = new Light();
        AC ac = new AC();

        RemoteControl rc = new RemoteControl(ac, light);
        rc.pressLightOn();
        rc.pressAcOn();
        rc.undo();*/

        Light light = new Light();
        AC ac = new AC();

        RemoteControl rc = new RemoteControl();
        rc.setCommand(0, new LightOnCommand(light));
        rc.setCommand(1, new LightOffCommand(light));
        rc.setCommand(2, new AcOnCommand(ac));
        rc.setCommand(3, new AcOffCommand(ac));

        rc.pressButton(0);//Light On
        rc.pressButton(3);//AC Off
        rc.pressUndo();// AC On
        rc.pressButton(2);// Ac On

        rc.pressUndo();// Ac off
        rc.pressButton(1);// Light Off



    }
}

/*Problems
1) Tight Coupling between RemoteControl and Light, AC (Devices)
2) new Command requires code changes
3) OCP is voilated
4) Undo is poorly implemented
5) no previous command history

Command Design Pattern
1) Behavioral Design Pattern
2) creates a separte object for each request(Command)
3) Decouples Sender(RemoteControl) from Receiver(Devices -> Light, AC)

client -> invoker -> issues command -> command.exec -> receiver










*/





