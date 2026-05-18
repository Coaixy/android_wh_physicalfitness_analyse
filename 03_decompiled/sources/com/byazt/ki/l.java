package com.byazt.ki;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;

@com.byazt.od.st(st = {0, 1, 1705, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l<K, V> {
    public int dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public int mi;
    public int re;
    public final LinkedHashMap<K, SoftReference<V>> st;

    public l(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.l = i;
        this.st = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int l(K k, V v) {
        int ix = ix(k, v);
        if (ix >= 0) {
            return ix;
        }
        throw new IllegalStateException("Negative size: " + k + ContainerUtils.KEY_VALUE_DELIMITER + v);
    }

    public int ix(K k, V v) {
        return 1;
    }

    public final V st(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.st.get(k);
                if (softReference != null) {
                    v = softReference.get();
                    if (v != null) {
                        this.mi++;
                        return v;
                    }
                    this.st.remove(k);
                } else {
                    v = null;
                }
                this.dm++;
                V ix = ix(k);
                if (ix == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.eb++;
                        SoftReference<V> put = this.st.put(k, new SoftReference<>(ix));
                        if (put != null) {
                            v = put.get();
                        }
                        if (v != null) {
                            this.st.put(k, put);
                        } else {
                            this.ix += l(k, ix);
                        }
                    } finally {
                    }
                }
                if (v != null) {
                    return v;
                }
                st(this.l);
                return ix;
            } finally {
            }
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.mi;
            i2 = this.dm + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.l), Integer.valueOf(this.mi), Integer.valueOf(this.dm), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V ix(K k) {
        return null;
    }

    public final V st(K k, V v) {
        V v2;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.k++;
                    this.ix += l(k, v);
                    SoftReference<V> put = this.st.put(k, new SoftReference<>(v));
                    if (put != null) {
                        v2 = put.get();
                        if (v2 != null) {
                            this.ix -= l(k, v2);
                        }
                    } else {
                        v2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            st(this.l);
            return v2;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        com.byazt.hd.ax.k("LruCache", "oom maybe occured, clear cache. size= " + r3.ix + ", maxSize: " + r4);
        r3.ix = 0;
        r3.st.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L54
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.st     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            goto L54
        L12:
            r4 = move-exception
            goto L7b
        L14:
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 > r4) goto L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L1a:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.st     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L2e:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.st     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ix     // Catch: java.lang.Throwable -> L12
            int r0 = r3.l(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.ix = r2     // Catch: java.lang.Throwable -> L12
        L4c:
            int r0 = r3.re     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.re = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L54:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ix     // Catch: java.lang.Throwable -> L12
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            r1.append(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L12
            com.byazt.hd.ax.k(r0, r4)     // Catch: java.lang.Throwable -> L12
            r4 = 0
            r3.ix = r4     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.st     // Catch: java.lang.Throwable -> L12
            r4.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L7b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ki.l.st(int):void");
    }

    public final void st() {
        st(-1);
    }
}
