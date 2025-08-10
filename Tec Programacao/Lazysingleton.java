public class Lazysingleton {
    
    private static Lazysingleton instance = null;

    private Lazysingleton() {}

    public static Lazysingleton getInstance() {
       
        if (instance == null) {
       
            instance = new Lazysingleton();
        }
        return instance;
    }

}
