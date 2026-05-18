package com.byazt.bs;

import android.os.Looper;
import android.os.Message;
import com.byazt.hd.ab;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 716, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements ab.st {
    public st ix;
    public AtomicBoolean l = new AtomicBoolean(true);
    public final ab st = new ab(Looper.getMainLooper(), this);
    public int k = 5;
    public int eb = 1;

    public interface st {
        void st();

        void st(int i);
    }

    private void eb() {
        try {
            this.st.sendEmptyMessage(1);
        } catch (Throwable unused) {
        }
    }

    private void k() {
        try {
            this.st.removeMessages(1);
        } catch (Throwable unused) {
        }
    }

    private void l() {
        this.st.removeMessages(1);
        this.eb = 1;
    }

    private void re() {
        try {
            int i = this.eb;
            if (i >= this.k + 1) {
                st stVar = this.ix;
                if (stVar != null) {
                    stVar.st();
                    return;
                }
                return;
            }
            int i2 = i + 1;
            this.eb = i2;
            st stVar2 = this.ix;
            if (stVar2 != null) {
                stVar2.st(i2);
            }
            this.st.sendEmptyMessageDelayed(1, 1000L);
        } catch (Exception unused) {
        }
    }

    public void ix() {
        l();
        this.st.sendEmptyMessage(1);
    }

    public void st() {
        l();
    }

    public void st(boolean z) {
        this.l.set(z);
        if (this.l.get()) {
            eb();
        } else {
            k();
        }
    }

    public void st(st stVar) {
        this.ix = stVar;
    }

    public void st(int i) {
        this.k = i;
        l();
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 1) {
            re();
        }
    }
}
