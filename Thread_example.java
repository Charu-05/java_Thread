package Thread;
class a extends Thread{
    public void run(){
        for(int i=0;i<=10;i++){
        System.out.println("I am letter a");
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            System.out.println("error");
        }
        }

    }

}
class b extends Thread{
    public void run(){
        for(int i=0;i<=10;i++){
        System.out.println("I am letter b");
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            System.out.println("Error");
        }
        }
    }

}

public class Thread_example {
    public static void main(String[] args) {
        a name=new a();
        b name1=new b();
        name.start();
        name1.start();
        
    }
}
