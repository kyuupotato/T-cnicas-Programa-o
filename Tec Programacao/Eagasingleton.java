public class Eagasingleton {
    

private static Eagasingleton instance =
    new Eagasingleton();

private Eagasingleton() {}

public static Eagasingleton getInstance() {

    return instance;
    }
}