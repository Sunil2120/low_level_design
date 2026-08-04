interface Logistics{
    void send();
}


class Road implements Logistics{

    @Override
    public void send(){
        System.out.println("Sending via road");
    }
}

class Air implements Logistics{

    @Override
    public void send(){
        System.out.println("Sending via Air");
    }
}

class Train implements Logistics{

    @Override
    public void send(){
        System.out.println("Sending via train");
    }
}

class LogisticsFactory{
    public static Logistics getLogistics(String mode){

        if(mode.equalsIgnoreCase("AIR")) return new Air();
        else if(mode.equalsIgnoreCase("ROAD")) return new Road();
        else if(mode.equalsIgnoreCase("train")) return new Train();
        else throw new IllegalArgumentException("Invalid mode : "+mode);
    }
}

// class LogisticsService {
//     public void send(String mode) {//violates SRP and OCP
//         if(mode.equalsIgnoreCase("AIR")){
//             Logistics logistics = new Air();
//             logistics.send();
//         }

//         else if(mode.equalsIgnoreCase("ROAD")){
//             Logistics logistics = new Road();
//             logistics.send();
//         }
//         else if(mode.equalsIgnoreCase("train")){
//             Logistics logistics = new Train();
//             logistics.send();
//         }
//         else throw new IllegalArgumentException("Invalid mode : "+mode);
//     }
// }

class LogisticsService {
    public void send(String mode) {//Follows SRP and OCP : no change is required in client code
        Logistics logistics = LogisticsFactory.getLogistics(mode);
        logistics.send();
    }
}


class Main{
    public static void main(String[] args){
        LogisticsService logisticsService = new LogisticsService();
        logisticsService.send("Air");
        logisticsService.send("Road");
        logisticsService.send("Train");

    }
}