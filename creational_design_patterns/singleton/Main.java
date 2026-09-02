
//thread safe
class EagerSingleton {

    private static final EagerSingleton instance = new EagerSingleton();
    private EagerSingleton() {
        //prevents creating objects outside the class
    }

    public static EagerSingleton getInstance(){// this should be accessed without creating the object so static method
        return instance;
    }
}

//not thread safe
// class LazySingleton {

//     private static LazySingleton instance;
//     private LazySingleton() {

//     }

//     public static LazySingleton getInstance() {
//         if(instance == null){
//             instance = new LazySingleton();
//         }
//         return instance;
//     }

// }

//thread safe : synchronized -> not performance efficient
// class LazySingleton {

//     private static LazySingleton instance;
//     private LazySingleton() {

//     }

//     public static synchronized LazySingleton getInstance() {//synchronized : ensures that only one thread can call getInstance method at a time
//         if(instance == null){
//             instance = new LazySingleton();
//         }
//         return instance;
//     }

// }

//thread safe: double check locking -> peformance efficient
// class LazySingleton {

//     private static LazySingleton instance;
//     private LazySingleton() {

//     }

//     public static LazySingleton getInstance() {
//         if(instance == null){
//             synchronized (LazySingleton.class) {//synchronized : ensures that only one thread can call this block at a time
//                 if(instance == null) instance = new LazySingleton();
//             }
//         }

//         return instance;
//     }
// }

//thread safe: Bill Pugh Singleton -> most efficient + inner static class
class LazySingleton {

    
    private static class Holder {//will be loaded only when it is called
        private static LazySingleton instance = new LazySingleton();
    }

    private LazySingleton() {

    }

    public static LazySingleton getInstance(){
        return Holder.instance;
    }
}



class Main{
    public static void main(String[] args) {
        // EagerSingleton obj1 = new EagerSingleton();
        // EagerSingleton obj2 = new EagerSingleton();

        // System.out.println(obj1);
        // System.out.println(obj2);

        // EagerSingleton obj1 = EagerSingleton.getInstance();
        // EagerSingleton obj2 = EagerSingleton.getInstance();
        // System.out.println(obj1);
        // System.out.println(obj2);

        LazySingleton obj1 = LazySingleton.getInstance();
        LazySingleton obj2 = LazySingleton.getInstance();

        System.out.println(obj1);
        System.out.println(obj2);


    }
}