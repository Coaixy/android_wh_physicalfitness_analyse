package com.byazt.yw;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.byazt.aa.Collector;
import com.byazt.gk.dm;
import com.byazt.gk.lg;
import com.byazt.oeb.m;
import com.byazt.oeb.sl;
import com.byazt.oeb.t;
import com.byazt.oeb.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 1598, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements Handler.Callback, Comparator<com.byazt.oyg.st> {
    public static k ix;
    public static long t;
    public Handler dm;
    public final ArrayList<com.byazt.oyg.st> eb = new ArrayList<>(32);
    public dm k;
    public st l;
    public mi lg;
    public v m;
    public lg mi;
    public com.byazt.oyg.ix re;
    public re sl;
    public Application st;
    public Handler v;

    private k() {
    }

    public static k eb() {
        if (ix == null) {
            synchronized (k.class) {
                try {
                    if (ix == null) {
                        ix = new k();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private void lg() {
        if (this.k.i()) {
            if (this.l == null) {
                st stVar = new st(this);
                this.l = stVar;
                this.dm.obtainMessage(6, stVar).sendToTarget();
                return;
            }
            return;
        }
        st stVar2 = this.l;
        if (stVar2 != null) {
            stVar2.eb();
            this.l = null;
        }
    }

    private void m() {
        if (m.ix) {
            m.st("packAndSend once, " + this.lg.st() + ", hadUI:" + this.lg.ix(), null);
        }
        re reVar = this.sl;
        if (reVar != null) {
            reVar.dm();
        }
        if (this.dm != null) {
            this.sl.st(t.st());
            this.dm.sendMessage(this.v.obtainMessage(6, this.sl));
        }
    }

    public static void st() {
        if (ix != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - t) > 10000) {
                t = currentTimeMillis;
                ix.st((String[]) null, true);
            }
        }
    }

    public void dm() {
        Handler handler = this.v;
        if (handler == null || handler.hasMessages(89)) {
            return;
        }
        this.v.sendEmptyMessage(89);
    }

    public Context getContext() {
        return this.st;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 1) {
                m.st = this.k.p();
                if (!this.mi.re()) {
                    this.v.removeMessages(1);
                    this.v.sendEmptyMessageDelayed(1, 1000L);
                } else if (this.k.f()) {
                    Looper ix2 = t.ix(this.k);
                    if (ix2 == null) {
                        HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                        handlerThread.start();
                        ix2 = handlerThread.getLooper();
                    }
                    Handler handler = new Handler(ix2, this);
                    this.dm = handler;
                    handler.sendEmptyMessage(2);
                    if (this.eb.size() > 0) {
                        this.v.removeMessages(4);
                        this.v.sendEmptyMessageDelayed(4, 1000L);
                    }
                    m.k("net|worker start", null);
                }
                com.byazt.gk.ix.st();
            } else if (i == 2) {
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(new eb(this));
                arrayList.add(new l(this));
                re reVar = new re(this);
                this.sl = reVar;
                arrayList.add(reVar);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ix ixVar = (ix) it.next();
                    if (ixVar instanceof re) {
                        this.sl.st(t.st());
                    }
                    long mi = ixVar.mi();
                    if (mi < 864000000) {
                        this.dm.sendMessageDelayed(this.v.obtainMessage(6, ixVar), mi);
                    }
                }
                this.sl.st(true);
                lg();
            } else if (i == 4) {
                st((String[]) null, false);
            } else if (i == 5) {
                st((String[]) message.obj, false);
            } else if (i == 6) {
                ix ixVar2 = (ix) message.obj;
                if (!ixVar2.re()) {
                    long mi2 = ixVar2.mi();
                    if (mi2 < 864000000) {
                        this.dm.sendMessageDelayed(this.v.obtainMessage(6, ixVar2), mi2);
                    }
                    lg();
                }
                this.sl.st(true);
            } else if (i == 7) {
                synchronized (this.eb) {
                    this.eb.add(mi.eb());
                }
                st((String[]) null, false);
            } else if (i != 89) {
                m.ix((Throwable) null);
            } else {
                lg lgVar = this.mi;
                if (lgVar != null) {
                    lgVar.eb();
                }
            }
        } catch (Throwable th) {
            m.st("engine:" + th.getMessage());
        }
        return true;
    }

    public com.byazt.oyg.ix ix() {
        return this.re;
    }

    public lg k() {
        return this.mi;
    }

    public dm l() {
        return this.k;
    }

    public v mi() {
        if (this.m == null) {
            v v = this.k.oj().v();
            this.m = v;
            if (v == null) {
                this.m = sl.st(0);
            }
        }
        return this.m;
    }

    public mi re() {
        return this.lg;
    }

    public void st(Application application, dm dmVar, lg lgVar, com.byazt.aa.st stVar) {
        this.st = application;
        this.re = new com.byazt.oyg.ix(this);
        this.k = dmVar;
        this.mi = lgVar;
        this.lg = new mi(this.mi, this.k);
        this.st.registerActivityLifecycleCallbacks(stVar);
        Looper st = t.st(dmVar);
        if (st == null) {
            HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
            handlerThread.start();
            st = handlerThread.getLooper();
        }
        Handler handler = new Handler(st, this);
        this.v = handler;
        handler.sendEmptyMessage(1);
        com.byazt.oeb.mi.st(dmVar.lg() != 0);
    }

    private void st(String[] strArr, boolean z) {
        ArrayList<com.byazt.oyg.st> arrayList;
        synchronized (this.eb) {
            arrayList = (ArrayList) this.eb.clone();
            this.eb.clear();
        }
        int i = 0;
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                arrayList.add(com.byazt.oyg.st.st(str));
            }
        }
        boolean st = this.k.st(arrayList);
        if (arrayList.size() > 0) {
            if (this.k.f()) {
                if (!st && arrayList.size() <= 100) {
                    synchronized (this.eb) {
                        this.eb.addAll(arrayList);
                    }
                    return;
                }
                Collections.sort(arrayList, this);
                ArrayList<com.byazt.oyg.st> arrayList2 = new ArrayList<>(arrayList.size());
                Iterator<com.byazt.oyg.st> it = arrayList.iterator();
                boolean z2 = false;
                boolean z3 = false;
                while (it.hasNext()) {
                    com.byazt.oyg.st next = it.next();
                    z2 |= this.lg.st(next, arrayList2);
                    if (next instanceof com.byazt.oyg.dm) {
                        z3 = mi.st(next);
                        i = 1;
                    }
                }
                this.re.st(arrayList2);
                if (i != 0) {
                    if (z3) {
                        this.v.removeMessages(7);
                    } else if (!t.ix() && t.st()) {
                        this.v.sendEmptyMessageDelayed(7, this.k.x());
                    }
                }
                if (z2 || z) {
                    m();
                    return;
                }
                return;
            }
            Intent intent = new Intent(this.st, (Class<?>) Collector.class);
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            int i2 = 0;
            while (i < size) {
                String jSONObject = arrayList.get(i).eb().toString();
                strArr2[i] = jSONObject;
                i2 += jSONObject.length();
                i++;
            }
            if (i2 >= 307200) {
                m.ix((Throwable) null);
            }
            intent.putExtra("EMBED_K_DATA", strArr2);
            try {
                this.st.sendBroadcast(intent);
            } catch (Exception e) {
                m.ix(e);
            }
        }
    }

    public static void st(com.byazt.oyg.st stVar) {
        int size;
        Handler handler;
        k kVar = ix;
        if (kVar == null) {
            m.ix("Init comes First!", null);
            com.byazt.gk.ix.st(stVar);
            return;
        }
        if (stVar.ix == 0) {
            m.ix((Throwable) null);
        }
        synchronized (kVar.eb) {
            size = kVar.eb.size();
            kVar.eb.add(stVar);
        }
        if (size % 10 != 0 || (handler = kVar.v) == null) {
            return;
        }
        handler.removeMessages(4);
        kVar.v.sendEmptyMessageDelayed(4, size == 0 ? 500L : 250L);
    }

    public static void st(String[] strArr) {
        k kVar = ix;
        if (kVar == null) {
            m.ix(new RuntimeException("Init comes First!"));
            return;
        }
        Handler handler = kVar.v;
        if (handler != null) {
            handler.removeMessages(4);
            kVar.v.obtainMessage(5, strArr).sendToTarget();
        }
    }

    @Override // java.util.Comparator
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compare(com.byazt.oyg.st stVar, com.byazt.oyg.st stVar2) {
        long j = stVar.ix - stVar2.ix;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }
}
