package com.tianmu.c.i.b;

import android.text.TextUtils;
import com.tianmu.biz.utils.f0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f10653a;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private ThreadPoolExecutor f10654a;
        private int b;
        private int c;
        private long d;

        private b(int i, int i2, long j) {
            this.b = i;
            this.c = i2;
            this.d = j;
        }

        private boolean b(Runnable runnable) {
            com.tianmu.c.i.a.c cVar;
            BlockingQueue<Runnable> queue = this.f10654a.getQueue();
            if (queue == null || queue.size() == 0) {
                return false;
            }
            if (runnable instanceof com.tianmu.c.i.a.d) {
                cVar = ((com.tianmu.c.i.a.d) runnable).a();
                if (cVar == null) {
                    return false;
                }
            } else {
                cVar = null;
            }
            for (Runnable runnable2 : queue) {
                if (runnable2 instanceof com.tianmu.c.i.a.d) {
                    com.tianmu.c.i.a.c a2 = ((com.tianmu.c.i.a.d) runnable2).a();
                    if (a2 == null) {
                        return false;
                    }
                    if ((!TextUtils.isEmpty(a2.a()) && !TextUtils.isEmpty(cVar.a()) && a2.a().equals(cVar.a())) || (!TextUtils.isEmpty(a2.b()) && !TextUtils.isEmpty(cVar.b()) && a2.b().equals(cVar.b()))) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void a(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            if (this.f10654a == null) {
                this.f10654a = new ThreadPoolExecutor(this.b, this.c, this.d, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
            }
            if (b(runnable)) {
                return;
            }
            this.f10654a.execute(runnable);
        }
    }

    public static b a() {
        if (f10653a == null) {
            synchronized (d.class) {
                try {
                    if (f10653a == null) {
                        int availableProcessors = Runtime.getRuntime().availableProcessors();
                        int i = (availableProcessors * 2) + 1;
                        f0.d("cpu num:" + availableProcessors);
                        f10653a = new b(i, i, 0L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10653a;
    }
}
