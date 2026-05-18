package com.byazt.kwm;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1858, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class lg {
    public JSONObject dm;
    public volatile long eb;
    public int ix;
    public final AtomicLong k;
    public final long l;
    public int mi;
    public long re;
    public volatile t st;

    public lg(long j, long j2) {
        AtomicLong atomicLong = new AtomicLong();
        this.k = atomicLong;
        this.ix = 0;
        this.l = j;
        atomicLong.set(j);
        this.eb = j;
        if (j2 >= j) {
            this.re = j2;
        } else {
            this.re = -1L;
        }
    }

    public void dm() {
        this.ix++;
    }

    public long eb() {
        t tVar = this.st;
        if (tVar != null) {
            long k = tVar.k();
            if (k > this.eb) {
                return k;
            }
        }
        return this.eb;
    }

    public long ix() {
        long j = this.re;
        if (j >= this.l) {
            return (j - eb()) + 1;
        }
        return -1L;
    }

    public long k() {
        long j = this.k.get();
        long j2 = this.re;
        if (j2 > 0) {
            long j3 = j2 + 1;
            if (j > j3) {
                return j3;
            }
        }
        return j;
    }

    public long l() {
        return this.l;
    }

    public void lg() {
        this.ix--;
    }

    public int m() {
        return this.ix;
    }

    public int mi() {
        return this.mi;
    }

    public long re() {
        return this.re;
    }

    public long st() {
        return this.k.get() - this.l;
    }

    public String toString() {
        return "Segment{startOffset=" + this.l + ",\t currentOffset=" + this.k + ",\t currentOffsetRead=" + eb() + ",\t endOffset=" + this.re + '}';
    }

    public JSONObject v() throws JSONException {
        JSONObject jSONObject = this.dm;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            this.dm = jSONObject;
        }
        jSONObject.put("st", l());
        jSONObject.put("cu", k());
        jSONObject.put("en", re());
        return jSONObject;
    }

    public void l(long j) {
        if (j >= this.l) {
            this.re = j;
            return;
        }
        com.byazt.hd.ax.ix("Segment", "setEndOffset: endOffset = " + j + ", segment = " + this);
        if (j == -1) {
            this.re = j;
        }
    }

    public void st(long j) {
        long j2 = this.l;
        if (j < j2) {
            j = j2;
        }
        long j3 = this.re;
        if (j3 > 0) {
            long j4 = j3 + 1;
            if (j > j4) {
                j = j4;
            }
        }
        this.k.set(j);
    }

    public void ix(long j) {
        this.k.addAndGet(j);
    }

    public void k(long j) {
        if (j >= this.k.get()) {
            this.eb = j;
        }
    }

    public void ix(int i) {
        this.ix = i;
    }

    public void st(int i) {
        this.mi = i;
    }

    public static String st(List<lg> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Collections.sort(list, new Comparator<lg>() { // from class: com.byazt.kwm.lg.1
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(lg lgVar, lg lgVar2) {
                return (int) (lgVar.l() - lgVar2.l());
            }
        });
        StringBuilder sb = new StringBuilder();
        Iterator<lg> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\r\n");
        }
        return sb.toString();
    }

    public lg(lg lgVar) {
        AtomicLong atomicLong = new AtomicLong();
        this.k = atomicLong;
        this.ix = 0;
        this.l = lgVar.l;
        this.re = lgVar.re;
        atomicLong.set(lgVar.k.get());
        this.eb = atomicLong.get();
        this.mi = lgVar.mi;
    }

    public lg(JSONObject jSONObject) {
        this.k = new AtomicLong();
        this.ix = 0;
        this.l = jSONObject.optLong("st");
        l(jSONObject.optLong("en"));
        st(jSONObject.optLong("cu"));
        k(k());
    }
}
