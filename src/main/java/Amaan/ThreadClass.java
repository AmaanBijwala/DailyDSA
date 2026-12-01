package Amaan;

public class ThreadClass {
    public static void main(String[] args) {
        RunnableClass r = new RunnableClass();
        ProducerClass p = new ProducerClass(r);
        ConsumerClass c = new ConsumerClass(r);
        Thread producer = new Thread(p, "Producer_Thread");
        Thread consumer=new Thread(c,"Consumer_Thread");
        producer.start();
        consumer.start();
    }
}
