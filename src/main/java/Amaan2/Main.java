package Amaan2;

public class Main {
    public static void main(String[] args) {
        HoldIntegerSynchronized h=new HoldIntegerSynchronized();
        Thread t1= new Thread(()->{
            for(int i=1;i<4;i++){
                h.setSharedInt(i);
            }
        });
        Thread t2= new Thread(()->{
            for(int i=1;i<4;i++){
                h.getSharedInt();
            }
        });
        t1.start();
        t2.start();
    }
}
