package com.byazt.vt;

@com.byazt.od.st(st = {0, 1, 901, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends st {
    @Override // com.byazt.vt.lg
    public void st(final com.byazt.gg.l lVar) {
        final com.byazt.gg.re sl = lVar.sl();
        com.byazt.mr.eb k = sl.k();
        lVar.st(false);
        try {
            com.byazt.mr.mi call = k.call(new com.byazt.um.l(lVar.getUrl(), lVar.re(), lVar.mi(), lVar.ek()));
            int ix = call.ix();
            lVar.st(call.st());
            if (call.ix() != 200) {
                sl.dm();
                String.valueOf(call);
                Object l = call.l();
                st(ix, call.k(), l instanceof Throwable ? (Throwable) l : null, lVar);
                return;
            }
            final byte[] bArr = (byte[]) call.l();
            lVar.st(new ix(bArr, call));
            final String rawCacheKey = lVar.getRawCacheKey();
            final com.byazt.mr.ix t = lVar.t();
            if (t.isRawMemoryCache()) {
                sl.ix(lVar.t()).st(rawCacheKey, bArr);
            }
            sl.re().submit(new Runnable() { // from class: com.byazt.vt.v.1
                @Override // java.lang.Runnable
                public void run() {
                    if (t.isDiskCache()) {
                        sl.l(lVar.t()).st(rawCacheKey, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            st(1004, "net request failed!", th, lVar);
        }
    }

    private void st(int i, String str, Throwable th, com.byazt.gg.l lVar) {
        lVar.st(new dm(i, str, th));
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "net_request";
    }
}
