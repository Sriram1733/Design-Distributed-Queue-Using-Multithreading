import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DistributedQueue {
    private final Map<String, List<Consumer>> topicsQueue;

    public DistributedQueue() {
        topicsQueue = new ConcurrentHashMap<>();
    }

    public void createTopic(String topic) {
        topicsQueue.putIfAbsent(topic, new CopyOnWriteArrayList<>());
        System.out.println("New " + topic + " is created");
    }

    public void subscribe(String topic, Consumer consumer) {
        List<Consumer> consumers = topicsQueue.get(topic);
        if(consumers != null) {
            System.out.println("The " + consumer.getId() + " is subscribed successfully to the " + topic);
            consumers.add(consumer);
        }
        else {
            System.out.println("The given topic is not there in the list!!");
        }
    }

    public void publishMessage(String topic, Message message) {
        List<Consumer> consumers = topicsQueue.get(topic);
        for(Consumer consumer : consumers) {
            consumer.receiveMessage(message);
        }
    }
}
