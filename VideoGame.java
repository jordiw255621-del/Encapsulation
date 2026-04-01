class VideoGame {
    // The three attributes here are name, rating and price
    String name;
    int rating;
    double price;

    // this is the constructor of the class
    // it constructs a 'VideoGame' object (name is same as class name)
    VideoGame(String name, int rating, double price) {
        this.name = name;
        this.rating = rating;
        this.price = price;
    }

    // these are each method (void as it doesn't return anything)
    // startGame, stopGame, playGame
    void startGame() {
        System.out.println("The game " + this.name + " has started.");
    }

    void stopGame() {
        System.out.println("The game " + this.name + " has stopped.");
    }

    void playGame() {
        System.out.println("The game " + this.name + " is playing.");
    }
}