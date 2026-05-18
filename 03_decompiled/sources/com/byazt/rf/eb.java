package com.byazt.rf;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.eb;
import com.byazt.lx.ek;
import com.byazt.lx.iy;
import com.byazt.lx.m;
import com.byazt.lx.re;
import com.byazt.lx.sl;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 734, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends k {
    public ek st;

    public eb(sl slVar) {
        super(slVar);
        this.st = null;
    }

    public ek eb() {
        return this.st;
    }

    public void l(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.st = ek.st(m.st("application/json; charset=utf-8"), str);
    }

    public void st(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = "{}";
        }
        this.st = ek.st(m.st("application/json; charset=utf-8"), str);
    }

    public void st(Map<String, String> map) {
        eb.st stVar = new eb.st();
        if (map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                stVar.st(str, map.get(str));
            }
        }
        this.st = stVar.st();
    }

    public void st(String str, byte[] bArr) {
        this.st = ek.st(m.st(str), bArr);
    }

    public void st(final com.byazt.ng.st stVar) {
        try {
            ax.st stVar2 = new ax.st();
            if (TextUtils.isEmpty(this.re)) {
                stVar.st(this, new IOException("Url is Empty"));
                return;
            }
            stVar2.st(this.re);
            if (this.st == null) {
                if (stVar != null) {
                    stVar.st(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                st(stVar2);
                stVar2.st((Object) ix());
                this.l.st(stVar2.st(this.st).ix()).st(new com.byazt.lx.l() { // from class: com.byazt.rf.eb.1
                    @Override // com.byazt.lx.l
                    public void onFailure(com.byazt.lx.ix ixVar, IOException iOException) {
                        com.byazt.ng.st stVar3 = stVar;
                        if (stVar3 != null) {
                            stVar3.st(eb.this, iOException);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
                    @Override // com.byazt.lx.l
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onResponse(com.byazt.lx.ix r13, com.byazt.lx.e r14) throws java.io.IOException {
                        /*
                            Method dump skipped, instructions count: 262
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rf.eb.AnonymousClass1.onResponse(com.byazt.lx.ix, com.byazt.lx.e):void");
                    }
                });
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            stVar.st(this, new IOException(th.getMessage()));
        }
    }

    @Override // com.byazt.rf.k
    public com.byazt.kf.ix st() {
        com.byazt.kf.ix ixVar;
        try {
            ax.st stVar = new ax.st();
            if (TextUtils.isEmpty(this.re)) {
                com.byazt.fa.eb.st("PostExecutor", "execute: Url is Empty");
                return new com.byazt.kf.ix(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            stVar.st(this.re);
            if (this.st == null) {
                com.byazt.fa.eb.st("PostExecutor", "RequestBody is null, content type is not support!!");
                return new com.byazt.kf.ix(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            st(stVar);
            stVar.st((Object) ix());
            e ix = this.l.st(stVar.st(this.st).ix()).ix();
            if (ix == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            re mi = ix.mi();
            if (mi != null) {
                for (int i = 0; i < mi.st(); i++) {
                    String st = mi.st(i);
                    String ix2 = mi.ix(i);
                    hashMap.put(st, ix2);
                    if (st != null && st.equalsIgnoreCase(com.alipay.sdk.packet.e.d)) {
                        hashMap.put(com.alipay.sdk.packet.e.d, ix2 == null ? "" : ix2.toLowerCase());
                    }
                }
            }
            if (com.byazt.fa.st.st(hashMap)) {
                byte[] k = ix.re().k();
                ixVar = new com.byazt.kf.ix(ix.k(), ix.l(), ix.eb(), hashMap, null, ix.ix(), ix.st());
                ixVar.st(k);
            } else if (this.mi) {
                byte[] k2 = ix.re().k();
                ixVar = new com.byazt.kf.ix(ix.k(), ix.l(), ix.eb(), hashMap, new String(k2, st(st(ix.re()))), ix.ix(), ix.st());
                ixVar.st(k2);
            } else {
                ixVar = new com.byazt.kf.ix(ix.k(), ix.l(), ix.eb(), hashMap, ix.re().ix(), ix.ix(), ix.st());
            }
            st(ixVar, ix);
            return ixVar;
        } catch (Throwable th) {
            return new com.byazt.kf.ix(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset st(m mVar) {
        try {
            return mVar != null ? mVar.st(com.byazt.em.m.st) : com.byazt.em.m.st;
        } catch (Exception unused) {
            return com.byazt.em.m.st;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m st(iy iyVar) {
        try {
            return iyVar.eb();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.kf.ix ixVar, e eVar) {
        if (ixVar == null || eVar == null) {
            return;
        }
        ixVar.st(eVar.dm());
    }
}
