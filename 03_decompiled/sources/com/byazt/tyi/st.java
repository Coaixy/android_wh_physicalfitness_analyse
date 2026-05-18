package com.byazt.tyi;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.byazt.id.m;
import com.byazt.oeb.t;
import com.byazt.xv.st;
import com.byazt.yo.k;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 487, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final int st = Runtime.getRuntime().availableProcessors();
    public static final st.AbstractC0313st<Executor> ix = new st.AbstractC0313st<Executor>() { // from class: com.byazt.tyi.st.1
        @Override // com.byazt.xv.st.AbstractC0313st
        @SuppressLint({"CI_NotAllowInvokeExecutorsMethods"})
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Executor ix(Object... objArr) {
            return new k((int) (st.st * 0.5d), Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new m("xecutorUtil$1"));
        }
    };
    public static final st.AbstractC0313st<ExecutorService> l = new st.AbstractC0313st<ExecutorService>() { // from class: com.byazt.tyi.st.2
        @Override // com.byazt.xv.st.AbstractC0313st
        @SuppressLint({"CI_NotAllowInvokeExecutorsMethods"})
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public ExecutorService ix(Object... objArr) {
            return new k((int) (st.st * 0.5d), Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new m("xecutorUtil$2"));
        }
    };
    public static final st.AbstractC0313st<Handler> k = new st.AbstractC0313st<Handler>() { // from class: com.byazt.tyi.st.3
        @Override // com.byazt.xv.st.AbstractC0313st
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Handler ix(Object... objArr) {
            return new Handler(t.dm());
        }
    };

    private static ExecutorService k() {
        return l.l(new Object[0]);
    }

    private static Executor l() {
        return ix.l(new Object[0]);
    }

    public static Handler st() {
        return k.l(new Object[0]);
    }

    public static void st(Runnable runnable) {
        l().execute(runnable);
    }

    public static <T> Future<T> st(Callable<T> callable) {
        return k().submit(callable);
    }
}
