package Amaan;

public class ProducerClass implements Runnable{
   RunnableClass r;
   public ProducerClass(RunnableClass r){
       this.r=r;
   }
    public void run(){
       for(int i=0;i<3;i++) {
           r.produce();
//           try {
//               Thread.sleep(500);
//           }catch(Exception e){
//               System.out.println(e);
//           }
       }
    }
}