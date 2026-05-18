package com.zjwh.android_wh_physicalfitness.utils;

import android.os.Handler;
import android.os.Looper;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class SafeAsyncTask<ResultT> implements Callable<ResultT> {
    protected static final Executor DEFAULT_EXECUTOR = Executors.newFixedThreadPool(25);
    public static final int DEFAULT_POOL_SIZE = 25;
    public static final String TAG = "SafeAsyncTask";
    protected Executor executor;
    protected FutureTask<Void> future;
    protected Handler handler;
    protected StackTraceElement[] launchLocation;

    public static class Task<ResultT> implements Callable<Void> {
        protected final Handler handler;
        protected final SafeAsyncTask<ResultT> parent;

        public Task(SafeAsyncTask<ResultT> parent) {
            this.parent = parent;
            Handler handler = parent.handler;
            this.handler = handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public ResultT doCall() throws Exception {
            return this.parent.call();
        }

        public void doException(final Exception e) throws Exception {
            if (this.parent.launchLocation != null) {
                ArrayList arrayList = new ArrayList(Arrays.asList(e.getStackTrace()));
                arrayList.addAll(Arrays.asList(this.parent.launchLocation));
                e.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]));
            }
            postToUiThreadAndWait(new Callable<Object>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.3
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    Exception exc = e;
                    if ((exc instanceof InterruptedException) || (exc instanceof InterruptedIOException)) {
                        Task.this.parent.onInterrupted(exc);
                        return null;
                    }
                    Task.this.parent.onException(exc);
                    return null;
                }
            });
        }

        public void doFinally() throws Exception {
            postToUiThreadAndWait(new Callable<Object>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.5
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    Task.this.parent.onFinally();
                    return null;
                }
            });
        }

        public void doPreExecute() throws Exception {
            postToUiThreadAndWait(new Callable<Object>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.1
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    Task.this.parent.onPreExecute();
                    return null;
                }
            });
        }

        public void doSuccess(final ResultT r) throws Exception {
            postToUiThreadAndWait(new Callable<Object>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    Task.this.parent.onSuccess(r);
                    return null;
                }
            });
        }

        public void doThrowable(final Throwable e) throws Exception {
            if (this.parent.launchLocation != null) {
                ArrayList arrayList = new ArrayList(Arrays.asList(e.getStackTrace()));
                arrayList.addAll(Arrays.asList(this.parent.launchLocation));
                e.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]));
            }
            postToUiThreadAndWait(new Callable<Object>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.4
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    Task.this.parent.onThrowable(e);
                    return null;
                }
            });
        }

        public void postToUiThreadAndWait(final Callable c) throws Exception {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Exception[] excArr = new Exception[1];
            this.handler.post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask.Task.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            c.call();
                        } catch (Exception e) {
                            excArr[0] = e;
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
            countDownLatch.await();
            Exception exc = excArr[0];
            if (exc != null) {
                throw exc;
            }
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            try {
                try {
                    doPreExecute();
                    doSuccess(doCall());
                } finally {
                    doFinally();
                }
            } catch (Exception e) {
                try {
                    doException(e);
                } catch (Exception e2) {
                    Log.e(SafeAsyncTask.TAG, e2.getMessage());
                }
                return null;
            } catch (Throwable th) {
                try {
                    doThrowable(th);
                } catch (Exception e3) {
                    Log.e(SafeAsyncTask.TAG, e3.getMessage());
                }
                return null;
            }
            return null;
        }
    }

    public SafeAsyncTask() {
        this.executor = DEFAULT_EXECUTOR;
    }

    public boolean cancel(boolean mayInterruptIfRunning) {
        FutureTask<Void> futureTask = this.future;
        if (futureTask != null) {
            return futureTask.cancel(mayInterruptIfRunning);
        }
        throw new UnsupportedOperationException("You cannot cancel this task before calling future()");
    }

    public void execute() {
        execute(Thread.currentThread().getStackTrace());
    }

    public SafeAsyncTask<ResultT> executor(Executor executor) {
        this.executor = executor;
        return this;
    }

    public FutureTask<Void> future() {
        FutureTask<Void> futureTask = new FutureTask<>(newTask());
        this.future = futureTask;
        return futureTask;
    }

    public SafeAsyncTask<ResultT> handler(Handler handler) {
        this.handler = handler;
        return this;
    }

    public Task<ResultT> newTask() {
        return new Task<>(this);
    }

    public void onException(Exception e) throws RuntimeException {
        onThrowable(e);
    }

    public void onFinally() throws RuntimeException {
    }

    public void onInterrupted(Exception e) {
        onException(e);
    }

    public void onPreExecute() throws Exception {
    }

    public void onSuccess(ResultT t) throws Exception {
    }

    public void onThrowable(Throwable t) throws RuntimeException {
        t.printStackTrace();
        Log.e(TAG, "Throwable caught during background processing");
    }

    public void execute(StackTraceElement[] launchLocation) {
        this.launchLocation = launchLocation;
        this.executor.execute(future());
    }

    public Executor executor() {
        return this.executor;
    }

    public Handler handler() {
        return this.handler;
    }

    public SafeAsyncTask(Handler handler) {
        this.handler = handler;
        this.executor = DEFAULT_EXECUTOR;
    }

    public SafeAsyncTask(Executor executor) {
        this.executor = executor;
    }

    public SafeAsyncTask(Handler handler, Executor executor) {
        this.handler = handler;
        this.executor = executor;
    }
}
