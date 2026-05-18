package com.zjwh.android_wh_physicalfitness.utils;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AsyncExecutor {
    private static final String TAG = "AsyncExecutor";
    public static Handler handler = new Handler(Looper.getMainLooper());
    private static ExecutorService threadPool;

    public static abstract class Worker<T> {
        public void abort() {
        }

        public abstract T doInBackground();

        public void onCanceled() {
        }

        public void onPostExecute(T data) {
        }
    }

    public AsyncExecutor() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postCancel(final Worker worker) {
        handler.post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.4
            @Override // java.lang.Runnable
            public void run() {
                worker.onCanceled();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T postResult(final Worker<T> worker, final T result) {
        handler.post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.3
            @Override // java.lang.Runnable
            public void run() {
                worker.onPostExecute(result);
            }
        });
        return result;
    }

    public static synchronized void shutdownNow() {
        synchronized (AsyncExecutor.class) {
            try {
                ExecutorService executorService = threadPool;
                if (executorService != null && !executorService.isShutdown()) {
                    threadPool.shutdownNow();
                }
                threadPool = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <T> FutureTask<T> execute(final Worker<T> worker) {
        FutureTask<T> futureTask = new FutureTask<T>(new Callable<T>() { // from class: com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.1
            @Override // java.util.concurrent.Callable
            public T call() throws Exception {
                AsyncExecutor asyncExecutor = AsyncExecutor.this;
                Worker worker2 = worker;
                return (T) asyncExecutor.postResult(worker2, worker2.doInBackground());
            }
        }) { // from class: com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.2
            @Override // java.util.concurrent.FutureTask
            public void done() {
                try {
                    get();
                } catch (InterruptedException e) {
                    Log.e(AsyncExecutor.TAG, e.getMessage());
                    worker.abort();
                    AsyncExecutor.this.postCancel(worker);
                    e.printStackTrace();
                } catch (CancellationException e2) {
                    worker.abort();
                    AsyncExecutor.this.postCancel(worker);
                    Log.e(AsyncExecutor.TAG, e2.getMessage());
                    e2.printStackTrace();
                } catch (ExecutionException e3) {
                    Log.e(AsyncExecutor.TAG, e3.getMessage());
                    e3.printStackTrace();
                    throw new RuntimeException("An error occured while executing doInBackground()", e3.getCause());
                }
            }
        };
        threadPool.execute(futureTask);
        return futureTask;
    }

    public AsyncExecutor(ExecutorService threadPool2) {
        if (threadPool != null) {
            shutdownNow();
        }
        if (threadPool2 == null) {
            threadPool = Executors.newCachedThreadPool();
        } else {
            threadPool = threadPool2;
        }
    }

    public <T> FutureTask<T> execute(Callable<T> call) {
        FutureTask<T> futureTask = new FutureTask<>(call);
        threadPool.execute(futureTask);
        return futureTask;
    }
}
