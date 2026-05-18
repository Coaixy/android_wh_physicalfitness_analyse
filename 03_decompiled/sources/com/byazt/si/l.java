package com.byazt.si;

import com.byazt.bk.mi;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 468, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements mi {
    public static final ArrayList<String> eb;
    public long dm;
    public final long ix;
    public List<com.byazt.yon.l> l;
    public boolean lg;
    public boolean m;
    public int mi;
    public final String st;
    public mi v;
    public Map<String, String> re = null;
    public final Object k = new Object();

    static {
        ArrayList<String> arrayList = new ArrayList<>(6);
        eb = arrayList;
        arrayList.add("Content-Length");
        arrayList.add(HttpHeaders.CONTENT_RANGE);
        arrayList.add(HttpHeaders.TRANSFER_ENCODING);
        arrayList.add(HttpHeaders.ACCEPT_RANGES);
        arrayList.add("Etag");
        arrayList.add("Content-Disposition");
    }

    public l(String str, List<com.byazt.yon.l> list, long j) {
        this.st = str;
        this.l = list;
        this.ix = j;
    }

    public List<com.byazt.yon.l> dm() {
        return this.l;
    }

    public boolean eb() {
        return this.lg;
    }

    @Override // com.byazt.bk.mi
    public int ix() throws IOException {
        return this.mi;
    }

    public void k() throws InterruptedException {
        synchronized (this.k) {
            try {
                if (this.m && this.re == null) {
                    this.k.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.bk.mi
    public void l() {
        mi miVar = this.v;
        if (miVar != null) {
            miVar.l();
        }
    }

    public Map<String, String> lg() {
        return this.re;
    }

    public boolean mi() {
        return this.m;
    }

    public boolean re() {
        return System.currentTimeMillis() - this.dm < ix.ix;
    }

    public boolean st(int i) {
        return i >= 200 && i < 300;
    }

    public void st() throws Exception {
        if (this.re != null) {
            return;
        }
        try {
            this.m = true;
            this.v = com.byazt.juy.l.st(this.st, this.l);
            synchronized (this.k) {
                try {
                    if (this.v != null) {
                        HashMap hashMap = new HashMap();
                        this.re = hashMap;
                        st(this.v, hashMap);
                        this.mi = this.v.ix();
                        this.dm = System.currentTimeMillis();
                        this.lg = st(this.mi);
                    }
                    this.m = false;
                    this.k.notifyAll();
                } finally {
                }
            }
        } catch (Throwable th) {
            synchronized (this.k) {
                try {
                    if (this.v != null) {
                        HashMap hashMap2 = new HashMap();
                        this.re = hashMap2;
                        st(this.v, hashMap2);
                        this.mi = this.v.ix();
                        this.dm = System.currentTimeMillis();
                        this.lg = st(this.mi);
                    }
                    this.m = false;
                    this.k.notifyAll();
                    throw th;
                } finally {
                }
            }
        }
    }

    private void st(mi miVar, Map<String, String> map) {
        if (miVar == null || map == null) {
            return;
        }
        Iterator<String> it = eb.iterator();
        while (it.hasNext()) {
            String next = it.next();
            map.put(next, miVar.st(next));
        }
    }

    @Override // com.byazt.bk.mi
    public String st(String str) {
        Map<String, String> map = this.re;
        if (map != null) {
            return map.get(str);
        }
        mi miVar = this.v;
        if (miVar != null) {
            return miVar.st(str);
        }
        return null;
    }
}
