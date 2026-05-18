package com.byazt.ub;

import android.os.SystemClock;
import com.byazt.hd.ax;
import com.byazt.ku.dm;
import com.byazt.ku.re;
import com.byazt.ud.eb;
import com.byazt.xe.m;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1404, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Thread.UncaughtExceptionHandler {
    public static st st;
    public Thread.UncaughtExceptionHandler ix;
    public ix k;
    public HashSet<Thread.UncaughtExceptionHandler> l = new HashSet<>();
    public long eb = -1;
    public volatile boolean re = true;

    private st() {
        l();
    }

    public static void ix() {
        try {
            st stVar = st;
            if (stVar == null) {
                m.st("CrashCatchDispatcher id not init.");
                return;
            }
            stVar.re = false;
            ix ixVar = st.k;
            st = new st();
            if (ixVar == null) {
                ixVar = new l(dm.k());
            }
            st.st(ixVar);
        } catch (Throwable th) {
            m.st("CrashCatchDispatcher reRegister", th);
        }
    }

    private void l() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (this.ix == null) {
                this.ix = defaultUncaughtExceptionHandler;
            } else {
                this.l.add(defaultUncaughtExceptionHandler);
            }
        }
    }

    public static st st() {
        if (st == null) {
            st = new st();
        }
        return st;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ix ixVar;
        if (SystemClock.uptimeMillis() - this.eb < SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.eb = SystemClock.uptimeMillis();
            if (!this.re) {
                m.st("This CrashCatchDispatcher is disable");
                return;
            }
            boolean st2 = st(thread, th);
            if (st2) {
                com.byazt.ku.l lVar = com.byazt.ku.l.JAVA;
                ix(thread, th);
                if (st2 && (ixVar = this.k) != null && ixVar.st(th)) {
                    this.k.st(currentTimeMillis, thread, th);
                    ax.st("crash_dispatcher", "end dispose ".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            try {
                m.st(th2);
            } finally {
                l(thread, th);
            }
        }
    }

    public void st(ix ixVar) {
        this.k = ixVar;
    }

    private boolean st(Thread thread, Throwable th) {
        re k = dm.ix().k();
        if (k != null) {
            try {
                if (!k.st(th, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    private void l(Thread thread, Throwable th) {
        try {
            Iterator<Thread.UncaughtExceptionHandler> it = this.l.iterator();
            while (it.hasNext()) {
                try {
                    it.next().uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            this.ix.uncaughtException(thread, th);
        } catch (Throwable unused2) {
        }
    }

    public static void st(final String str) {
        if (str == null) {
            return;
        }
        com.byazt.el.st.st().st(new com.byazt.el.l() { // from class: com.byazt.ub.st.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.byazt.ja.st stVar = new com.byazt.ja.st();
                    stVar.st("data", str);
                    stVar.st("userdefine", (Object) 1);
                    com.byazt.ja.st st2 = eb.st().st(com.byazt.ku.l.CUSTOM_JAVA, stVar);
                    if (st2 != null) {
                        com.byazt.yz.st.st().l(st2.st());
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void ix(Thread thread, Throwable th) {
        List<Object> ix = dm.ix().ix();
        com.byazt.ku.l lVar = com.byazt.ku.l.JAVA;
        Iterator<Object> it = ix.iterator();
        while (it.hasNext()) {
            it.next();
            try {
                com.byazt.xe.ax.st(th);
            } catch (Throwable th2) {
                m.ix(th2);
            }
        }
    }
}
