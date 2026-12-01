package Amaan;

public class ConsumerClass implements Runnable{
    RunnableClass r;
    public ConsumerClass(RunnableClass r){
        this.r=r;
    }
    public void run(){
        for(int i=0;i<3;i++) {
            r.consume();
//
//            try {
//                Thread.sleep(500);
//            }catch(Exception e){
//                System.out.println(e);
//            }
        }
    }
}