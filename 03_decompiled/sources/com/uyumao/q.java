package com.uyumao;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.hms.hihealth.data.DeviceInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bm;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.uyumao.o;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class q implements Runnable {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11596a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ long e;

        public a(q qVar, Context context, int i, int i2, String str, long j) {
            this.f11596a = context;
            this.b = i;
            this.c = i2;
            this.d = str;
            this.e = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                TreeSet treeSet = new TreeSet();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = {Ascii.DC2, -119, Ascii.US, Ascii.SYN, 8, 45, 8, 26, 5, 10, 98, 78, -51, 47, -125, 34, 17, 108, -112, -104, 95, 34, 120, Base64.padSymbol, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, -111, -20, 110, -108, -32, -28, 88, -5, 69, -26, 120, -36, 5, -77, -46, Ascii.GS, Ascii.CAN, -115, -118, -9, -108, -86, ByteSourceJsonBootstrapper.UTF8_BOM_1, 34, 115, -123, 93, 53, 118, SignedBytes.MAX_POWER_OF_TWO, 48, -101, -83, -59, -99, 36, 69, -104, 51, -126, 8, -18, 79, -115, -16, 84, -49, 72, 66, 49, 93, -22, -127, -47, -59, -86, 14, -12, -100, -12, 53, 85, 37, -75, -30, Ascii.US, 44, -83, 99, -108, -92, -127, -32, 87, -61, -83, -90, 123, -98, -32, -60, 77, 113, -60, 101, 81, 57, -72, -86, Ascii.FS, -74, 88, 35, -118, -22, -74, -29, -103, -86, -25, 19, -78, 62, Ascii.FS, -100, -68, 1, 35, -68, 58, -100, Ascii.GS, 5, -10, -95, Ascii.DC4, 98, 124, -40, 99, -100, 8, -126, -10, 79, -31, -42, -114, 12, Ascii.ESC, -102, 114, -107, -35, 82, Ascii.NAK, 97, -9, 39, -20, 123, -37, -68, -78, -89, 13, 3, Ascii.NAK, Ascii.NAK, 12, 40, 14, Ascii.GS};
                    byte[] copyOfRange = Arrays.copyOfRange(bArr, 179, 187);
                    byte[] copyOf = Arrays.copyOf(bArr, 179);
                    e.a(copyOf, copyOfRange);
                    e.a(copyOf, byteArrayOutputStream2);
                    JSONObject jSONObject = new JSONObject(byteArrayOutputStream2.toString());
                    Object a2 = t.a(jSONObject.optString("c"), jSONObject.optString("p"), null, this.f11596a, null);
                    String str2 = "u";
                    try {
                        if (1 == this.b) {
                            str = "i";
                            Object a3 = t.a(jSONObject.optString("m"), jSONObject.optString("q"), new Class[]{t.a(jSONObject.optString("i")), Integer.TYPE}, a2, new Object[]{t.a(jSONObject.optString("i"), new Class[]{String.class}, new Object[]{jSONObject.optString("a")}), 0});
                            if (a3 instanceof List) {
                                Field a4 = t.a(jSONObject.optString(com.kuaishou.weapon.p0.t.k), jSONObject.optString("s"));
                                Field a5 = t.a(jSONObject.optString("t"), jSONObject.optString("n"));
                                Iterator it = ((List) a3).iterator();
                                while (it.hasNext()) {
                                    Object a6 = t.a(a5, t.a(a4, it.next()));
                                    if (a6 != null) {
                                        treeSet.add((String) a6);
                                    }
                                }
                            }
                        } else {
                            str = "i";
                            Object a7 = t.a(jSONObject.optString("m"), jSONObject.optString("u"), new Class[]{Integer.TYPE}, a2, new Object[]{0});
                            if (a7 instanceof List) {
                                Field a8 = t.a(jSONObject.optString("v"), jSONObject.optString("n"));
                                Iterator it2 = ((List) a7).iterator();
                                while (it2.hasNext()) {
                                    Object a9 = t.a(a8, it2.next());
                                    if (a9 != null) {
                                        treeSet.add((String) a9);
                                    }
                                }
                            }
                        }
                        if (treeSet.isEmpty()) {
                            n.a(byteArrayOutputStream2);
                            return;
                        }
                        if (a2 == null) {
                            n.a(byteArrayOutputStream2);
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray();
                        Iterator it3 = treeSet.iterator();
                        int i = 0;
                        while (it3.hasNext()) {
                            Object a10 = n.a(a2, (String) it3.next(), 0);
                            if (a10 != null) {
                                p pVar = new p(a2, a10);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("a", pVar.b);
                                jSONObject2.put("p", pVar.f11595a);
                                jSONObject2.put("v", pVar.c);
                                jSONObject2.put("t", pVar.f);
                                String str3 = str2;
                                String str4 = str;
                                jSONObject2.put(str4, pVar.d);
                                jSONObject2.put(str3, pVar.e);
                                jSONArray.put(jSONObject2);
                                i++;
                                try {
                                    if (jSONArray.length() == this.c) {
                                        arrayList.add(jSONArray);
                                        jSONArray = new JSONArray();
                                    }
                                    str2 = str3;
                                    str = str4;
                                } catch (Throwable th) {
                                    th = th;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    try {
                                        th.getMessage();
                                        return;
                                    } finally {
                                        n.a(byteArrayOutputStream);
                                    }
                                }
                            }
                        }
                        if (jSONArray.length() > 0) {
                            arrayList.add(jSONArray);
                        }
                        if (arrayList.isEmpty()) {
                            n.a(byteArrayOutputStream2);
                            return;
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(bm.al, UMUtils.getZid(this.f11596a));
                        jSONObject3.put("appkey", this.d);
                        jSONObject3.put("umid", UMUtils.getUMId(this.f11596a));
                        jSONObject3.put("v", "2.0");
                        jSONObject3.put("sdk_v", "1.1.2");
                        jSONObject3.put("os_v", Build.VERSION.RELEASE);
                        jSONObject3.put("brand", n.b());
                        jSONObject3.put("model", n.c());
                        jSONObject3.put("smart_id", this.e);
                        jSONObject3.put(OapsKey.KEY_SRC, "risk");
                        jSONObject3.put("imei", DeviceConfig.getImeiNew(this.f11596a));
                        try {
                            jSONObject3.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(this.f11596a));
                        } catch (Throwable unused) {
                        }
                        try {
                            jSONObject3.put("idfa", DeviceConfig.getIdfa(this.f11596a));
                        } catch (Throwable unused2) {
                        }
                        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(this.f11596a));
                        jSONObject3.put("pkg", this.f11596a.getPackageName());
                        jSONObject3.put("app_v", UMUtils.getAppVersionName(this.f11596a));
                        jSONObject3.put("board", n.a());
                        try {
                            Locale locale = UMUtils.getLocale(this.f11596a);
                            if (locale != null) {
                                jSONObject3.put("os_lang", locale.getLanguage());
                            }
                        } catch (Throwable unused3) {
                        }
                        jSONObject3.put("c_ts", System.currentTimeMillis());
                        jSONObject3.put(FileDownloadModel.TOTAL, i);
                        try {
                            jSONObject3.put("os_i", Build.VERSION.SDK_INT);
                            jSONObject3.put("os_t", this.f11596a.getApplicationInfo().targetSdkVersion);
                            jSONObject3.put("grant", n.a(this.f11596a) ? 1 : 0);
                        } catch (Throwable unused4) {
                        }
                        Iterator it4 = arrayList.iterator();
                        int i2 = 0;
                        while (it4.hasNext()) {
                            JSONArray jSONArray2 = (JSONArray) it4.next();
                            i2++;
                            jSONObject3.put(com.umeng.ccg.a.s, i2);
                            jSONObject3.put("data", jSONArray2);
                            try {
                                e.a(jSONObject3, com.umeng.socialize.a.a.b, this.d);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        n.a(byteArrayOutputStream2);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        JSONObject jSONObject;
        Context context = e.f11583a;
        if (o.f11593a == null) {
            synchronized (o.class) {
                try {
                    if (o.f11593a == null) {
                        o.f11593a = new o(context);
                    }
                } finally {
                }
            }
        }
        o oVar = o.f11593a;
        if (n.c(oVar.b)) {
            oVar.c.b(com.umeng.socialize.a.a.e, oVar.a() + 1);
        }
        String str = oVar.c.f11594a + com.umeng.socialize.a.a.g;
        String valueOf = String.valueOf(0);
        try {
            if (n.c(e.f11583a)) {
                valueOf = m.a().b.getString(str, valueOf);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            i = Integer.parseInt(valueOf);
        } catch (Exception unused) {
            i = 0;
        }
        if (oVar.a() >= i && oVar.a(com.umeng.socialize.a.a.f)) {
            try {
                Context context2 = e.f11583a;
                String appkey = UMUtils.getAppkey(context2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(bm.al, UMUtils.getZid(context2));
                try {
                    jSONObject2.put("imei", DeviceConfig.getImeiNew(context2));
                    jSONObject2.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(context2));
                } catch (Throwable unused2) {
                }
                try {
                    jSONObject2.put("idfa", DeviceConfig.getIdfa(context2));
                } catch (Throwable unused3) {
                }
                jSONObject2.put("umid", UMUtils.getUMId(context2));
                jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(context2));
                jSONObject2.put("sdk_v", "1.1.2");
                jSONObject2.put("os_v", Build.VERSION.RELEASE);
                jSONObject2.put("lvl", Build.VERSION.SDK_INT);
                String[] networkAccessMode = UMUtils.getNetworkAccessMode(context2);
                if (TextUtils.isEmpty(networkAccessMode[0])) {
                    networkAccessMode[0] = DeviceInfo.STR_TYPE_UNKNOWN;
                }
                jSONObject2.put("net", networkAccessMode[0]);
                jSONObject2.put("brand", n.b());
                long a2 = oVar.c.a("smart_ts", 0L);
                if (a2 > 0) {
                    jSONObject2.put("last", a2);
                }
                try {
                    jSONObject = e.a(jSONObject2, "https://ccs.umeng.com/ra", appkey, false);
                } catch (Exception unused4) {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    oVar.a(7200L);
                    return;
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null) {
                    oVar.a(7200L);
                    return;
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("aa");
                if (optJSONObject2 == null) {
                    optJSONObject2 = new JSONObject();
                }
                int optInt = optJSONObject2.optInt("launch", 5);
                o.a aVar = oVar.c;
                aVar.a(aVar.f11594a + com.umeng.socialize.a.a.g, String.valueOf(optInt));
                if (oVar.a() < optInt) {
                    return;
                }
                oVar.a(optJSONObject.optLong(RemoteMessageConst.TTL, 86400L));
                long optLong = optJSONObject.optLong("id", -1L);
                if (optLong <= 0) {
                    return;
                }
                int max = Math.max(optJSONObject2.optInt(com.umeng.ccg.a.s, 300), 100);
                int optInt2 = optJSONObject2.optInt("action", 1);
                int optInt3 = optJSONObject2.optInt("delay");
                if (optInt2 == 1 || optInt2 == 2) {
                    s.a(new a(this, context2, optInt2, max, appkey, optLong), optInt3, TimeUnit.SECONDS);
                }
            } catch (Throwable unused5) {
            }
        }
    }
}
