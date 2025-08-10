public class Thredsafesigleton {

    private static Thredsafesigleton instance = null;
    
    private Thredsafesigleton() {}

    public static Thredsafesigleton getinstance() {
        
        synchronized(Thredsafesigleton.class){
            
            if (instance == null) {
               
                instance = new Thredsafesigleton();
            }
        }
        return instance;
    }
}