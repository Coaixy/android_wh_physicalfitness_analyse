package com.byazt.tg;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.gi;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.igexin.sdk.PushConsts;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 149, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public int ix;
    public final gi.st k;
    public final AtomicBoolean l;
    public final Queue<ix> st;

    public interface ix {
        void st() throws Exception;
    }

    @com.byazt.od.st(st = {0, 1, 149, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static final l st = new l();
    }

    private l() {
        this.st = new ConcurrentLinkedQueue();
        this.l = new AtomicBoolean(false);
        gi.st stVar = new gi.st() { // from class: com.byazt.tg.l.1
            @Override // com.byazt.hd.gi.st
            public void st(Context context, Intent intent, boolean z, int i) {
                if (PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(intent.getAction())) {
                    if (dm.iy().wy()) {
                        l.this.st(this);
                        return;
                    }
                    if (l.this.ix == 0 && i != 0) {
                        l.this.st.size();
                        l.this.ix();
                    }
                    l.this.ix = i;
                }
            }
        };
        this.k = stVar;
        gi.st(stVar, jf.getContext());
        this.ix = e.l(jf.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        while (!this.st.isEmpty()) {
            ix poll = this.st.poll();
            if (poll != null) {
                ix(poll);
            }
        }
    }

    public static l st() {
        return st.st;
    }

    private void ix(final ix ixVar) {
        mi.ix(new lg("pl download retry") { // from class: com.byazt.tg.l.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ixVar.st();
                } catch (Exception e) {
                    l.this.st(ixVar, e);
                }
            }
        });
    }

    public void st(ix ixVar) {
        if (dm.iy().wy()) {
            st(this.k);
        } else {
            if (this.l.get()) {
                ax.ix("NetWorkRetryManager", "Manager is destroyed, task rejected");
                return;
            }
            this.ix = 0;
            this.st.offer(ixVar);
            this.st.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ix ixVar, Exception exc) {
        ax.ix("NetWorkRetryManager", Log.getStackTraceString(exc));
    }

    public void st(gi.st stVar) {
        this.l.set(true);
        gi.st(stVar);
        this.st.clear();
    }
}
