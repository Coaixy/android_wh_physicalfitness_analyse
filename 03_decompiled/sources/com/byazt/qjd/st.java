package com.byazt.qjd;

import android.text.TextUtils;
import com.byazt.fcy.mi;
import com.byazt.np.m;
import com.byazt.ys.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 1230, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public List<Integer> v;
    public AtomicInteger l = new AtomicInteger(-1);
    public AtomicBoolean k = new AtomicBoolean();
    public final Map<Integer, Boolean> st = new HashMap();
    public final Map<Integer, Boolean> ix = new HashMap();
    public final Map<Integer, AtomicInteger> eb = new HashMap();
    public final AtomicInteger re = new AtomicInteger();
    public final AtomicInteger mi = new AtomicInteger();
    public final AtomicInteger dm = new AtomicInteger();
    public final List<String> lg = new CopyOnWriteArrayList();
    public final AtomicInteger m = new AtomicInteger(-1000);

    public synchronized boolean dm() {
        return this.re.get() == 0;
    }

    public synchronized boolean eb(int i) {
        Boolean bool = this.ix.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public synchronized int ix() {
        return this.l.get();
    }

    public synchronized void k(int i) {
        this.ix.put(Integer.valueOf(i), Boolean.TRUE);
    }

    public synchronized boolean l() {
        return ix() > 0;
    }

    public synchronized boolean lg() {
        return this.mi.get() == 0;
    }

    public synchronized boolean m() {
        return this.dm.get() == 0;
    }

    public synchronized boolean mi() {
        AtomicInteger atomicInteger = this.eb.get(0);
        if (atomicInteger == null) {
            return false;
        }
        return atomicInteger.get() == 0;
    }

    public synchronized boolean re() {
        AtomicInteger atomicInteger = this.eb.get(-100);
        if (atomicInteger == null) {
            return false;
        }
        return atomicInteger.get() == 0;
    }

    public synchronized void sl() {
        this.l.set(-1);
        this.k.set(false);
        this.st.clear();
        this.ix.clear();
        this.eb.clear();
        this.re.set(0);
        this.lg.clear();
        this.m.set(-1000);
    }

    public List<Integer> st() {
        return this.v;
    }

    public synchronized int v() {
        return this.m.get();
    }

    public synchronized void dm(int i) {
        this.mi.set(i);
    }

    public synchronized void ix(int i) {
        try {
            if (this.m.get() < i) {
                this.m.set(i);
            }
            this.st.put(Integer.valueOf(i), Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean l(int i) {
        Boolean bool = this.st.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public synchronized void lg(int i) {
        this.dm.set(i);
    }

    public void st(List<Integer> list) {
        this.v = list;
    }

    public synchronized void k() {
        this.k.set(true);
    }

    public synchronized void st(int i) {
        this.l.set(i);
    }

    public synchronized boolean eb() {
        return this.k.get();
    }

    public synchronized void st(int i, int i2) {
        this.eb.put(Integer.valueOf(i), new AtomicInteger(i2));
    }

    public synchronized void mi(int i) {
        this.re.set(i);
    }

    public synchronized int re(int i) {
        AtomicInteger atomicInteger = this.eb.get(Integer.valueOf(i));
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    public synchronized void st(int i, String str) {
        try {
            AtomicInteger atomicInteger = this.eb.get(Integer.valueOf(i));
            if (atomicInteger != null && atomicInteger.get() != 0) {
                atomicInteger.decrementAndGet();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.lg.add(str);
            if (i < -100 && this.mi.get() != 0) {
                this.mi.decrementAndGet();
            }
            if (i > 0 && this.dm.get() != 0) {
                this.dm.decrementAndGet();
            }
            if (this.re.get() != 0) {
                this.re.decrementAndGet();
            } else {
                com.byazt.orw.ix.k("TTMediationSDK", "decrementTotalWaterFall--waterfall数量减少一个 ---不用再减了不然就变成-1了");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void st(List<m> list, List<m> list2, List<m> list3) {
        int i;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    List<m> ix = mi.ix(list);
                    int i2 = 0;
                    if (z.st(ix)) {
                        i = 0;
                    } else {
                        i = ix.size();
                        for (m mVar : ix) {
                            Iterator<String> it = this.lg.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String next = it.next();
                                    if (!TextUtils.isEmpty(next) && mVar != null && next.equals(mVar.f())) {
                                        i--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (i < 0) {
                        i = 0;
                    }
                    this.dm.set(i);
                    int size = list.size();
                    if (list2 != null) {
                        size += list2.size();
                    }
                    if (list3 != null) {
                        size += list3.size();
                    }
                    for (m mVar2 : list) {
                        Iterator<String> it2 = this.lg.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String next2 = it2.next();
                                if (!TextUtils.isEmpty(next2) && mVar2 != null && next2.equals(mVar2.f())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                    if (!z.st(list2)) {
                        for (m mVar3 : list2) {
                            Iterator<String> it3 = this.lg.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String next3 = it3.next();
                                    if (!TextUtils.isEmpty(next3) && mVar3 != null && next3.equals(mVar3.f())) {
                                        size--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (!z.st(list3)) {
                        for (m mVar4 : list3) {
                            Iterator<String> it4 = this.lg.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    String next4 = it4.next();
                                    if (!TextUtils.isEmpty(next4) && mVar4 != null && next4.equals(mVar4.f())) {
                                        size--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (size >= 0) {
                        i2 = size;
                    }
                    this.re.set(i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
