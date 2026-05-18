package com.byazt.el;

import android.text.TextUtils;
import com.byazt.el.ix;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 1687, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements ThreadFactory {
    public static final AtomicInteger st = new AtomicInteger(1);
    public final ix.st eb;
    public final ThreadGroup ix;
    public final String k;
    public final AtomicInteger l = new AtomicInteger(1);

    public k(ix.st stVar, String str) {
        this.eb = stVar;
        SecurityManager securityManager = System.getSecurityManager();
        this.ix = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        if (TextUtils.isEmpty(str)) {
            this.k = "ttdefault-" + st.getAndIncrement() + "-thread-";
            return;
        }
        this.k = str + st.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        com.byazt.yo.l lVar = new com.byazt.yo.l(this.ix, runnable, this.k + this.l.getAndIncrement(), 0L);
        if (lVar.isDaemon()) {
            lVar.setDaemon(false);
        }
        ix.st stVar = this.eb;
        if (stVar != null && stVar.st() == ix.st.LOW.st()) {
            lVar.setPriority(1);
        } else if (lVar.getPriority() != 5) {
            lVar.setPriority(3);
        } else {
            lVar.setPriority(5);
        }
        return lVar;
    }
}
