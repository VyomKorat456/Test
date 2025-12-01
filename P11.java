import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class P11 {

    private static final AtomicInteger idGenerator = new AtomicInteger(1);

    private static final ThreadLocal<Integer> threadId=ThreadLocal.withInitial(()-> idGenerator.getAndIncrement());
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for(int i=1;i<=10;i++){
            int taskNumber = i;

            executorService.submit(()->{
                System.out.println(
                        "Task " + taskNumber +
                                " executed by: "+Thread.currentThread().getName()+
                                " | ThreadLocal ID: "+threadId.get()
                );
            });
        }
    }
}
