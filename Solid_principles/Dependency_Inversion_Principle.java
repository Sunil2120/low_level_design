// class RecentlyAdded{
//     public void getRecommendation(){

//     }
// }

// class GenreBased{
//     public void getRecommendation(){

//     }
// }

// class TrendingBased{
//     public void getRecommendation(){

//     }
// }



// //High level and low level modules are tightly coupled

// class RecommendationEngine{//high level module
//     public RecentlyAdded recentlyAdded = new RecentlyAdded();//low level module

//     public void getRecommendation() {
//         recentlyAdded.getRecommendation();
//     }
// }


interface RecommendationStrategy {
    void recommend();
}

class RecentlyAddedStrategy implements RecommendationStrategy{

    public void recommend() {
        System.out.println("Recently Added Recommendation");
    }
}

class TrendingBasedStrategy implements RecommendationStrategy{

    public void recommend() {
        System.out.println("Trend Based Recommendation");
    }
}

class GenreBasedStrategy implements RecommendationStrategy{

    public void recommend() {
        System.out.println("Genre Based Recommendation");
    }
}

class RecommendationEngine {
    private RecommendationStrategy strategy;
    public RecommendationEngine(RecommendationStrategy strategy){
        this.strategy = strategy;
    }

    public void getRecommendation(){
        strategy.recommend();
    }
}


class Main{
    public static void main(String[] args) {
        RecommendationEngine recommendationEngine = new RecommendationEngine(new TrendingBasedStrategy());
        recommendationEngine.getRecommendation();

        RecommendationEngine recommendationEngine2 = new RecommendationEngine(new GenreBasedStrategy());
        recommendationEngine2.getRecommendation();
    }
}