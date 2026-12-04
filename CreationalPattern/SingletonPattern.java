package CreationalPattern;

// Thread Safe (Eager Loading)
class Singleton {
    private static final Singleton instance = new Singleton();

    private Singleton(){}

    public static Singleton getInstance(){
        return instance;
    }
}

// Not Thread Safe (Lazy Loading)
class Singleton2 {
    private static Singleton2 instance;

    private Singleton2(){}

    public static synchronized Singleton2 getInstance(){
        if(instance == null){
            instance = new Singleton2();
        }
        return instance;
    }
}

// Double-checked locking
class Singleton3 {
    private static volatile Singleton3 instance;

    private Singleton3(){}

    public static Singleton3 getInstance(){
        if(instance == null){
            synchronized (Singleton3.class){
                if(instance == null){
                    instance = new Singleton3();
                }
            }
        }
        return instance;
    }
}

// Bill Pugh CreationalPattern.Singleton
class Singleton4 {
    private Singleton4(){}

    private static class Holder {
        private static final Singleton4 instance = new Singleton4();
    }

    public static Singleton4 getInstance(){
        return Holder.instance;
    }
}

public class SingletonPattern {

    public static void main(String[] args) {
        System.out.println(Singleton.getInstance());
        System.out.println(Singleton.getInstance());
    }
}