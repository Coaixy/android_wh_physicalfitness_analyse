package com.byazt.ys;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class y {
    public static String ix = null;
    public static String k = "ToolUtils";
    public static String l;
    public static String st;

    public static String eb() {
        try {
            byte[] bArr = new byte[8];
            new SecureRandom().nextBytes(bArr);
            return t.st(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized String ix() {
        String str;
        synchronized (y.class) {
            try {
                if (TextUtils.isEmpty(ix) && com.byazt.cm.ix.getContext() != null) {
                    try {
                        PackageInfo packageInfo = com.byazt.cm.ix.getContext().getPackageManager().getPackageInfo(st(), 0);
                        ix = String.valueOf(packageInfo.versionCode);
                        l = packageInfo.versionName;
                    } catch (Throwable th) {
                        com.byazt.orw.ix.k(k, "ToolUtils getVersionCode throws exception :" + th);
                    }
                }
                str = ix;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public static String k() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception unused) {
            str = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(";");
        if (lastIndexOf != -1 && str.length() > lastIndexOf) {
            int i = lastIndexOf + 1;
            String substring = str.substring(0, i);
            str = substring.concat(PPSLabelView.Code + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(str.substring(i));
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static synchronized String l() {
        String str;
        synchronized (y.class) {
            try {
                if (TextUtils.isEmpty(l) && com.byazt.cm.ix.getContext() != null) {
                    try {
                        PackageInfo packageInfo = com.byazt.cm.ix.getContext().getPackageManager().getPackageInfo(st(), 0);
                        ix = String.valueOf(packageInfo.versionCode);
                        l = packageInfo.versionName;
                    } catch (Throwable th) {
                        com.byazt.orw.ix.k(k, "ToolUtils getVersionName throws exception :" + th);
                    }
                }
                str = l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public static com.byazt.ze.st re() {
        return (com.byazt.ze.st) com.byazt.zx.l.st("armor_service");
    }

    public static synchronized String st() {
        String str;
        synchronized (y.class) {
            try {
                if (TextUtils.isEmpty(st) && com.byazt.cm.ix.getContext() != null) {
                    try {
                        st = com.byazt.cm.ix.getContext().getPackageName();
                    } catch (Throwable th) {
                        com.byazt.orw.ix.k(k, "ToolUtils getPackageName throws exception :" + th);
                    }
                }
                str = st;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 17) {
            return str;
        }
        return st.ix(str.substring(17), l(str.substring(1, 17)));
    }

    public static boolean st(com.byazt.kf.ix ixVar) {
        if (ixVar == null || !com.byazt.fa.st.st(ixVar.k())) {
            return (ixVar == null || ixVar.eb() == null || ixVar.eb().startsWith("{") || ixVar.eb().endsWith(com.alipay.sdk.util.f.d)) ? false : true;
        }
        return true;
    }

    public static byte[] ix(String str) {
        com.byazt.ze.st re = re();
        if (re == null) {
            return null;
        }
        return re.encrypt(k(str));
    }

    private static String l(String str) {
        String st2 = st.st(str);
        if (str != null) {
            return st2;
        }
        String st3 = ix.st();
        return st3.concat(st3).substring(8, 24);
    }

    public static String st(byte[] bArr) {
        com.byazt.ze.st re;
        if (bArr != null) {
            try {
                if (bArr.length == 0 || (re = re()) == null) {
                    return null;
                }
                String ix2 = com.byazt.iv.ax.ix(re.decrypt(bArr));
                if (TextUtils.isEmpty(ix2)) {
                    return null;
                }
                return ix2;
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return null;
    }

    private static byte[] k(String str) {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            com.byazt.hd.ax.st(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (Exception e4) {
                    com.byazt.hd.ax.st(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static JSONObject st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String st2 = st.st();
                String str = "2" + st2 + st.st(jSONObject.toString(), st.st(st2));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put("message", str);
                    jSONObject2.put("cypher", 2);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static void st(String str, Object obj, boolean z) {
        if (com.byazt.hv.dm.iy().jz()) {
            com.byazt.fh.ix.st().st(str, obj, z);
        }
    }
}
