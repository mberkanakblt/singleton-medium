package singleton.lazy;

public class Test {
    public static void main(String[] args) {
        SingletonExample s1 = SingletonExample.getInstance();
        SingletonExample s2 = SingletonExample.getInstance();

        System.out.println(s1);
        System.out.println(s2);
    }
}


