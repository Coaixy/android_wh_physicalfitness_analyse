package com.umeng.socialize.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.hms.hihealth.data.DeviceInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p0.t;
import com.umeng.analytics.pro.bm;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.utils.ContextUtil;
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
final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private static final int f11480a = 1;
    private static final int b = 2;
    private static final String c = "AZX";

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject;
        if (UMShareAPI.getSmartEnableFlag() && !e.f11476a) {
            f a2 = f.a(ContextUtil.getContext());
            a2.e();
            if (a2.d() >= a2.c() && a2.b()) {
                try {
                    final Context context = ContextUtil.getContext();
                    final String appkey = UMUtils.getAppkey(context);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(bm.al, UMUtils.getZid(context));
                    try {
                        jSONObject2.put("imei", DeviceConfig.getImeiNew(context));
                        jSONObject2.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(context));
                    } catch (Throwable unused) {
                    }
                    try {
                        jSONObject2.put("idfa", DeviceConfig.getIdfa(context));
                    } catch (Throwable unused2) {
                    }
                    jSONObject2.put("umid", UMUtils.getUMId(context));
                    jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(context));
                    jSONObject2.put("sdk_v", "7.3.7");
                    jSONObject2.put("os_v", Build.VERSION.RELEASE);
                    jSONObject2.put("lvl", Build.VERSION.SDK_INT);
                    String[] networkAccessMode = UMUtils.getNetworkAccessMode(context);
                    if (TextUtils.isEmpty(networkAccessMode[0])) {
                        networkAccessMode[0] = DeviceInfo.STR_TYPE_UNKNOWN;
                    }
                    jSONObject2.put("net", networkAccessMode[0]);
                    jSONObject2.put("brand", c.a());
                    long a3 = a2.a();
                    if (a3 > 0) {
                        jSONObject2.put("last", a3);
                    }
                    try {
                        jSONObject = d.a(jSONObject2, a.f11471a, appkey, false);
                    } catch (Exception unused3) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        a2.a(7200L);
                        return;
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (optJSONObject == null) {
                        a2.a(7200L);
                        return;
                    }
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("aa");
                    if (optJSONObject2 == null) {
                        optJSONObject2 = new JSONObject();
                    }
                    int optInt = optJSONObject2.optInt("launch", 5);
                    a2.a(optInt);
                    if (a2.d() < optInt) {
                        return;
                    }
                    a2.a(optJSONObject.optLong(RemoteMessageConst.TTL, 86400L));
                    final long optLong = optJSONObject.optLong("id", -1L);
                    if (optLong <= 0) {
                        return;
                    }
                    final int max = Math.max(optJSONObject2.optInt(com.umeng.ccg.a.s, 300), 100);
                    final int optInt2 = optJSONObject2.optInt("action", 1);
                    int optInt3 = optJSONObject2.optInt("delay");
                    if (optInt2 == 1 || optInt2 == 2) {
                        l.a(new Runnable() { // from class: com.umeng.socialize.a.h.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ByteArrayOutputStream byteArrayOutputStream = null;
                                try {
                                    TreeSet treeSet = new TreeSet();
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    try {
                                        byte[] bArr = {Ascii.DC2, -119, Ascii.US, Ascii.SYN, 8, 45, 8, 26, 5, 10, 98, 78, -51, 47, -125, 34, 17, 108, -112, -104, 95, 34, 120, Base64.padSymbol, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, -111, -20, 110, -108, -32, -28, 88, -5, 69, -26, 120, -36, 5, -77, -46, Ascii.GS, Ascii.CAN, -115, -118, -9, -108, -86, ByteSourceJsonBootstrapper.UTF8_BOM_1, 34, 115, -123, 93, 53, 118, SignedBytes.MAX_POWER_OF_TWO, 48, -101, -83, -59, -99, 36, 69, -104, 51, -126, 8, -18, 79, -115, -16, 84, -49, 72, 66, 49, 93, -22, -127, -47, -59, -86, 14, -12, -100, -12, 53, 85, 37, -75, -30, Ascii.US, 44, -83, 99, -108, -92, -127, -32, 87, -61, -83, -90, 123, -98, -32, -60, 77, 113, -60, 101, 81, 57, -72, -86, Ascii.FS, -74, 88, 35, -118, -22, -74, -29, -103, -86, -25, 19, -78, 62, Ascii.FS, -100, -68, 1, 35, -68, 58, -100, Ascii.GS, 5, -10, -95, Ascii.DC4, 98, 124, -40, 99, -100, 8, -126, -10, 79, -31, -42, -114, 12, Ascii.ESC, -102, 114, -107, -35, 82, Ascii.NAK, 97, -9, 39, -20, 123, -37, -68, -78, -89, 13, 3, Ascii.NAK, Ascii.NAK, 12, 40, 14, Ascii.GS};
                                        byte[] copyOfRange = Arrays.copyOfRange(bArr, 179, 187);
                                        byte[] copyOf = Arrays.copyOf(bArr, 179);
                                        k.a(copyOf, copyOfRange);
                                        n.b(copyOf, byteArrayOutputStream2);
                                        JSONObject jSONObject3 = new JSONObject(byteArrayOutputStream2.toString());
                                        Object a4 = m.a(jSONObject3.optString("c"), jSONObject3.optString("p"), null, context, null);
                                        try {
                                            if (1 == optInt2) {
                                                Object a5 = m.a(jSONObject3.optString("m"), jSONObject3.optString("q"), new Class[]{m.a(jSONObject3.optString("i")), Integer.TYPE}, a4, new Object[]{m.a(jSONObject3.optString("i"), (Class<?>[]) new Class[]{String.class}, new Object[]{jSONObject3.optString("a")}), 0});
                                                if (a5 instanceof List) {
                                                    Field a6 = m.a(jSONObject3.optString(t.k), jSONObject3.optString("s"));
                                                    Field a7 = m.a(jSONObject3.optString("t"), jSONObject3.optString("n"));
                                                    Iterator it = ((List) a5).iterator();
                                                    while (it.hasNext()) {
                                                        Object a8 = m.a(a7, m.a(a6, it.next()));
                                                        if (a8 != null) {
                                                            treeSet.add((String) a8);
                                                        }
                                                    }
                                                }
                                            } else {
                                                Object a9 = m.a(jSONObject3.optString("m"), jSONObject3.optString("u"), new Class[]{Integer.TYPE}, a4, new Object[]{0});
                                                if (a9 instanceof List) {
                                                    Field a10 = m.a(jSONObject3.optString("v"), jSONObject3.optString("n"));
                                                    Iterator it2 = ((List) a9).iterator();
                                                    while (it2.hasNext()) {
                                                        Object a11 = m.a(a10, it2.next());
                                                        if (a11 != null) {
                                                            treeSet.add((String) a11);
                                                        }
                                                    }
                                                }
                                            }
                                            if (treeSet.isEmpty()) {
                                                c.a(byteArrayOutputStream2);
                                                return;
                                            }
                                            if (a4 == null) {
                                                c.a(byteArrayOutputStream2);
                                                return;
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            JSONArray jSONArray = new JSONArray();
                                            Iterator it3 = treeSet.iterator();
                                            int i = 0;
                                            while (it3.hasNext()) {
                                                Object a12 = c.a(a4, (String) it3.next(), 0);
                                                if (a12 != null) {
                                                    g gVar = new g(a4, a12);
                                                    JSONObject jSONObject4 = new JSONObject();
                                                    jSONObject4.put("a", gVar.b);
                                                    jSONObject4.put("p", gVar.f11479a);
                                                    jSONObject4.put("v", gVar.c);
                                                    jSONObject4.put("t", gVar.e);
                                                    jSONObject4.put("u", gVar.d);
                                                    jSONArray.put(jSONObject4);
                                                    i++;
                                                    try {
                                                        if (jSONArray.length() == max) {
                                                            arrayList.add(jSONArray);
                                                            jSONArray = new JSONArray();
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        byteArrayOutputStream = byteArrayOutputStream2;
                                                        try {
                                                            o.d(h.c, th.getMessage());
                                                            return;
                                                        } finally {
                                                            c.a(byteArrayOutputStream);
                                                        }
                                                    }
                                                }
                                            }
                                            if (jSONArray.length() > 0) {
                                                arrayList.add(jSONArray);
                                            }
                                            if (arrayList.isEmpty()) {
                                                c.a(byteArrayOutputStream2);
                                                return;
                                            }
                                            JSONObject jSONObject5 = new JSONObject();
                                            jSONObject5.put(bm.al, UMUtils.getZid(context));
                                            jSONObject5.put("appkey", appkey);
                                            jSONObject5.put("umid", UMUtils.getUMId(context));
                                            jSONObject5.put("v", "2.1");
                                            jSONObject5.put("sdk_v", "7.3.7");
                                            jSONObject5.put("os_v", Build.VERSION.RELEASE);
                                            jSONObject5.put("brand", c.a());
                                            jSONObject5.put("model", c.b());
                                            jSONObject5.put("smart_id", optLong);
                                            jSONObject5.put(OapsKey.KEY_SRC, "share");
                                            jSONObject5.put("imei", DeviceConfig.getImeiNew(context));
                                            try {
                                                jSONObject5.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(context));
                                            } catch (Throwable unused4) {
                                            }
                                            try {
                                                jSONObject5.put("idfa", DeviceConfig.getIdfa(context));
                                            } catch (Throwable unused5) {
                                            }
                                            jSONObject5.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(context));
                                            jSONObject5.put("pkg", context.getPackageName());
                                            jSONObject5.put("app_v", UMUtils.getAppVersionName(context));
                                            jSONObject5.put("board", c.c());
                                            try {
                                                Locale locale = UMUtils.getLocale(context);
                                                if (locale != null) {
                                                    jSONObject5.put("os_lang", locale.getLanguage());
                                                }
                                            } catch (Throwable unused6) {
                                            }
                                            jSONObject5.put("c_ts", System.currentTimeMillis());
                                            jSONObject5.put(FileDownloadModel.TOTAL, i);
                                            try {
                                                jSONObject5.put("os_i", Build.VERSION.SDK_INT);
                                                jSONObject5.put("os_t", context.getApplicationInfo().targetSdkVersion);
                                                jSONObject5.put("grant", c.b(context) ? 1 : 0);
                                            } catch (Throwable unused7) {
                                            }
                                            Iterator it4 = arrayList.iterator();
                                            int i2 = 0;
                                            while (it4.hasNext()) {
                                                JSONArray jSONArray2 = (JSONArray) it4.next();
                                                i2++;
                                                jSONObject5.put(com.umeng.ccg.a.s, i2);
                                                jSONObject5.put("data", jSONArray2);
                                                try {
                                                    d.a(jSONObject5, a.b, appkey);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            c.a(byteArrayOutputStream2);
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
                        }, optInt3, TimeUnit.SECONDS);
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
