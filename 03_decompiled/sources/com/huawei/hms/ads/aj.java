package com.huawei.hms.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aj {
    private static final String Code = "JsbCmdManager";
    private static final byte[] I = new byte[0];
    private static aj V;
    private final List<String> B;
    private final Map<String, Class<? extends ae>> C;
    private final Map<String, ae> Z = new HashMap();

    public static class a<T> implements Runnable {
        private ae B;
        private final Context Code;
        private final String I;
        private final String V;
        private final RemoteCallResultCallback<String> Z;

        public a(Context context, ae aeVar, String str, String str2, RemoteCallResultCallback<String> remoteCallResultCallback) {
            this.Code = context;
            this.V = str;
            this.I = str2;
            this.Z = remoteCallResultCallback;
            this.B = aeVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            aj.V(this.Code, this.B, this.V, this.I, this.Z);
        }
    }

    private aj() {
        ArrayList arrayList = new ArrayList();
        this.B = arrayList;
        HashMap hashMap = new HashMap();
        this.C = hashMap;
        hashMap.put(ak.V, com.huawei.openalliance.ad.utils.au.Code(com.huawei.openalliance.ad.constant.x.bH));
        hashMap.put(ak.F, com.huawei.openalliance.ad.utils.au.Code(com.huawei.openalliance.ad.constant.x.bH));
        hashMap.put(ak.J, com.huawei.openalliance.ad.utils.au.Code(com.huawei.openalliance.ad.constant.x.bH));
        hashMap.put(ak.I, com.huawei.openalliance.ad.utils.au.Code("com.huawei.openalliance.ad.jsb.JsbRewardProxy"));
        hashMap.put(ak.Z, com.huawei.openalliance.ad.utils.au.Code("com.huawei.openalliance.ad.jsb.JsbInterstitialProxy"));
        hashMap.put(ak.B, com.huawei.openalliance.ad.utils.au.Code(com.huawei.openalliance.ad.constant.x.bM));
        hashMap.put(ak.C, af.class);
        hashMap.put(ak.c, be.class);
        hashMap.put(ak.d, bf.class);
        hashMap.put(ak.S, bj.class);
        hashMap.put(ak.L, bh.class);
        hashMap.put(ak.D, bi.class);
        hashMap.put(ak.f5330a, bd.class);
        hashMap.put(ak.b, aw.class);
        hashMap.put(ak.e, bc.class);
        hashMap.put(ak.i, bb.class);
        hashMap.put(ak.g, ay.class);
        hashMap.put(ak.h, az.class);
        hashMap.put(ak.j, com.huawei.openalliance.ad.utils.au.Code("com.huawei.openalliance.ad.jsb.JsbRewardProxy"));
        hashMap.put(ak.k, com.huawei.openalliance.ad.utils.au.Code("com.huawei.openalliance.ad.jsb.JsbInterstitialProxy"));
        hashMap.put(ak.m, bw.class);
        hashMap.put(ak.H, bu.class);
        hashMap.put(ak.l, bv.class);
        hashMap.put(ak.o, bn.class);
        hashMap.put(ak.n, bm.class);
        hashMap.put(ak.p, bt.class);
        hashMap.put(ak.q, bs.class);
        hashMap.put(ak.r, bq.class);
        hashMap.put(ak.s, br.class);
        hashMap.put(ak.t, bp.class);
        hashMap.put(ak.Code, aq.class);
        hashMap.put(ak.u, ao.class);
        hashMap.put(ak.N, ap.class);
        hashMap.put(ak.y, bg.class);
        hashMap.put(ak.z, bk.class);
        hashMap.put(ak.f, ax.class);
        if (com.huawei.openalliance.ad.utils.au.Code(com.huawei.openalliance.ad.constant.x.bN) != null) {
            hashMap.put(ak.v, as.class);
            hashMap.put(ak.w, au.class);
            hashMap.put(ak.x, at.class);
        }
        hashMap.put(ak.A, ar.class);
        hashMap.put(ak.E, am.class);
        hashMap.put(ak.G, an.class);
        hashMap.put(ak.K, bo.class);
        hashMap.put(ak.M, al.class);
        arrayList.add(ak.C);
        arrayList.add(ak.j);
        arrayList.add(ak.k);
        arrayList.add(ak.F);
        arrayList.add(ak.J);
    }

    public static String V(String str) {
        return new JSONObject(str).optString(com.huawei.openalliance.ad.constant.ba.Y);
    }

    public ae Code(String str) {
        StringBuilder sb;
        String str2;
        String sb2;
        if (!TextUtils.isEmpty(str)) {
            ae aeVar = this.Z.get(str);
            if (aeVar == null) {
                fh.Code(Code, "create command %s", str);
                Class<? extends ae> cls = this.C.get(str);
                if (cls == null) {
                    sb = new StringBuilder();
                    str2 = "no class found for cmd: ";
                } else {
                    try {
                        aeVar = cls.newInstance();
                    } catch (InstantiationException unused) {
                        fh.I(Code, "get cmd %s Instantiation Exception", str);
                    } catch (Throwable th) {
                        fh.I(Code, "get cmd %s: %s", str, th.getClass().getSimpleName());
                    }
                    if (aeVar == null) {
                        sb = new StringBuilder();
                        str2 = "no instance created for cmd: ";
                    } else {
                        this.Z.put(str, aeVar);
                    }
                }
                sb.append(str2);
                sb.append(str);
                sb2 = sb.toString();
            }
            return aeVar;
        }
        sb2 = "get cmd, method is empty";
        fh.I(Code, sb2);
        return null;
    }

    public static aj Code() {
        aj ajVar;
        synchronized (I) {
            try {
                if (V == null) {
                    V = new aj();
                }
                ajVar = V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ajVar;
    }

    public void V() {
        this.Z.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(Context context, ae aeVar, String str, String str2, RemoteCallResultCallback<String> remoteCallResultCallback) {
        if (aeVar != null) {
            fh.V(Code, "call method: " + str);
            if (fh.Code()) {
                fh.Code(Code, "param: %s", com.huawei.openalliance.ad.utils.bl.Code(str2));
            }
            try {
                aeVar.execute(context, str2, remoteCallResultCallback);
                return;
            } catch (Throwable th) {
                fh.I(Code, "call method %s, ex: %s", str, th.getClass().getSimpleName());
                ah.Code(remoteCallResultCallback, str, -1, th.getClass().getSimpleName() + ":" + th.getMessage(), true);
                fh.Code(3, th);
                return;
            }
        }
        String str3 = "api for " + str + " is not found";
        fh.V(Code, "call " + str3);
        ah.Code(remoteCallResultCallback, str, -1, str3, true);
    }

    public boolean Code(String str, Context context) {
        return (context instanceof Activity) && this.B.contains(str);
    }
}
