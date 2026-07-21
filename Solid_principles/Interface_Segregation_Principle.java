// interface UberUser {
//     void bookRide();
//     void dropUser();
//     void trackEarnings();
//     void trackDriverLocation();
//     void payDriver();
// }

// class Rider implements UberUser{

//     public void bookRide () {}//Not required

//     public void dropUser(){}//Required

//     public void trackEarnings(){}//required
//     public void trackDriverLocation(){}//Not required
//     public void payDriver(){}//not required

// }

interface UserInterface {
    void bookRide();
    void trackDriverLocation();
}

interface RiderInterface {
    void trackEarnings();
    void dropUser();
}

class Rider implements RiderInterface {
    public void trackEarnings() {}//required
    public void dropUser() {}//required
}

class User implements UserInterface {
    public void bookRide() {}//required
    public void trackDriverLocation() {}//required
}