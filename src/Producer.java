public class Producer {
    private final String id;
    private final DistributedQueue queue;


    public Producer(String id, DistributedQueue queue) {
        this.id = id;
        this.queue = queue;
    }

    public void publish(String topic, String message) {
        System.out.println(id + " is publish a message to " + topic);
        queue.publishMessage(topic, new Message(message));
    }
}
