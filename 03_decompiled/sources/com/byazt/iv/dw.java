package com.byazt.iv;

import android.content.Context;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import com.byazt.tmb.wg;
import com.byazt.ze.st;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.open.SocialConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dw {
    public static volatile st.InterfaceC0328st eb = null;
    public static int ix = 1;
    public static int k = 300;
    public static int l = 2;
    public static int st;

    @com.byazt.od.st(st = {0, 1, 111, 958})
    public static class st implements st.ix {
        @Override // com.byazt.ze.st.ix
        public long getArmorFlags() {
            return eb.ix();
        }

        @Override // com.byazt.ze.st.ix
        public void reportSoftDecData(String str, JSONObject jSONObject) {
            if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
                return;
            }
            dw.st(jSONObject.toString(), str);
        }

        @Override // com.byazt.ze.st.ix
        public void setCryptInitStatus(long j, boolean z) {
            com.byazt.vl.ax.st().st(10001, j, Boolean.valueOf(z), (String) null);
        }
    }

    public static boolean dm() {
        String e = com.byazt.hv.jf.ix().e();
        try {
            com.byazt.ze.st ix2 = ix();
            if (ix2 != null) {
                return ix2.detectHostLocalIp(e);
            }
            return false;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return false;
        }
    }

    public static void eb() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray k2 = k();
            if (k2.length() > 0) {
                jSONObject.put("usb", k2);
            }
            JSONObject jSONObject2 = new JSONObject();
            ClassLoader classLoader = Class.forName("com.bytedance.sdk.openadsdk.TTFileProvider").getClassLoader();
            if (classLoader != null) {
                jSONObject2.put("loader", classLoader.getClass().getName());
                Class<? super Object> superclass = classLoader.getClass().getSuperclass();
                while (true) {
                    if (superclass == null || superclass.getName().equals("java.lang.Object")) {
                        break;
                    }
                    if (superclass.getName().equals("dalvik.system.BaseDexClassLoader")) {
                        st(classLoader, superclass, jSONObject2);
                        break;
                    }
                    superclass = superclass.getSuperclass();
                }
            }
            jSONObject.put(SessionDescription.ATTR_CONTROL, jSONObject2);
        } catch (Throwable unused) {
        }
        if (jSONObject.length() > 0) {
            st(jSONObject.toString(), "pangle_check");
        }
    }

    public static com.byazt.ze.st ix() {
        return (com.byazt.ze.st) com.byazt.zx.l.st("armor_service");
    }

    public static JSONArray k() {
        UsbAccessory[] accessoryList = ((UsbManager) com.byazt.hv.jf.getContext().getSystemService("usb")).getAccessoryList();
        JSONArray jSONArray = new JSONArray();
        if (accessoryList != null) {
            for (UsbAccessory usbAccessory : accessoryList) {
                if (usbAccessory != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("manufacturer", usbAccessory.getManufacturer());
                        jSONObject.put("model", usbAccessory.getModel());
                        jSONObject.put(SocialConstants.PARAM_APP_DESC, usbAccessory.getDescription());
                        jSONObject.put(ContentProviderManager.PROVIDER_URI, usbAccessory.getUri());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void l() {
        com.byazt.ze.st ix2 = ix();
        if (ix2 != null) {
            ix2.initPglArmorCallApi(new st());
        }
    }

    public static void lg() {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.dw.3
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                com.byazt.ze.st ix2 = dw.ix();
                jSONObject.put("board", Build.BOARD + "#" + ix2.pglArmorCallApi2getProperty("ro.product.board", "unknown"));
                jSONObject.put("model", Build.MODEL + "#" + ix2.pglArmorCallApi2getProperty("ro.product.model", "unknown"));
                jSONObject.put("os_version", Build.VERSION.RELEASE + "#" + ix2.pglArmorCallApi2getProperty("ro.build.version.release", "unknown"));
                jSONObject.put("vendor", Build.MANUFACTURER + "#" + ix2.pglArmorCallApi2getProperty("ro.product.manufacturer", "unknown"));
                jSONObject.put(a.k, Build.DISPLAY + "#" + ix2.pglArmorCallApi2getProperty("ro.build.display.id", "unknown"));
                jSONObject.put("compiling_time", Build.TIME + "#" + (Long.parseLong(ix2.pglArmorCallApi2getProperty("ro.build.date.utc", "-1")) * 1000));
                return com.byazt.ir.ix.ix().st("pangle_build_pick").ix(jSONObject.toString());
            }
        }, "pangle_build_pick");
    }

    public static String m() {
        wg v = v();
        com.byazt.khm.st.st().st(v);
        if (v != null) {
            String wgVar = v.toString();
            if (!TextUtils.isEmpty(wgVar)) {
                return wgVar;
            }
        }
        return null;
    }

    public static void mi() {
        String[] zo = com.byazt.hv.jf.ix().zo();
        if (zo == null || zo.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : zo) {
            try {
                Class.forName(str);
                arrayList.add(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        if (arrayList.size() > 0) {
            st(arrayList);
        }
    }

    public static String re() {
        try {
            return ix().getSoftChara();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return st(th);
        }
    }

    public static void sl() {
        Context context = com.byazt.hv.jf.getContext();
        if (context != null) {
            JSONObject jSONObject = new JSONObject();
            com.byazt.ue.l st2 = com.byazt.ue.l.st(context);
            try {
                jSONObject.put("access_perm", com.byazt.ixa.ix.st(context, com.kuaishou.weapon.p0.g.b));
                jSONObject.put("change_perm", com.byazt.ixa.ix.st(context, "android.permission.CHANGE_NETWORK_STATE"));
                jSONObject.put("sim", com.byazt.ue.eb.st());
                jSONObject.put("network", st2.st());
                st(jSONObject.toString(), "uaid_info");
            } catch (Throwable unused) {
            }
        }
    }

    public static void st() {
        m();
        re();
        if (com.byazt.hv.jf.ix().uj()) {
            mi();
            eb();
            lg();
            sl();
        }
    }

    public static String t() {
        com.byazt.ze.st ix2 = ix();
        return ix2 != null ? ix2.getArchEnv() : "";
    }

    public static wg v() {
        try {
            if (!com.byazt.hv.jf.ix().zg()) {
                return null;
            }
            wg st2 = com.byazt.mu.st.st(com.byazt.hv.jf.getContext()).st();
            if (st2 != null) {
                return st2;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ix(JSONObject jSONObject) {
        com.byazt.ad.l lVar;
        if (jSONObject == null || com.byazt.hv.jf.st(10003) == null || (lVar = (com.byazt.ad.l) com.byazt.zx.l.st("pitaya")) == null || !lVar.isPitayaInitSuccess()) {
            return;
        }
        lVar.isPitayaEnvAvailable();
        lVar.runTask("antispam_handhold", jSONObject, new com.byazt.ad.dm() { // from class: com.byazt.iv.dw.5
            @Override // com.byazt.ad.dm
            public PluginValueSet st(int i, com.byazt.ad.lg lgVar) {
                com.byazt.kz.ix l2 = lgVar.l();
                if (l2 == null) {
                    return null;
                }
                PluginValueSet k2 = l2.k();
                if (!l2.st() || k2 == null) {
                    return null;
                }
                JSONObject jSONObject2 = (JSONObject) k2.objectValue(2, JSONObject.class);
                if (jSONObject2 != null) {
                    try {
                        JSONArray jSONArray = jSONObject2.getJSONArray("probability");
                        com.byazt.ze.st ix2 = dw.ix();
                        if (jSONArray.length() == 1 && ix2 != null) {
                            ix2.softDecTool2ua(jSONArray.optDouble(0), System.currentTimeMillis());
                        }
                    } catch (JSONException unused) {
                    }
                }
                return k2;
            }
        });
    }

    private static void st(ClassLoader classLoader, Class<?> cls, JSONObject jSONObject) throws Exception {
        Field declaredField = cls.getDeclaredField("pathList");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(classLoader);
        if (obj != null) {
            Field declaredField2 = obj.getClass().getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            Object[] objArr = (Object[]) declaredField2.get(obj);
            if (objArr != null) {
                jSONObject.put(OapsKey.KEY_SIZE, objArr.length);
                StringBuilder sb = new StringBuilder();
                for (Object obj2 : objArr) {
                    Field declaredField3 = obj2.getClass().getDeclaredField("dexFile");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(obj2);
                    if (obj3 != null && !obj3.toString().startsWith("/data/app")) {
                        sb.append(obj3);
                        sb.append(";");
                    }
                }
                jSONObject.put("dexPathList", sb);
            }
        }
    }

    public static void st(final String str, final String str2) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.dw.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() {
                return com.byazt.ir.ix.ix().st(str2).ix(str);
            }
        }, str2);
    }

    public static void st(MotionEvent motionEvent) {
        try {
            ix().pglArmorCallApi2c(motionEvent);
        } catch (Throwable unused) {
        }
    }

    public static String st(String str, long j, int i, boolean z) {
        try {
            return ix().pglArmorCallApi2ccc(str, j, i, z);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void st(long j, int i) {
        try {
            ix().pglArmorCallApi2src(j, i);
        } catch (Throwable unused) {
        }
    }

    public static int st(String str) {
        int i = st;
        if (str != null && !str.isEmpty()) {
            int indexOf = str.indexOf(BundleUtil.UNDERLINE_TAG);
            if (indexOf <= 0) {
                return l;
            }
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 1);
            int indexOf2 = substring2.indexOf(BundleUtil.UNDERLINE_TAG);
            if (indexOf2 <= 0) {
                return l;
            }
            String substring3 = substring2.substring(0, indexOf2);
            String substring4 = substring2.substring(indexOf2 + 1);
            long longValue = Long.valueOf(substring).longValue() - Long.valueOf(substring3).longValue();
            try {
                com.byazt.ze.st ix2 = ix();
                if (ix2 != null) {
                    if (!ix2.signVerifyMD5withRSA(substring3 + BundleUtil.UNDERLINE_TAG + com.byazt.hv.f.l(), substring4)) {
                        return l;
                    }
                }
                if (Math.abs(longValue) > k) {
                    i = ix;
                }
                return i;
            } catch (Throwable unused) {
                return st;
            }
        }
        return l;
    }

    public static String st(Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stts", 3);
            jSONObject.put("exception:", th.toString());
            jSONObject.put("stacktrace:", Arrays.toString(th.getStackTrace()));
            jSONObject.put("cause:", String.valueOf(th.getCause()));
            return Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 0);
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
            return "eyJzdHRzIjozfQ==";
        }
    }

    private static void st(final List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.dw.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("clz", list.toString());
                return com.byazt.ir.ix.ix().st("pangle_clz_found").ix(jSONObject.toString());
            }
        }, "pangle_clz_found");
    }

    public static void st(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.dw.4
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st("har_automatic").ix(jSONObject.toString());
            }
        }, "har_automatic");
    }

    public static void st(int i, final int i2) {
        final com.byazt.ze.st ix2 = ix();
        if (ix2 == null || ix2.getArmorContext() == null || !com.byazt.hv.dm.iy().eb() || !ix2.enableSetHARSensorCallBack(i)) {
            return;
        }
        if (eb == null) {
            eb = new st.InterfaceC0328st() { // from class: com.byazt.iv.dw.6
                @Override // com.byazt.ze.st.InterfaceC0328st
                public void reportSensorData(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        try {
                            jSONObject.put(a.InterfaceC0463a.hnadsd, i2);
                        } catch (JSONException unused) {
                        }
                        dw.ix(jSONObject);
                        dw.st(jSONObject);
                    }
                }
            };
            ix2.setHARSensorCallBack(eb);
        }
        com.byazt.id.mi.ix(new com.byazt.id.lg("har") { // from class: com.byazt.iv.dw.7
            @Override // java.lang.Runnable
            public void run() {
                ix2.registerHarSensors();
            }
        });
    }
}
