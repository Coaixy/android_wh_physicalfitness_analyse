package com.byazt.eb;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.alipay.sdk.util.f;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.dw;
import com.byazt.nt.PluginConstants;
import com.obs.services.internal.utils.Mimetypes;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static volatile re st;

    private Pair<Integer, JSONObject> re(String str) {
        return k(str);
    }

    public static re st() {
        if (st == null) {
            synchronized (re.class) {
                try {
                    if (st == null) {
                        st = new re();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public JSONObject eb(String str) {
        com.byazt.ze.st ix = dw.ix();
        if (TextUtils.isEmpty(str) || ix == null || !ix.getArmorLoadStatus()) {
            return null;
        }
        try {
            byte[] encrypt = ix.encrypt(str.getBytes(StandardCharsets.UTF_8));
            if (encrypt == null) {
                return null;
            }
            String encodeToString = Base64.encodeToString(encrypt, 0);
            if (TextUtils.isEmpty(encodeToString)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", encodeToString);
            jSONObject.put("cypher", 4);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public com.byazt.ge.ix ix(String str) {
        int i;
        JSONObject jSONObject = new JSONObject();
        com.byazt.ge.ix ixVar = new com.byazt.ge.ix();
        HashMap hashMap = new HashMap();
        try {
            ixVar.st(str.length());
            Pair<Integer, JSONObject> st2 = st().st(str, false);
            if (st2 != null) {
                JSONObject jSONObject2 = (JSONObject) st2.second;
                try {
                    Object obj = st2.first;
                    i = obj != null ? ((Integer) obj).intValue() : 3;
                    jSONObject = jSONObject2;
                } catch (Throwable unused) {
                    jSONObject = jSONObject2;
                }
            } else {
                i = 3;
            }
            jSONObject.put("ad_sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            if (i != 3) {
                hashMap.put("x-ad-sdk-version", z.eb);
                hashMap.put("x-plugin-version", "7.4.2.1");
                hashMap.put("x-pglcypher", String.valueOf(i));
            }
        } catch (Throwable unused2) {
        }
        ixVar.st(hashMap);
        ixVar.ix(jSONObject);
        return ixVar;
    }

    public Pair<Integer, JSONObject> k(String str) {
        return new Pair<>(3, com.byazt.hd.st.st(str));
    }

    public Pair<Integer, ?> l(String str) {
        try {
            if (!TextUtils.isEmpty(str) && jf.ix().mj()) {
                return st(str, "get_ad");
            }
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
        return k(str);
    }

    public com.byazt.ge.ix st(String str) {
        Object obj;
        com.byazt.ge.ix ixVar = new com.byazt.ge.ix();
        HashMap hashMap = new HashMap();
        try {
            ixVar.st(str.length());
            Pair<Integer, ?> l = st().l(str);
            int i = 3;
            if (l != null) {
                obj = l.second;
                Object obj2 = l.first;
                if (obj2 != null) {
                    i = ((Integer) obj2).intValue();
                }
            } else {
                obj = null;
            }
            if (i == 4) {
                hashMap.put("x-ad-sdk-version", z.eb);
                hashMap.put("x-plugin-version", "7.4.2.1");
                hashMap.put("x-pglcypher", String.valueOf(i));
                hashMap.put("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
                ixVar.st((byte[]) obj);
                ixVar.st(hashMap);
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("ad_sdk_version", z.eb);
                jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
                ixVar.ix(jSONObject);
                ixVar.st(hashMap);
            }
        } catch (Throwable unused) {
        }
        return ixVar;
    }

    private Pair<Integer, JSONObject> ix(String str, boolean z) {
        com.byazt.ze.st ix = dw.ix();
        JSONObject eb = (TextUtils.isEmpty(str) || ix == null || !ix.getArmorLoadStatus()) ? null : eb(str);
        if (eb != null && !TextUtils.isEmpty(eb.optString("message"))) {
            return new Pair<>(4, eb);
        }
        if (ix != null && ix.getArmorLoadStatus() && z) {
            com.byazt.vl.ax.st().st(3, -1L, (String) null);
        }
        return re(str);
    }

    private static String ix(byte[] bArr, String str) {
        com.byazt.ze.st ix;
        int i;
        if (bArr != null) {
            try {
                if (bArr.length == 0 || (ix = dw.ix()) == null) {
                    return null;
                }
                byte[] decrypt = ix.decrypt(bArr);
                String ix2 = com.byazt.iv.ax.ix(decrypt);
                if (!TextUtils.isEmpty(ix2)) {
                    return ix2;
                }
                com.byazt.vl.ax st2 = com.byazt.vl.ax.st();
                if (decrypt != null && decrypt.length != 0) {
                    i = 2;
                    st2.st(i, -1L, str);
                    return null;
                }
                i = 1;
                st2.st(i, -1L, str);
                return null;
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return null;
    }

    public Pair<Integer, JSONObject> st(String str, boolean z) {
        try {
            if (jf.ix().mj()) {
                return ix(str, z);
            }
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
        return k(str);
    }

    public Pair<Integer, ?> st(String str, String str2) {
        com.byazt.ze.st ix = dw.ix();
        if (TextUtils.isEmpty(str)) {
            return re(str);
        }
        byte[] encrypt = (ix == null || !ix.getArmorLoadStatus()) ? null : ix.encrypt(com.byazt.iv.ax.st(str.getBytes(StandardCharsets.UTF_8)));
        if (encrypt != null && encrypt.length != 0) {
            return new Pair<>(4, encrypt);
        }
        if (ix != null && ix.getArmorLoadStatus()) {
            com.byazt.vl.ax.st().st(3, -1L, str2);
        }
        return re(str);
    }

    public static Pair<Boolean, JSONObject> st(com.byazt.kf.ix ixVar, String str, boolean z) {
        if (com.byazt.fa.st.st(ixVar.k())) {
            return new Pair<>(Boolean.FALSE, st(ixVar.v(), str));
        }
        String eb = ixVar.eb();
        if (eb != null && !eb.startsWith("{") && !eb.endsWith(f.d) && !eb.contains("message") && !eb.contains("cypher")) {
            return new Pair<>(Boolean.FALSE, st(ixVar.v(), str));
        }
        JSONObject jSONObject = null;
        if (eb != null) {
            try {
                jSONObject = new JSONObject(eb);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        return new Pair<>(Boolean.TRUE, st(jSONObject, true, z));
    }

    public static JSONObject st(JSONObject jSONObject, boolean z, boolean z2) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String st2 = st(jSONObject, z);
            String optString = jSONObject.optString("auction_price", "");
            if (TextUtils.isEmpty(st2)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(st2);
            if (z2) {
                try {
                    jSONObject2.put("auction_price", optString);
                } catch (Throwable unused) {
                }
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    public static String st(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            com.byazt.ze.st ix = dw.ix();
            if (optInt == 3) {
                return com.byazt.hd.st.l(optString);
            }
            if (optInt != 4 || ix == null) {
                return optString;
            }
            String decryptWithCBC = ix.decryptWithCBC(optString);
            if (!TextUtils.isEmpty(decryptWithCBC) || !z) {
                return decryptWithCBC;
            }
            com.byazt.vl.ax.st().st(1, -1L, (String) null);
            return decryptWithCBC;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject st(byte[] bArr, String str) {
        try {
            String ix = ix(bArr, str);
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            return new JSONObject(ix);
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }
}
