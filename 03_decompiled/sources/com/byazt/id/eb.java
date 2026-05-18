package com.byazt.id;

import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Field;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 116, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb {
    public static ThreadGroup ix() {
        try {
            Field declaredField = ThreadGroup.class.getDeclaredField("systemThreadGroup");
            declaredField.setAccessible(true);
            return (ThreadGroup) declaredField.get(ThreadGroup.class);
        } catch (Exception e) {
            st(e);
            return null;
        }
    }

    private static void st(Throwable th) {
        th.getMessage();
    }

    public static int st() {
        ThreadGroup ix = ix();
        if (ix == null) {
            return 0;
        }
        int activeCount = ix.activeCount();
        try {
            return ix.enumerate(new Thread[(activeCount / 2) + activeCount]);
        } catch (Throwable unused) {
            return activeCount;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.setKeepAliveTime(1L, TimeUnit.MILLISECONDS);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            st(e);
        }
        BlockingQueue<Runnable> queue = threadPoolExecutor.getQueue();
        while (true) {
            if (queue != null) {
                try {
                    if (queue.size() > 0) {
                        while (true) {
                            Runnable poll = queue.poll(0L, TimeUnit.MILLISECONDS);
                            if (poll == null) {
                                break;
                            } else {
                                poll.run();
                            }
                        }
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
            if (threadPoolExecutor.getActiveCount() == 0) {
                threadPoolExecutor.shutdown();
                return;
            }
            Thread.sleep(1000L);
        }
    }

    public static void st(ExecutorService executorService, final ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            try {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                threadPoolExecutor.setKeepAliveTime(2L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                st(e);
            }
            executorService.execute(new Runnable() { // from class: com.byazt.id.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    eb.ix(threadPoolExecutor);
                }
            });
        }
    }
}
