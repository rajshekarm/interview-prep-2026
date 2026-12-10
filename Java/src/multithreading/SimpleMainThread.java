package  multithreading;
import java.lang.Thread;

class SimpleThread{


    public static void main() {

        Application o = new Application();

        Thread t1 = new Thread(() -> {
            for(int i=0;i<100;i++)
                o.printSentenceOne();
        });

        Thread t2 = new Thread(()-> {
            for(int i=0;i<100;i++)
                o.printSentenceSecond(); });

        t1.start();
        t2.start();
    }
}

class Application{
    public void printSentenceOne()
    {
        System.out.println("Hi Div");
    }
    public void printSentenceSecond()
    {
        System.out.println("I love you");
    }
}