
import java.util.*;


interface EmailTemplate extends Cloneable{//Cloneable helps in deep cloning
    EmailTemplate clone();
    void setContent(String content);
    void send(String to);
}

class WelcomeEmail implements EmailTemplate{
    private String subject;
    private String content;

    public WelcomeEmail(){
        this.subject = "Welcome to TUF+";
        this.content = "Thank you for purchasing subscription";
    }

    @Override
    public WelcomeEmail clone(){//ensure deep cloning
        try{
            return (WelcomeEmail) super.clone();//deep clone
        }
        catch(CloneNotSupportedException ex){
            throw new RuntimeException("Cloning failed");
        }
        
    }

    @Override
    public void setContent(String content){
        this.content = content;
    }

    @Override
    public void send(String to){
        System.out.println("Sending to "+to+" Subject : [ "+subject+" ] Content : "+content);
    }

}

class EmailTemplateRegistry{
    private static final Map<String, EmailTemplate> templateMap = new HashMap<>();

   static {
        templateMap.put("welcome", new WelcomeEmail());
        //templateMap.put("payment", new Payment()); 
   }

   public static EmailTemplate getTemplate(String type){
        return templateMap.get(type).clone();
   }
}



class Main{
    public static void main(String[] args) {
        // EmailTemplate welcomeEmail1 = new WelcomeEmail();
        // welcomeEmail1.setContent("Fuck OFF");

        // EmailTemplate welcomeEmail2 = new WelcomeEmail();
        // welcomeEmail2.setContent("Thank you");

        // welcomeEmail1.send("sunilms2120@gmail.com");
        // welcomeEmail2.send("sunilms2120@gmail.com");

        // EmailTemplate welcomeEmail1 = new WelcomeEmail();
        // welcomeEmail1.setContent("Fuck OFF");

        // EmailTemplate welcomeEmail2 = welcomeEmail1.clone();
        // welcomeEmail2.setContent("Thank you");

        // EmailTemplate welcomeEmail3 = welcomeEmail1.clone();
        // welcomeEmail3.setContent("Thank you 2");

        // welcomeEmail1.send("sunilms2120@gmail.com");
        // welcomeEmail2.send("sunilms2120@gmail.com");
        // welcomeEmail3.send("sunilms2120@gmail.com");

        EmailTemplate welcomeTemplate1 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeTemplate1.setContent("Fuck OFF");

        EmailTemplate welcomeTemplate2 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeTemplate2.setContent("Thank you");

        EmailTemplate welcomeTemplate3 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeTemplate3.setContent("Thank you 2");

        //all three different objects
        System.out.println(welcomeTemplate1);
        System.out.println(welcomeTemplate2);
        System.out.println(welcomeTemplate3);

        welcomeTemplate1.send("sunilms2120@gmail.com");
        welcomeTemplate2.send("sunilms2120@gmail.com");
        welcomeTemplate3.send("sunilms2120@gmail.com");


    }
}