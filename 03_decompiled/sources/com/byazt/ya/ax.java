package com.byazt.ya;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.LinkedHashMap;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 50, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax<K, V> {
    public int dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public int mi;
    public int re;
    public final LinkedHashMap<K, V> st;

    public ax(int i) {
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

    public void st(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this) {
            this.l = i;
        }
        ix(i);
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
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.l), Integer.valueOf(this.mi), Integer.valueOf(this.dm), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V ix(K k) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006f, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L51
            java.util.LinkedHashMap<K, V> r0 = r3.st     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L51
            goto L14
        L12:
            r4 = move-exception
            goto L70
        L14:
            int r0 = r3.ix     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L4f
            java.util.LinkedHashMap<K, V> r0 = r3.st     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L4f
        L21:
            java.util.LinkedHashMap<K, V> r0 = r3.st     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r3.st     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ix     // Catch: java.lang.Throwable -> L12
            int r0 = r3.l(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.ix = r2     // Catch: java.lang.Throwable -> L12
            int r0 = r3.re     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.re = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L4f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L51:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L70:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ya.ax.ix(int):void");
    }

    public final V st(K k) {
        V put;
        if (k != null) {
            synchronized (this) {
                try {
                    V v = this.st.get(k);
                    if (v != null) {
                        this.mi++;
                        return v;
                    }
                    this.dm++;
                    V ix = ix((ax<K, V>) k);
                    if (ix == null) {
                        return null;
                    }
                    synchronized (this) {
                        try {
                            this.eb++;
                            put = this.st.put(k, ix);
                            if (put != null) {
                                this.st.put(k, put);
                            } else {
                                this.ix += l(k, ix);
                            }
                        } finally {
                        }
                    }
                    if (put != null) {
                        return put;
                    }
                    ix(this.l);
                    return ix;
                } finally {
                }
            }
        }
        throw new NullPointerException("key == null");
    }

    public final V st(K k, V v) {
        V put;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.k++;
                    this.ix += l(k, v);
                    put = this.st.put(k, v);
                    if (put != null) {
                        this.ix -= l(k, put);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ix(this.l);
            return put;
        }
        throw new NullPointerException("key == null || value == null");
    }
}
