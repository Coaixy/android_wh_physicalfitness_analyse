package com.byazt.va;

import android.content.Context;
import com.byazt.gg.eb;
import com.byazt.hv.jf;
import com.byazt.id.mi;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.sl;
import com.byazt.mr.i;
import com.byazt.mr.q;
import com.byazt.mr.re;
import com.byazt.nf.m;
import com.byazt.um.k;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Context getContext() {
        return jf.getContext();
    }

    public static i st(Context context, q qVar) {
        return com.byazt.gg.ix.st(context, qVar);
    }

    public static q st() {
        return new eb.st().st(new com.byazt.ki.st(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 10485760), 5242880), 524288, 41943040L, true, true, new File(m.re()))).st(mi.st()).st(new com.byazt.mr.eb() { // from class: com.byazt.va.st.1
            private Map<String, String> st(re reVar, e eVar) {
                HashMap hashMap = new HashMap();
                if (reVar.ix()) {
                    com.byazt.lx.re mi = eVar.mi();
                    int st = mi.st();
                    for (int i = 0; i < st; i++) {
                        String st2 = mi.st(i);
                        String ix = mi.ix(i);
                        if (st2 != null) {
                            hashMap.put(st2, ix);
                        }
                    }
                }
                return hashMap;
            }

            @Override // com.byazt.mr.eb
            public k call(re reVar) {
                long currentTimeMillis = System.currentTimeMillis();
                sl re = com.byazt.xn.eb.st().ix().re();
                ax ix = new ax.st().st(reVar.st()).st().st("csj_client_source_from", "2").ix();
                e eVar = null;
                com.byazt.um.eb ebVar = reVar.l() ? new com.byazt.um.eb() : null;
                if (ebVar != null) {
                    ebVar.st(currentTimeMillis);
                }
                try {
                    e ix2 = re.st(ix).ix();
                    if (ebVar != null) {
                        try {
                            ebVar.ix(System.currentTimeMillis());
                        } catch (Throwable th) {
                            th = th;
                            eVar = ix2;
                            try {
                                return st(ebVar, th);
                            } finally {
                                com.byazt.mo.ix.st(eVar);
                            }
                        }
                    }
                    if (reVar.k() != null) {
                        reVar.k().onStep(3, null);
                    }
                    Map<String, String> st = st(reVar, ix2);
                    byte[] k = ix2.re().k();
                    st.put("image_size", String.valueOf(k == null ? 0 : k.length));
                    k kVar = new k(ix2.l(), k, "", st);
                    if (ebVar != null) {
                        ebVar.l(System.currentTimeMillis());
                    }
                    kVar.st(ebVar);
                    com.byazt.mo.ix.st(ix2);
                    return kVar;
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            private k st(com.byazt.um.eb ebVar, Throwable th) {
                com.byazt.hd.ax.ix("ImageConfig", th.getMessage());
                if (ebVar != null) {
                    ebVar.l(System.currentTimeMillis());
                }
                k kVar = new k(0, th, "net failed");
                kVar.st(ebVar);
                return kVar;
            }
        }).st();
    }
}
