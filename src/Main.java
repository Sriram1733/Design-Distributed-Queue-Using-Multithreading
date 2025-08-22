/*
The Problem Without volatile:

The running variable is accessed by TWO different threads:

Main thread: calls stopConsuming() → sets running = false
Consumer thread: in run() method → checks while (running)

Without volatile: Each thread might keep its own cached copy of running
Consumer thread might never see the change made by the main thread

Result: Consumer thread runs forever, never stops!!
*/


public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("In Memory Distributed System Using Multithreading!!");

        DistributedQueue queue = new DistributedQueue();

        // Create a Topic
        queue.createTopic("Topic1");
        queue.createTopic("Topic2");
        System.out.println();

        // Create a Producer
        Producer producer1 = new Producer("Producer1", queue);
        Producer producer2 = new Producer("Producer2", queue);

        // Create a Consumer
        Consumer consumer1 = new Consumer("Consumer1");
        Consumer consumer2 = new Consumer("Consumer2");
        Consumer consumer3 = new Consumer("Consumer3");
        Consumer consumer4 = new Consumer("Consumer4");

        // Subscribe Consumers
        queue.subscribe("Topic1", consumer1);
        queue.subscribe("Topic1", consumer2);
        queue.subscribe("Topic1", consumer3);
        queue.subscribe("Topic1", consumer4);
        System.out.println();

        queue.subscribe("Topic2", consumer2);
        queue.subscribe("Topic2", consumer3);
        System.out.println();

        // Start Consuming
        consumer1.startConsuming();
        consumer2.startConsuming();
        consumer3.startConsuming();
        consumer4.startConsuming();

        // Publish a message to Topics
        producer1.publish("Topic1","Java Developer");
        Thread.sleep(200);
        System.out.println();
        producer2.publish("Topic2","React Developer");
        Thread.sleep(500);
        System.out.println();

        // Stop Consuming
        consumer1.stopConsuming();
        consumer2.stopConsuming();
        consumer3.stopConsuming();
        consumer4.stopConsuming();
    }
}