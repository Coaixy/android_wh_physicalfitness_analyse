package com.byazt.ya;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

@com.byazt.od.st(st = {0, 1, 50, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t<T> {
    public static Executor st = com.byazt.id.l.ix(new com.byazt.id.m("ie/LottieTask"));
    public volatile sl<T> eb;
    public final Set<m<T>> ix;
    public final Handler k;
    public final Set<m<Throwable>> l;

    @com.byazt.od.st(st = {0, 1, 50, 1038})
    public class st extends FutureTask<sl<T>> {
        public st(Callable<sl<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                t.this.setResult(get());
            } catch (InterruptedException | ExecutionException e) {
                t.this.setResult(new sl(e));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public t(Callable<sl<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(sl<T> slVar) {
        if (this.eb != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.eb = slVar;
        st();
    }

    public synchronized t<T> ix(m<T> mVar) {
        this.ix.remove(mVar);
        return this;
    }

    public synchronized t<T> k(m<Throwable> mVar) {
        this.l.remove(mVar);
        return this;
    }

    public synchronized t<T> l(m<Throwable> mVar) {
        try {
            sl<T> slVar = this.eb;
            if (slVar != null && slVar.ix() != null) {
                mVar.st(slVar.ix());
            }
            this.l.add(mVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public t(Callable<sl<T>> callable, boolean z) {
        this.ix = new LinkedHashSet(1);
        this.l = new LinkedHashSet(1);
        this.k = new Handler(Looper.getMainLooper());
        this.eb = null;
        if (!z) {
            st.execute(new st(callable));
            return;
        }
        try {
            setResult(callable.call());
        } catch (Throwable th) {
            setResult(new sl<>(th));
        }
    }

    public synchronized t<T> st(m<T> mVar) {
        try {
            sl<T> slVar = this.eb;
            if (slVar != null && slVar.st() != null) {
                mVar.st(slVar.st());
            }
            this.ix.add(mVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void st() {
        this.k.post(new Runnable() { // from class: com.byazt.ya.t.1
            @Override // java.lang.Runnable
            public void run() {
                sl slVar = t.this.eb;
                if (slVar == null) {
                    return;
                }
                if (slVar.st() != null) {
                    t.this.st((t) slVar.st());
                } else {
                    t.this.st(slVar.ix());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(T t) {
        Iterator it = new ArrayList(this.ix).iterator();
        while (it.hasNext()) {
            ((m) it.next()).st(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(Throwable th) {
        ArrayList arrayList = new ArrayList(this.l);
        if (arrayList.isEmpty()) {
            com.byazt.fn.eb.st("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).st(th);
        }
    }
}
