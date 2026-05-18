package com.obs.services.internal.task;

import com.obs.services.exception.ObsException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BlockRejectedExecutionHandler implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e) {
            if (runnable instanceof RunnableFuture) {
                throw new RejectedExecutionException(e);
            }
            ObsException obsException = new ObsException(e.getMessage(), e);
            if (runnable instanceof RestoreObjectTask) {
                RestoreObjectTask restoreObjectTask = (RestoreObjectTask) runnable;
                restoreObjectTask.getProgressStatus().failTaskIncrement();
                restoreObjectTask.getCallback().onException(obsException, restoreObjectTask.getTaskRequest());
            }
        }
    }
}
