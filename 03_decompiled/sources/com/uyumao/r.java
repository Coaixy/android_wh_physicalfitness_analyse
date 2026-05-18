package com.uyumao;

import android.content.Context;
import android.os.Build;
import com.cdo.oaps.ad.OapsKey;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.umeng.analytics.pro.bm;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f11597a;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11598a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;

        public a(Context context, int i, int i2, String str) {
            this.f11598a = context;
            this.b = i;
            this.c = i2;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            int i;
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
                    Object a2 = t.a(jSONObject.optString("c"), jSONObject.optString("p"), null, this.f11598a, null);
                    try {
                        if (1 == this.b) {
                            str2 = "2G/3G";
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
                            str2 = "2G/3G";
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
                        int i2 = 0;
                        while (it3.hasNext()) {
                            Object a10 = n.a(a2, (String) it3.next(), 0);
                            if (a10 != null) {
                                p pVar = new p(a2, a10);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("a", pVar.b);
                                jSONObject2.put("p", pVar.f11595a);
                                jSONObject2.put("v", pVar.c);
                                jSONObject2.put("t", pVar.f);
                                String str3 = str;
                                jSONObject2.put(str3, pVar.d);
                                jSONObject2.put("u", pVar.e);
                                jSONArray.put(jSONObject2);
                                i2++;
                                try {
                                    if (jSONArray.length() == this.c) {
                                        arrayList.add(jSONArray);
                                        jSONArray = new JSONArray();
                                    }
                                    str = str3;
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
                        jSONObject3.put(bm.al, UMUtils.getZid(this.f11598a));
                        jSONObject3.put("appkey", this.d);
                        jSONObject3.put("umid", UMUtils.getUMId(this.f11598a));
                        jSONObject3.put("v", SocializeConstants.PROTOCOL_VERSON);
                        jSONObject3.put("sdk_v", "1.1.2");
                        jSONObject3.put("os_v", Build.VERSION.RELEASE);
                        jSONObject3.put("brand", n.b());
                        jSONObject3.put("model", n.c());
                        Object uuid = UUID.randomUUID().toString();
                        jSONObject3.put(Constant.MAP_KEY_UUID, uuid);
                        jSONObject3.put("smart_id", uuid);
                        jSONObject3.put(OapsKey.KEY_SRC, "risk");
                        jSONObject3.put("imei", DeviceConfig.getImeiNew(this.f11598a));
                        try {
                            jSONObject3.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(this.f11598a));
                        } catch (Throwable unused) {
                        }
                        try {
                            jSONObject3.put("idfa", DeviceConfig.getIdfa(this.f11598a));
                        } catch (Throwable unused2) {
                        }
                        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(this.f11598a));
                        jSONObject3.put("pkg", this.f11598a.getPackageName());
                        jSONObject3.put("app_v", UMUtils.getAppVersionName(this.f11598a));
                        jSONObject3.put("board", n.a());
                        try {
                            Locale locale = UMUtils.getLocale(this.f11598a);
                            if (locale != null) {
                                jSONObject3.put("os_lang", locale.getLanguage());
                            }
                        } catch (Throwable unused3) {
                        }
                        jSONObject3.put("c_ts", System.currentTimeMillis());
                        jSONObject3.put(FileDownloadModel.TOTAL, i2);
                        try {
                            jSONObject3.put("os_i", Build.VERSION.SDK_INT);
                            jSONObject3.put("os_t", this.f11598a.getApplicationInfo().targetSdkVersion);
                            jSONObject3.put("grant", n.a(this.f11598a) ? 1 : 0);
                        } catch (Throwable unused4) {
                        }
                        try {
                            jSONObject3.put("os", "Android");
                            Object[] networkAccessMode = DeviceConfig.getNetworkAccessMode(this.f11598a);
                            try {
                                if ("Wi-Fi".equals(networkAccessMode[0])) {
                                    jSONObject3.put(bm.Q, NetworkUtil.NETWORK_TYPE_WIFI);
                                    i = 0;
                                } else {
                                    i = 0;
                                    try {
                                        String str4 = str2;
                                        if (str4.equals(networkAccessMode[0])) {
                                            jSONObject3.put(bm.Q, str4);
                                        } else {
                                            jSONObject3.put(bm.Q, "unknown");
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                }
                                if (!"".equals(networkAccessMode[1])) {
                                    jSONObject3.put("sub_access", networkAccessMode[1]);
                                }
                                jSONObject3.put("display_name", DeviceConfig.getAppName(this.f11598a));
                            } catch (Throwable unused6) {
                                i = 0;
                            }
                        } catch (Throwable unused7) {
                            i = 0;
                        }
                        try {
                            String[] split = r.this.f11597a.optString("sdk").split(",");
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i3 = i; i3 < split.length; i3++) {
                                jSONArray2.put(split[i3]);
                            }
                            jSONObject3.put("sdk", jSONArray2);
                            jSONObject3.put(com.umeng.ccg.a.o, r.this.f11597a.optString(com.umeng.ccg.a.o));
                            jSONObject3.put(com.umeng.ccg.a.p, r.this.f11597a.optString(com.umeng.ccg.a.p));
                            String optString = r.this.f11597a.optString("actionName");
                            JSONArray jSONArray3 = new JSONArray(r.this.f11597a.optString(com.umeng.ccg.a.q));
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(optString, jSONArray3);
                            jSONObject3.put(com.umeng.ccg.a.q, jSONObject4);
                        } catch (Throwable unused8) {
                        }
                        int size = arrayList.size();
                        Iterator it4 = arrayList.iterator();
                        int i4 = i;
                        while (it4.hasNext()) {
                            JSONArray jSONArray4 = (JSONArray) it4.next();
                            i4++;
                            jSONObject3.put(com.umeng.ccg.a.s, i4);
                            jSONObject3.put("batch_num", size);
                            jSONObject3.put("batch_pkg_num", jSONArray4.length());
                            jSONObject3.put("apl", jSONArray4);
                            try {
                                e.a(jSONObject3, com.umeng.socialize.a.a.c, this.d);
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

    public r(JSONObject jSONObject) {
        this.f11597a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f11597a == null) {
            return;
        }
        try {
            Context context = e.f11583a;
            String appkey = UMUtils.getAppkey(context);
            int max = Math.max(this.f11597a.optInt(com.umeng.ccg.a.s, 300), 100);
            int optInt = this.f11597a.optInt("action", 1);
            if (optInt == 1 || optInt == 2) {
                s.a(new a(context, optInt, max, appkey), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }
}
