import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;

// https://medium.com/@vinciabhinav7/concurrency-in-java-executorservice-future-and-callable-f22a7fbeefe2

public class ExecutorServiceDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

    /* The ExecutorService, Future, and Callable are Java concurrency concepts that provide
    a high-level abstraction for executing tasks asynchronously and obtaining their results.
    Concurrency is the ability of a system to manage multiple tasks simultaneously.
    It is essential for improving the performance and responsiveness of the system.  */

    /* An ExecutorService is a utility in Java that provides a way to execute tasks concurrently.
    It manages a pool of worker threads, and allows you to submit tasks for execution.
    The ExecutorService handles creation, management, and reusability of threads,
    making it easier to handle concurrent tasks in multithreaded applications. */

        ExecutorService executorService1 = Executors.newSingleThreadExecutor();

        ExecutorService executorService2 = Executors.newCachedThreadPool();

        ExecutorService executorService3 = Executors.newFixedThreadPool(2);

        // If you want to schedule a task to run with delay or periodically then you can use ScheduledThreadPoolExecutor class


        executorService1.execute(()-> System.out.println("Executor Service 1"));

        executorService1.shutdown();

        // execute method takes only runnable object and lambda expression as input

        executorService2.execute(new Runnable() {
            @Override
            public void run() {
                System.out.println("Executor Service 2");
            }
        });

        executorService2.shutdown();

        // submit can take runnable, callable and lambda expression as input
        // The Future interface represents the result of an asynchronous computation for submit method
        // It provides methods to check if the computation is complete, wait for the result, and retrieve the result

        executorService3.submit(new Runnable() {
            @Override
            public void run() {
                System.out.println("Running with thread of Executor Service 3");
            }
        });

        Future<Integer> res = executorService3.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return 10+1;
            }
        });

        if(res.isDone())
        {
            System.out.println(res.get());
        }

        System.out.println(res.get());

        // You can cancel a task (Runnable or Callable) submitted to a Java ExecutorService by calling the cancel()
        // method on the Future returned when the task is submitted. Cancelling the task is only possible
        // if the task has not yet started executing.

        res.cancel(true);

        // We can invoke shutdown() method to finish execution of all the submitted tasks and terminate the thread pool
        executorService3.shutdown();

        // If you want to shut down the ExecutorService immediately, you can call the shutdownNow() method.
        // This will attempt to stop all executing tasks right away, and skips all submitted but non-processed tasks.
        // There are no guarantees given about the executing tasks. Perhaps they stop, perhaps the execute until the end.
        executorService3.shutdownNow();

        // The ExecutorService awaitTermination() method will block the thread calling it until either the ExecutorService has shutdown completely,
        // or until a given time out occurs. The awaitTermination() method is typically called after calling shutdown() or shutdownNow().

        executorService3.awaitTermination(10_000L, TimeUnit.MILLISECONDS);

        /* The invokeAny() method takes a collection of Callable objects, or sub interfaces of Callable.
        Invoking this method does not return a Future, but returns the result of one of the Callable objects.
        You have no guarantee about which of the Callable's results you get. Just one of the ones that finish.
        If one Callable finishes, so that a result is returned from invokeAny(), then the rest of the Callable instances are cancelled.
        If one of the tasks complete (or throws an exception), the rest of the Callable's are cancelled. */

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Set<Callable<String>> callables = new HashSet<Callable<String>>();

        callables.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 1";
            }
        });
        callables.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 2";
            }
        });
        callables.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 3";
            }
        });

        String result = executorService.invokeAny(callables);

        System.out.println("result = " + result);

        executorService.shutdown();

        /* The invokeAll() method invokes all of the Callable objects you pass to it in the collection passed as parameter.
        The invokeAll() returns a list of Future objects via which you can obtain the results of the executions of each Callable.
        Keep in mind that a task might finish due to an exception, so it may not have "succeeded". There is no way on a Future to tell the difference. */

        ExecutorService executorService4 = Executors.newSingleThreadExecutor();

        Set<Callable<String>> callable = new HashSet<Callable<String>>();

        callable.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 1";
            }
        });
        callable.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 2";
            }
        });
        callable.add(new Callable<String>() {
            public String call() throws Exception {
                return "Task 3";
            }
        });

        List<Future<String>> futures = executorService4.invokeAll(callable);

        for(Future<String> future : futures){
            System.out.println("future.get = " + future.get());
        }

        executorService4.shutdown();

        //Issues with ExecutorService-> Allows manual thread management, get() is blocking, waiting for the task to complete, No built-in support for chaining or exception handling

    }
}