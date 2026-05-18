package com.byazt.j;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import android.util.SparseArray;
import com.byazt.xe.m;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 172, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements Handler.Callback {
    public static eb ix;
    public static final Printer m = new Printer() { // from class: com.byazt.j.eb.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.startsWith(">>>>> Dispatching")) {
                eb.st().st(str);
            } else if (str.startsWith("<<<<< Finished")) {
                eb.st().ix(str);
            }
            if (eb.st == null || eb.st == eb.m) {
                return;
            }
            eb.st.println(str);
        }
    };
    public static Printer st;
    public long eb;
    public long re;
    public boolean sl;
    public int k = 0;
    public final SparseArray<List<Runnable>> mi = new SparseArray<>();
    public final List<Printer> dm = new LinkedList();
    public final List<Printer> lg = new LinkedList();
    public boolean v = false;
    public Handler l = new Handler(mi.st().getLooper(), this);

    private eb() {
        ix();
    }

    private Printer eb() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception e) {
            m.ix(e);
            return null;
        }
    }

    public static eb st() {
        if (ix == null) {
            synchronized (eb.class) {
                try {
                    if (ix == null) {
                        ix = new eb();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.l.hasMessages(0)) {
            return true;
        }
        int i = message.what;
        if (i == 0) {
            this.k = 0;
            if (this.mi.size() != 0 && this.mi.keyAt(0) == 0) {
                st(this.mi.valueAt(0));
                this.k++;
            }
        } else {
            if (i == 1) {
                this.l.removeMessages(2);
                if (this.mi.size() != 0) {
                    SparseArray<List<Runnable>> sparseArray = this.mi;
                    if (sparseArray.keyAt(sparseArray.size() - 1) == 0) {
                        st(this.mi.get(Integer.MAX_VALUE));
                    }
                }
                return true;
            }
            if (i == 2) {
                st(this.mi.valueAt(this.k));
                this.k++;
            }
        }
        if (this.k >= this.mi.size()) {
            return true;
        }
        long keyAt = this.mi.keyAt(this.k);
        if (keyAt != 2147483647L) {
            this.l.sendEmptyMessageAtTime(2, this.eb + keyAt);
        }
        return true;
    }

    public void ix() {
        if (this.v) {
            return;
        }
        this.v = true;
        Printer eb = eb();
        st = eb;
        Printer printer = m;
        if (eb == printer) {
            st = null;
        }
        Looper.getMainLooper().setMessageLogging(printer);
    }

    public void ix(String str) {
        this.re = SystemClock.uptimeMillis();
        try {
            this.l.removeMessages(2);
            st(this.lg, str);
            this.l.sendEmptyMessage(1);
        } catch (Exception e) {
            m.ix(e);
        }
    }

    public void st(long j, Runnable runnable) {
        st(j, runnable, 1, 0L);
    }

    public void st(long j, Runnable runnable, int i, long j2) {
        if (j < 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) j;
            List<Runnable> list = this.mi.get(i3);
            if (list == null) {
                synchronized (this.mi) {
                    try {
                        list = this.mi.get(i3);
                        if (list == null) {
                            list = new LinkedList<>();
                            this.mi.put(i3, list);
                        }
                    } finally {
                    }
                }
            }
            list.add(runnable);
            j += j2;
        }
    }

    public void st(String str) {
        if (!this.sl) {
            re.st(32L);
            this.sl = true;
        }
        this.eb = SystemClock.uptimeMillis();
        try {
            st(this.dm, str);
            this.l.sendEmptyMessage(0);
        } catch (Exception e) {
            m.st(e);
        }
    }

    private static void st(List<? extends Runnable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<? extends Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        } catch (Exception e) {
            m.st(e);
        }
    }

    private synchronized void st(List<? extends Printer> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<? extends Printer> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().println(str);
                    }
                } catch (Exception e) {
                    m.st(e);
                }
            }
        }
    }
}
