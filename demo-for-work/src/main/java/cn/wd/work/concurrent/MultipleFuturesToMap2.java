package cn.wd.work.concurrent;

import com.google.common.collect.Lists;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class MultipleFuturesToMap2 {
    public static void main(String[] args) throws Exception {
        // 创建线程池
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                5,  // corePoolSize
                10, // maxPoolSize
                60L, // keepAliveTime
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(100),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        List<String> list = Arrays.asList("1", "2", "3", "4", "5");

        try {
            // 1. 分批次
            List<List<String>> batches = Lists.partition(list, 2);

            // 2. 为每批创建异步任务
            List<CompletableFuture<List<String>>> futures = batches.stream()
                    .map(item -> CompletableFuture.supplyAsync(() -> {
                        if (item.contains("1")){
                            try {
                                Thread.sleep(2000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }

                        if (item.contains("3")){
                            try {
                                Thread.sleep(3000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        return item; // 这里可以添加实际处理逻辑
                    }, executor))
                    .collect(Collectors.toList());

            // 3. 合并所有future
            CompletableFuture<Void> allDone = CompletableFuture.allOf(
                    futures.toArray(new CompletableFuture[0]));

            // 4. 获取最终结果（这里会阻塞直到所有任务完成）
            List<List<String>> result = allDone.thenApply(v ->
                            futures.stream()
                                    .map(MultipleFuturesToMap2::getFuture)
                                    .filter(Objects::nonNull).collect(Collectors.toList()))
                    .get(); // 使用get()确保等待所有任务完成

            System.out.println("Final result: " + result);
        } finally {
            // 优雅关闭线程池
            executor.shutdown();
            try {
                if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }

    private static List<String> getFuture(CompletableFuture<List<String>> future) {
        try {
            return future.get();
        } catch (Exception e) {
            return null;
        }
    }
}