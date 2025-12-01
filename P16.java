import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class P16 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);

        Runnable task = () -> {
            System.out.println("Task executed at: "+System.currentTimeMillis());
        };
        scheduledExecutorService.scheduleAtFixedRate(task,1,2, TimeUnit.SECONDS);
    }
}
