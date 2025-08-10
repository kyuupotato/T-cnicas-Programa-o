public class Theadsafesigletonlock {
    
    private static Theadsafesigletonlock instance = null;
    
    public static Theadsafesigletonlock getinstanceDoubleLocking(){
        
            synchronized(Theadsafesigletonlock.class){
               
                if (instance == null) {
               
                    instance = new Theadsafesigletonlock();
            }
        } 
        return instance;
    }
}
