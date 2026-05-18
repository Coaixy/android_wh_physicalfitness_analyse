package com.byazt.bz;

import android.text.TextUtils;
import android.util.Base64;
import com.byazt.bw.l;
import com.byazt.pc.re;
import com.byazt.ul.dm;
import com.byazt.ul.eb;
import com.byazt.ul.k;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.br;
import com.obs.services.internal.utils.Mimetypes;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 297, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.pc.st<com.byazt.ul.ix> {
    public static final SimpleDateFormat ix = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public eb k;
    public final String l = "x-pglcypher";
    public final boolean st = ix();

    private int eb(JSONObject jSONObject) {
        int indexOf;
        if (jSONObject == null) {
            return 0;
        }
        try {
            String optString = jSONObject.optString("s_sig_ts");
            if (optString == null || (indexOf = optString.indexOf(BundleUtil.UNDERLINE_TAG)) < 5) {
                return 512;
            }
            String substring = optString.substring(0, indexOf);
            String substring2 = optString.substring(indexOf + 1);
            JSONObject lg = st().k().sl().lg();
            if (st((lg != null ? lg.optString("device_id") : "") + BundleUtil.UNDERLINE_TAG + substring, substring2)) {
                return Math.abs((System.currentTimeMillis() / 1000) - Long.valueOf(substring).longValue()) > 300 ? 513 : 0;
            }
            return 512;
        } catch (Throwable unused) {
            return 512;
        }
    }

    public static byte[] ix(JSONObject jSONObject) {
        return jSONObject == null ? new byte[0] : jSONObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    private Map<String, String> k(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=utf-8");
        if (re(jSONObject)) {
            hashMap.put("Content-Encoding", "union_sdk_encode");
        }
        return hashMap;
    }

    private boolean re(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    public boolean l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean ix() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static PublicKey l() throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKtjHB7PDkflFl5bX4x/25mE9x2/C6kd\n8wVgzXFiC67Jx+meptu1hL54XgnPnI+AvxXhEgN/+DZUmrRPdvB+UZECAwEAAQ==".getBytes(Charset.forName("UTF-8")), 2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public eb st() {
        if (this.k == null) {
            this.k = com.byazt.go.st.ix(AdnConfig.a.hnadsb).ix();
        }
        return this.k;
    }

    public List<com.byazt.ul.ix> ix(List<com.byazt.ul.ix> list) {
        ArrayList arrayList = new ArrayList();
        for (com.byazt.ul.ix ixVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject mi = ixVar.mi();
                String optString = mi.optString("label");
                if (TextUtils.isEmpty(optString)) {
                    optString = mi.optString("event");
                }
                jSONObject.putOpt("event", optString);
                long optLong = mi.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", ix.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                if (mi.has("params") && mi.has("event")) {
                    jSONObject2 = mi.optJSONObject("params");
                } else {
                    Iterator<String> keys = mi.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!TextUtils.equals(next, "label")) {
                            jSONObject2.putOpt(next, mi.opt(next));
                        }
                    }
                }
                jSONObject.putOpt("params", jSONObject2);
                com.byazt.st.st stVar = new com.byazt.st.st(ixVar.l(), jSONObject);
                stVar.st(ixVar.k());
                stVar.ix(ixVar.eb());
                arrayList.add(stVar);
            } catch (Exception e) {
                l.l(e.getMessage(), st());
            }
        }
        return arrayList;
    }

    @Override // com.byazt.pc.st
    public com.byazt.hf.ix st(List<com.byazt.ul.ix> list) {
        dm sl;
        com.byazt.hf.ix st;
        String str;
        k k = st().k();
        if (k != null) {
            try {
                if (k.k() && (sl = k.sl()) != null && list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    String str2 = "1streqid";
                    String str3 = "2ndreqid";
                    String str4 = "";
                    boolean z = false;
                    for (com.byazt.ul.ix ixVar : list) {
                        if (TextUtils.equals(br.b.V, com.byazt.bw.st.st(ixVar, st()))) {
                            String st2 = com.byazt.bw.st.st(ixVar.mi(), this.k);
                            if (!z) {
                                str = com.byazt.bw.st.re(ixVar, this.k);
                            } else {
                                str3 = com.byazt.bw.st.re(ixVar, this.k);
                                str = str3;
                            }
                            str4 = st2;
                            str2 = str;
                            z = true;
                        }
                        arrayList.add(ixVar);
                    }
                    int m = sl.m();
                    if (!arrayList.isEmpty()) {
                        JSONObject st3 = sl.st(ix(arrayList), this.st);
                        byte[] st4 = sl.st(st3, m);
                        if (st4 == null) {
                            JSONObject st5 = sl.st(st3);
                            st4 = ix(st5);
                            st = st(st4, k(st5), "application/json; charset=utf-8");
                        } else {
                            st = st(st4, st(m), ix(m));
                        }
                        if (z) {
                            int length = st4 != null ? st4.length : 0;
                            if (st != null) {
                                com.byazt.bw.st.st(st.st, st.ix, st.l, str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str3, length, str4);
                            }
                        }
                        return st;
                    }
                }
                return null;
            } catch (Throwable th) {
                l.l("NetApiImpl", "uploadEvent error" + th.getMessage(), st());
                return new com.byazt.hf.ix(false, 509, th.getMessage(), false, "error");
            }
        }
        return null;
    }

    private void ix(byte[] bArr, Map<String, String> map, String str) {
        eb st;
        k k;
        dm sl;
        if (bArr == null || bArr.length == 0 || (st = st()) == null || (k = st.k()) == null || (sl = k.sl()) == null || !sl.st()) {
            return;
        }
        re eb = sl.eb();
        eb.st(sl.ix());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eb.st(entry.getKey(), entry.getValue());
            }
        }
        eb.st(str, bArr);
        eb.st("User-Agent", k.eb());
        eb.st(new com.byazt.pc.l() { // from class: com.byazt.bz.st.1
            @Override // com.byazt.pc.l
            public void st(com.byazt.pc.k kVar, com.byazt.pc.eb ebVar) {
                if (ebVar == null || !ebVar.st()) {
                    st.this.st();
                } else {
                    ebVar.ix();
                    st.this.st();
                }
            }

            @Override // com.byazt.pc.l
            public void st(com.byazt.pc.k kVar, IOException iOException) {
                iOException.getMessage();
                st.this.st();
            }
        });
    }

    private Map<String, String> st(int i) {
        HashMap hashMap = new HashMap();
        if (i >= 4) {
            hashMap.put("Content-Encoding", "union_sdk_encode");
            hashMap.put("x-pglcypher", String.valueOf(i));
        }
        hashMap.put("Content-Type", ix(i));
        return hashMap;
    }

    private com.byazt.hf.ix st(byte[] bArr, Map<String, String> map, String str) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        String str2;
        String str3 = "error";
        try {
            k k = st().k();
            dm sl = k.sl();
            re eb = sl.eb();
            eb.st(sl.re());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eb.st(entry.getKey(), entry.getValue());
                }
            }
            eb.st(str, bArr);
            eb.st("User-Agent", k.eb());
            com.byazt.pc.eb st = eb.st();
            if (st == null) {
                return new com.byazt.hf.ix(false, 510, "RSP IS NULL", false, "error");
            }
            if (!st.st() || TextUtils.isEmpty(st.ix())) {
                i = 0;
                z = false;
            } else {
                JSONObject jSONObject = new JSONObject(st.ix());
                z = l(jSONObject);
                i = eb(jSONObject);
            }
            int l = st.l();
            if (st.eb() != null) {
                str3 = st.eb().get("x-tt-logid");
            }
            boolean z4 = !z && l == 200;
            String k2 = st.k();
            if (k2 == null || TextUtils.isEmpty(k2)) {
                k2 = "DEFAULT OK";
            }
            if (i != 0) {
                str2 = "RSP FAIL";
                z3 = true;
                i2 = i;
                z2 = false;
            } else {
                z2 = z;
                i2 = l;
                z3 = z4;
                str2 = k2;
            }
            ix(bArr, map, str);
            return new com.byazt.hf.ix(z2, i2, str2, z3, str3);
        } catch (Throwable th) {
            l.l("NetApiImpl", "uploadEvent error" + th.getMessage(), st());
            return new com.byazt.hf.ix(false, 511, th.getMessage(), false, "error");
        }
    }

    private String ix(int i) {
        if (i >= 4) {
            return Mimetypes.MIMETYPE_OCTET_STREAM;
        }
        return "application/octet-stream;tt-data=a";
    }

    private boolean st(String str, String str2) throws Exception {
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(l().getEncoded()));
        Signature signature = Signature.getInstance("Sha1withRSA");
        signature.initVerify(generatePublic);
        signature.update(str.getBytes());
        return signature.verify(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.pc.st
    public com.byazt.hf.ix st(JSONObject jSONObject) {
        dm sl;
        int i;
        boolean z;
        String str;
        boolean z2;
        int i2;
        com.byazt.pc.eb st;
        int i3;
        k k = st().k();
        if (k == null || !k.k() || jSONObject == null || jSONObject.length() <= 0 || (sl = k.sl()) == null) {
            return null;
        }
        re eb = sl.eb();
        eb.st(sl.mi());
        int m = sl.m();
        byte[] ix2 = sl.ix(jSONObject, m);
        if (ix2 == null) {
            eb.ix(sl.st(jSONObject).toString());
        } else {
            eb.st(ix(m), ix2);
            eb.st("x-pglcypher", String.valueOf(m));
        }
        eb.st("User-Agent", k.eb());
        String str2 = "error unknown";
        int i4 = 0;
        try {
            st = eb.st();
        } catch (Throwable unused) {
            i = 0;
            z = false;
        }
        if (st == null) {
            return new com.byazt.hf.ix(false, 0, "error unknown", false, "ignore");
        }
        if (!st.st() || TextUtils.isEmpty(st.ix())) {
            i3 = 0;
            z = false;
        } else {
            JSONObject jSONObject2 = new JSONObject(st.ix());
            int optInt = jSONObject2.optInt("code", -1);
            str2 = jSONObject2.optString("data", "");
            z = true;
            i3 = optInt == 20000 ? 1 : 0;
            if (optInt != 60005) {
                z = false;
            }
        }
        try {
            i4 = st.l();
            if (!st.st()) {
                str2 = st.k();
            }
            str = str2;
            i2 = i4;
            z2 = i3;
        } catch (Throwable unused2) {
            i = i4;
            i4 = i3;
            str = str2;
            z2 = i4;
            i2 = i;
            return new com.byazt.hf.ix(z2, i2, str, z, "ignore");
        }
        return new com.byazt.hf.ix(z2, i2, str, z, "ignore");
    }
}
