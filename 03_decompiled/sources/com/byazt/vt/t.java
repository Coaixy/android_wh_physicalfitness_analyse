package com.byazt.vt;

import com.byazt.mr.qj;
import com.byazt.mr.x;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 901, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t<T> extends st {
    public com.byazt.mr.mi ix;
    public byte[] k;
    public boolean l;
    public T st;

    public t(T t, byte[] bArr, com.byazt.mr.mi miVar, boolean z) {
        this.st = t;
        this.ix = miVar;
        this.l = z;
        this.k = bArr;
    }

    private Map<String, String> ix() {
        com.byazt.mr.mi miVar = this.ix;
        if (miVar != null) {
            return miVar.eb();
        }
        return null;
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        String e = lVar.e();
        Map<String, List<com.byazt.gg.l>> mi = lVar.sl().mi();
        List<com.byazt.gg.l> list = mi.get(e);
        if (list == null) {
            ix(lVar);
            return;
        }
        synchronized (list) {
            try {
                Iterator<com.byazt.gg.l> it = list.iterator();
                while (it.hasNext()) {
                    ix(it.next());
                }
                list.clear();
                mi.remove(e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ix(com.byazt.gg.l lVar) {
        x l = lVar.l();
        int eb = lVar.eb();
        if (l != null) {
            T t = this.st;
            if (eb == 3) {
                com.byazt.mr.ix t2 = lVar.t();
                if (this.k == null && t2.isRawMemoryCache()) {
                    this.k = lVar.sl().ix(t2).st((qj) lVar.getRawCacheKey());
                }
                T t3 = (T) this.k;
                if (t3 == null) {
                    t3 = this.st;
                }
                if (!(t3 instanceof byte[])) {
                    t3 = lVar.sl().l(lVar.t()).st((com.byazt.mr.k) lVar.getRawCacheKey());
                    if (!(t3 instanceof byte[])) {
                        l.onFailed(2000, "final data is not raw", new RuntimeException("final data is not raw"));
                    }
                }
                t = (T) t3;
            } else if (eb == 2 && (t instanceof byte[])) {
                try {
                    t = (T) lVar.sl().st(lVar).st((byte[]) t);
                } catch (Throwable th) {
                    l.onFailed(2000, "decode failed", th);
                    return;
                }
            }
            l.onSuccess(new com.byazt.gg.k().st(lVar, t, ix(), this.l));
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "success";
    }
}
