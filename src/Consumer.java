import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Consumer implements Runnable{
    private final String id;
    private final BlockingQueue<Message> blockingQueue;
    private Thread consumerThread;
    private volatile boolean runnable;

    public Consumer(String id) {
        this.id = id;
        blockingQueue = new LinkedBlockingQueue<>();
    }

    public void receiveMessage(Message message) {
        blockingQueue.add(message);
    }

    public void startConsuming() {
        if(!runnable) {
            runnable = true;
            consumerThread = new Thread(this);
            consumerThread.start();
        }
    }

    public void stopConsuming() {
        runnable = false;
        if (consumerThread != null) {
            consumerThread.interrupt();
        }
    }

    @Override
    public void run() {
        while(runnable && !Thread.currentThread().isInterrupted()) {
            try {
                Message message = blockingQueue.poll(100, TimeUnit.MILLISECONDS);
                if(message != null) {
                    System.out.println(id + " is consumed " + message.getContent());
                }
            } catch (InterruptedException e) {
                consumerThread.interrupt();
                break;
            }
        }
    }

    public String getId() {
        return id;
    }
}
