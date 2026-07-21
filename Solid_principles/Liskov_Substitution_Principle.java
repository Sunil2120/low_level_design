
import javax.sound.sampled.SourceDataLine;

// class Rectangle {
//     int width, height;

//     void setWidth(int w) {
//         width = w;
//     }

//     void setHeight(int h){
//         height = h;
//     }

//     int getArea() {
//         return width*height;
//     }
// }

// class Square extends Rectangle{

//     @Override
//     void setWidth(int w) {
//         width = w;
//         height = w;
//     }

//     @Override
//     void setHeight(int h){
//         height = h;
//         width = h;
//     }
// }

// class Main {
//     public static void main(String[] args){
//         Rectangle r = new Square();

//         r.setHeight(10);
//         r.setWidth(5);
//         System.out.println("Area : "+r.getArea());//25 wrong
//     }
// }


class Notification {
    public void sendNotification(){
        System.out.println("Notification sent");
    }
}

class WhatsappNotification extends Notification{

    @Override
    public void sendNotification(){
        System.out.println("Whatsapp Notification sent");
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(){
        System.out.println("Email Notification sent");
    }
}

class Main {
    public static void main(String[] args){
        Notification wNotification = new WhatsappNotification();
        wNotification.sendNotification();

        Notification eNotification = new EmailNotification();
        eNotification.sendNotification();
    }
}
