package com.byazt.nt;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.cjq.t;
import com.byazt.cjq.v;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.IZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.heytap.mcssdk.constant.b;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ai;
import com.igexin.push.config.c;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1028, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static volatile BaseDexClassLoader k;
    public static volatile TTPluginListener sl;
    public final Context lg;
    public static final String st = "next" + File.separator;
    public static final HashMap<String, TTPluginListener> ix = new HashMap<>();
    public static final HashMap<String, Handler> l = new HashMap<>();
    public static volatile lg eb = null;
    public final CountDownLatch re = new CountDownLatch(1);
    public volatile boolean mi = false;
    public volatile String dm = "none";
    public JSONObject m = new JSONObject();
    public EventListener v = null;

    @com.byazt.od.st(st = {0, 1, 1028, 51})
    public static final class ix implements IZeusLogger {
        private ix() {
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void e(String str, String str2, Throwable th) {
            com.byazt.ip.re.eb(str, str2, th);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void i(String str, String str2) {
            com.byazt.ip.re.l(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void v(String str, String str2) {
            com.byazt.ip.re.st(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2) {
            com.byazt.ip.re.k(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2, Throwable th) {
            com.byazt.ip.re.k(str, str2, th);
        }
    }

    @com.byazt.od.st(st = {0, 1, 1028, ai.s})
    public static final class st {
        public String eb;
        public int k;
        public String l;
        public String mi;
        public int re;
        public String st = "";
        public File ix = null;
        public int lg = 0;
        public int m = Integer.MAX_VALUE;
        public List<String> dm = null;

        public boolean st() {
            return this.re == 3;
        }
    }

    private lg(Context context) {
        this.lg = context.getApplicationContext();
        try {
            GlobalParam.getInstance().closeHookHuaweiOnInit(true);
        } catch (Throwable th) {
            com.byazt.ip.re.k("TTPluginManager", "Unexpected error for closeHookHuaweiOnInit.", th);
        }
        ix(context.getApplicationContext());
        Plugin plugin = Zeus.getPlugin("com.byted.pangle");
        if (plugin != null) {
            plugin.setApiBridge(com.byazt.sm.k.st());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static st eb(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return st(new JSONObject(str));
        } catch (JSONException unused) {
            com.byazt.ip.re.eb("TTPluginManager", "Invalid plugin info:" + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        Plugin plugin = Zeus.getPlugin(str, false);
        try {
            if (plugin.mClassLoader != null) {
                TTAdSdk.getAdManager().register(com.byazt.n.l.st(3).st(0, 1).st(1, str).st(2, plugin.mClassLoader).ix().sparseArray());
            }
        } catch (Throwable th) {
            com.byazt.ip.re.ix("TTPluginManager", "initPluginService failed in " + str, th);
        }
    }

    private void ix(Context context) {
        try {
            com.byazt.flx.eb.st(new com.byazt.cjq.re() { // from class: com.byazt.nt.lg.1
                @Override // com.byazt.cjq.re
                public void ix(Runnable runnable) {
                    com.byazt.gc.st.st().l().execute(runnable);
                }

                @Override // com.byazt.cjq.re
                public void l(Runnable runnable) {
                    new Handler(Looper.getMainLooper()).post(runnable);
                }

                @Override // com.byazt.cjq.re
                public void st(Runnable runnable) {
                    com.byazt.gc.st.st().l().execute(runnable);
                }
            });
            com.byazt.xl.st stVar = new com.byazt.xl.st() { // from class: com.byazt.nt.lg.2
                @Override // com.byazt.xl.st
                public void st(String str, JSONObject jSONObject) {
                    if ("load_finish".equals(str) && jSONObject != null && "com.byted.pangle".endsWith(jSONObject.optString("plugin_package_name"))) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("duration", jSONObject.opt("duration"));
                            jSONObject2.put("message", jSONObject.opt("message"));
                            lg.this.m.put("zeus", jSONObject2);
                        } catch (Exception e) {
                            com.byazt.ip.re.st(e);
                        }
                    }
                    if (TTAdSdk.isInitSuccess()) {
                        re.st(str, jSONObject);
                    } else {
                        re.ix(str, jSONObject);
                    }
                }

                @Override // com.byazt.xl.st
                public void st(String str, String str2) {
                    eb.st(str, str2);
                }
            };
            com.byazt.flx.eb.st(new com.byazt.cjq.re() { // from class: com.byazt.nt.lg.3
                @Override // com.byazt.cjq.re
                public void ix(Runnable runnable) {
                    com.byazt.gc.st.st().l().execute(runnable);
                }

                @Override // com.byazt.cjq.re
                public void l(Runnable runnable) {
                    new Handler(Looper.getMainLooper()).post(runnable);
                }

                @Override // com.byazt.cjq.re
                public void st(Runnable runnable) {
                    com.byazt.gc.st.st().l().execute(runnable);
                }
            });
            GlobalParam globalParam = GlobalParam.getInstance();
            globalParam.setReporter(stVar);
            globalParam.setCheckPermission(false);
            globalParam.setDownloadDir(l(context));
            globalParam.setLogger(new ix());
            globalParam.setSignature("com.byted.pangle", "MIIDfTCCAmWgAwIBAgIEfRwYPjANBgkqhkiG9w0BAQsFADBvMQswCQYDVQQGEwJDTjEQMA4GA1UECBMHQmVpamluZzEQMA4GA1UEBxMHQmVpamluZzESMBAGA1UEChMJQnl0ZURhbmNlMQ8wDQYDVQQLEwZQYW5nbGUxFzAVBgNVBAMTDkNodWFuIFNoYW4gSmlhMB4XDTIxMTEwODA2MjQzOVoXDTQ2MTEwMjA2MjQzOVowbzELMAkGA1UEBhMCQ04xEDAOBgNVBAgTB0JlaWppbmcxEDAOBgNVBAcTB0JlaWppbmcxEjAQBgNVBAoTCUJ5dGVEYW5jZTEPMA0GA1UECxMGUGFuZ2xlMRcwFQYDVQQDEw5DaHVhbiBTaGFuIEppYTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAIBKeRL+4mfCn1SLYv6OemfwwItkjlLPyqOEugkV6lanFTcZgLwEl5LIkL0y28UncPtMX1Mii6DzCdJ/plw7S9+RT/hYDneu339IKWojaU2qai/5FokHlQ0MMnYl5yry00ghVPsl1u+03cQA2ZnjIMiFhrBJpQzHt7IYvq2aEEMBcY8uT7iFoBI848e1mL1joVS2z02C3NliP7ZNARkXH+rTQAlCJulT5IZk+V/PTaKqzgNrkhsKh0/tBmU7m8u79x/xpgGsE19H18AgS4P/9/MDCRe2Z35boZeccaUy2MXCwv3djzUcDk3rRzQPYzdpyyRnrFMuhiKesc5VHgUMs9kCAwEAAaMhMB8wHQYDVR0OBBYEFENENrNWGzc2WhxdvhoMDs57U70zMA0GCSqGSIb3DQEBCwUAA4IBAQAHqDCrmvyBBmIGXwuL1rwS/Qv9ZJIZykBIaNMm+H1IfitCl4yXd9N2n+PjE0UZtxZ21UZOt9wAr+RFiSl5YRXqpt7WLARTy4YW3RiQ+wiL7bshzeSYBoSiC427Bfeq0WjwY0/jHlr8uouppyJOz++6U9hrYX2EW/6UjH5XlWiKQJ6b2ZzPcP8Xpg/TJn4tWvXJP6jw9kRRP2GmMttY78leWQst2QEZILmWJubXRLPj9O+qx2uP9oGTD4sc1vb9hzkOHBIHzGaalqLFbbGaeFpLFHoGTsnOfPTwUVKDZYmxbkcmR1bp7eYOW+nSQNMLn0FjDewZl5l37Sa/gz0WVHon");
            globalParam.setSignature("com.byted.csj.ext", "MIIDezCCAmOgAwIBAgIENkE1KDANBgkqhkiG9w0BAQsFADBtMQswCQYDVQQGEwI4NjEQMA4GA1UECBMHYmVpamluZzEQMA4GA1UEBxMHYmVpamluZzESMBAGA1UEChMJYnl0ZWRhbmNlMRIwEAYDVQQLEwlieXRlZGFuY2UxEjAQBgNVBAMTCWJ5dGVkYW5jZTAgFw0yMjExMDIwODI3MzlaGA8yMDUwMDMyMDA4MjczOVowbTELMAkGA1UEBhMCODYxEDAOBgNVBAgTB2JlaWppbmcxEDAOBgNVBAcTB2JlaWppbmcxEjAQBgNVBAoTCWJ5dGVkYW5jZTESMBAGA1UECxMJYnl0ZWRhbmNlMRIwEAYDVQQDEwlieXRlZGFuY2UwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCc9Z2F3xxOMX1qTXMy2aPmS9OSkqrp8C8bHwS1hkNVR4umKREuqOn73INNo+R706jaCVnlPwxDwWjtX6H74DE4CveivyM9f2wNC3yIyDW+5j7lW/keTQcOlGLDEJQv4O/6FbB/jNU6epjyNaNIZhgZcvTpgaSixbdyHzRTFmvMh+WovdVK/J9LnHOQ+pmPZj7NB6MQRGMUrPEotLHQca3cmnLrnPAaZQaVoaFE9lOt9syyqEuf361SprNIGDtbkJuX3EqV/QOKWFwZX94IS7ZGSvfyCojcD4kaUSbaSoZC7zEuBb7l69g+ZMrJ/v6wkm01wxsNNssUwF7k6Sp0zubbAgMBAAGjITAfMB0GA1UdDgQWBBSxk+gVdDco1dP65hP67qoKNlMEYDANBgkqhkiG9w0BAQsFAAOCAQEAfosExl/AYEbS2xqHBTHa28cvnp/SElUQuzW6aWLqkfk9cxmFSI/euUV3/eB8RN+U2X47Y05u6+XUxTv0tSSEtyXNawm0qWH8jkR4gZY38YqBChKjhea668oT5X3Uocrw7SYXO/BfI8SKPa0uI/U8Cyl3uctbmmq/pPUkd3mKAy+HgyJoThD6K0oyiADlygngUMVTv6Uvid4qPj/bBnxI+LvVeX4l1dxGqWkiafQW9sz+RbFdge3X2XsSH4eo01BsCwOYEv1lHO2FrbAtFNpnIsSqrERdFaAJZ3tlJmg9bA03png8A2AajEjkhaOhduJB8zkSlvHNpoQMIAS9WtkG/w==");
            globalParam.setSignature("com.byted.live.lite", "MIIDSTCCAjGgAwIBAgIEaLy5tzANBgkqhkiG9w0BAQsFADBVMQswCQYDVQQGEwIxMTEMMAoGA1UECBMDMTExMQ4wDAYDVQQHEwUxMTExMTEMMAoGA1UEChMDMTExMQwwCgYDVQQLEwMxMTExDDAKBgNVBAMTAzExMTAeFw0yMDEyMDMxMjQyMTJaFw00NTExMjcxMjQyMTJaMFUxCzAJBgNVBAYTAjExMQwwCgYDVQQIEwMxMTExDjAMBgNVBAcTBTExMTExMQwwCgYDVQQKEwMxMTExDDAKBgNVBAsTAzExMTEMMAoGA1UEAxMDMTExMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA45E52YdkJm4gPCXZq7KDoM1h6pgSswllC/CwDOmh8pDGvX4ROaYP1vr2biRlXMHg7G0iXpxWVdlTtx+4QFd3dC+cGJQk0f6apGo2n2RpMA0zIsSf0VO1a3GjWLei5INo+4RDdciqJ4jfsoqBIjZETRkky+UU4eO/oyrAwOu4KdMln3Bg3u7eHWU4kMFrXxrRruT3Q/9gzlO90yQa0CZPWVDrk6cGJtJwJGhWm+62S3U8D26HE++eGP7ve83QBDGtKqx7HpCAFWUiYBgXGq12H0amQDkKcPcr/EFCaBlombSgkN0t6zBX80m+wcUPC75IBTmMV/DT2dXcgjZ2I1JSCQIDAQABoyEwHzAdBgNVHQ4EFgQUPDyIeKI0KhZFPHyn36gMMIYrpukwDQYJKoZIhvcNAQELBQADggEBAHkl0DoCRwn+XKsDJE+wGMpBBqUDzL6DSOnJx4SNqb7YZZU0ThcDK7jY4If3QRkvMio6ODrVZc2U/m/Tc3VeMk5h2W2UZRUWHNH3k9Xe0720uL20ZeH2Y6IG4L5HG8kIbTbFtX3gJpPG/xAcez+CzyCFLWQAZt1N+csG0syWkXJ0Nryq8VrgSCyCXD1KzFxrOe+65wtu50Vi68Vlbk7BZe/G8Qm0RhKmxq5BPMBJ4uY3be+03Ba5qC//o1XQHOEAjrJKXcN5wqHdFZTkmuxVyIPogZOzx4JlNl0zOrYGDJxp7aZfKF9FkXQyF7x0Ns3mZEtjx/+flXRzAAU9MDhPr/0=");
            Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.byazt.nt.lg.4
                @Override // com.bytedance.pangle.ZeusPluginStateListener
                public void onPluginStateChange(String str, int i, Object... objArr) {
                    com.byazt.ip.re.ix("TTPluginManager", str + " state changed, " + i);
                    if (i != 9 || TextUtils.equals(str, "com.byted.pangle")) {
                        return;
                    }
                    lg.this.k(str);
                }
            });
            Zeus.setDecodeCallback(new v() { // from class: com.byazt.nt.lg.5
                @Override // com.byazt.cjq.v
                public String st(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String optString = jSONObject.optString("cypher");
                        String optString2 = jSONObject.optString("message");
                        if (!TextUtils.equals(optString, "3") || TextUtils.isEmpty(optString2)) {
                            return null;
                        }
                        return com.byazt.ee.ix.ix(optString2);
                    } catch (Throwable th) {
                        com.byazt.ip.re.ix("TTPluginManager", "dex plugin decode throw error ".concat(String.valueOf(th)));
                        return null;
                    }
                }
            });
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isDexPlugin", 1);
                jSONObject.put("apiVersionCode", 1000);
                jSONObject.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, "com.byted.mixed");
                jSONObject.put("hostPackageName", "com.byted.pangle");
                jSONObject.put("minPluginVersion", 1000);
                jSONObject.put("maxPluginVersion", 999999999);
                jSONObject.put("internalPath", "");
                jSONObject.put("internalVersionCode", -1);
                jSONObject.put(b.z, "");
                jSONObject.put("appSecretKey", "");
                Zeus.addPackageDexManager("com.byted.mixed", jSONObject);
            } catch (Throwable th) {
                com.byazt.ip.re.ix("TTPluginManager", "init dex plugin config throw error " + th);
            }
            globalParam.closeBgDex2oat(true);
            Zeus.init((Application) context);
            Zeus.registerPluginInstallListener(new t() { // from class: com.byazt.nt.lg.6
                @Override // com.byazt.cjq.t
                public void st(String str, int i, String str2) {
                    if (i == 7) {
                        lg.this.ix(str, i);
                        return;
                    }
                    if (i == 6) {
                        lg.this.ix(str, i);
                        if (lg.this.v == null || !"com.byted.pangle".equals(str)) {
                            com.byazt.ip.re.ix("TTPluginManager", "no main pl");
                        } else {
                            lg.this.v.onEvent(0, com.byazt.n.ix.st().st(true).ix());
                        }
                    }
                }
            });
            this.mi = true;
        } catch (Throwable th2) {
            com.byazt.ip.re.k("TTPluginManager", "Unexpected error for init zeus.", th2);
            this.dm = th2.getMessage();
        }
        PluginManager pluginManager = PluginManager.getInstance();
        pluginManager.registerPlugin("{apiVersionCode:7421,packageName:com.byted.pangle,minPluginVersion:7421,internalPath:'',internalVersionCode:7421}");
        pluginManager.registerPlugin("{apiVersionCode:999,packageName:com.byted.csj.ext,minPluginVersion:1000,maxPluginVersion:999999999,internalPath:'',internalVersionCode:-1,appKey:'',appSecretKey:''}");
        pluginManager.registerPlugin("{apiVersionCode:2114,packageName:com.byted.live.lite,minPluginVersion:211400,maxPluginVersion:999999,isSupportLibIsolate:true}");
    }

    private static File l(Context context) {
        return new File(com.byazt.nt.ix.st(context, "tt_pangle_bykv_file", 0), st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(String str, int i) {
        com.byazt.ip.re.k("TTPluginManager", "plugin update failed");
        Bundle bundle = new Bundle();
        bundle.putInt("code", i);
        TTPluginListener tTPluginListener = ix.get(str);
        if (tTPluginListener != null) {
            tTPluginListener.onPluginListener(1001, null, null, bundle);
        }
    }

    public static lg st(Context context) {
        if (eb == null) {
            synchronized (lg.class) {
                try {
                    if (eb == null) {
                        eb = new lg(context);
                    }
                } finally {
                }
            }
        }
        return eb;
    }

    private static boolean k(Context context) {
        File l2 = l(context);
        return l2.exists() && l2.listFiles().length != 0;
    }

    @com.byazt.od.st(st = {0, 1, 1028, 1346})
    public static final class l implements Serializable, Function<SparseArray<Object>, Object> {
        @Override // java.util.function.Function
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            if (sparseArray == null) {
                return null;
            }
            ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
            int intValue = ix.intValue(-99999987);
            SparseArray sparseArray2 = (SparseArray) ix.objectValue(-99999979, SparseArray.class);
            if (sparseArray2 == null) {
                return null;
            }
            ValueSet ix2 = com.byazt.n.l.st((SparseArray<Object>) sparseArray2).ix();
            return st(intValue, com.byazt.n.ix.st().st(ix2.intValue(-999900)).st(ix2.stringValue(-999901)).st(ix2.booleanValue(-999903)).st(com.byazt.n.l.st((SparseArray<Object>) ix2.objectValue(-999902, SparseArray.class)).ix()).ix());
        }

        public SparseArray<Object> st(int i, Result result) {
            com.byazt.n.l st = com.byazt.n.l.st();
            if (i == 1) {
                eb.st("plugin_download", "plugin update start");
                ValueSet values = result.values();
                if (values == null) {
                    eb.st("plugin_download", "valueSet empty");
                    return null;
                }
                String stringValue = values.stringValue(3);
                int code = result.code();
                if (result.isSuccess()) {
                    st eb = lg.eb(values.stringValue(2));
                    if (eb != null && !TextUtils.isEmpty(eb.l)) {
                        eb.st("plugin_download", "plugin update received: " + eb.l);
                        com.byazt.ip.re.k("TTPluginManager", "plugin update received: " + eb.l);
                        if (eb.st()) {
                            eb.st("plugin_download", "plugin revert " + eb.l);
                            Zeus.unInstallPlugin(eb.l);
                        } else {
                            st(eb);
                            eb.st("plugin_download", "plugin install");
                            if (lg.ix(eb)) {
                                st.st(4, true);
                            }
                        }
                    } else {
                        eb.st("plugin_download", "plugin update received with invalid config");
                        com.byazt.ip.re.k("TTPluginManager", "plugin update received with invalid config");
                        return null;
                    }
                } else {
                    eb.st("plugin_download", "plugin update received failed");
                    com.byazt.ip.re.k("TTPluginManager", "plugin update received failed");
                    lg.l(stringValue, code);
                    return null;
                }
            }
            return st.ix().sparseArray();
        }

        private void st(st stVar) {
            try {
                if (TextUtils.isEmpty(stVar.l) || !stVar.l.equals("com.byted.pangle")) {
                    return;
                }
                lg.st(TTAppContextHolder.getContext()).ix();
            } catch (Exception unused) {
            }
        }
    }

    public JSONObject st() {
        return this.m;
    }

    public BaseDexClassLoader st(mi miVar, int i) throws Exception {
        boolean z;
        String str;
        if (this.mi) {
            boolean ix2 = com.byazt.ee.l.ix();
            int i2 = 8;
            if (!Zeus.isPluginInstalled("com.byted.pangle")) {
                if (ix2) {
                    new dm(this.lg).st();
                }
                if (k(this.lg)) {
                    Zeus.installFromDownloadDir();
                }
                try {
                    if (!ix2) {
                        com.byazt.ip.re.ix("TTPluginManager", "dont wait pl");
                    } else {
                        com.byazt.ip.re.ix("TTPluginManager", "wait start");
                        this.re.await(i, TimeUnit.MILLISECONDS);
                    }
                    com.byazt.ip.re.ix("TTPluginManager", "wait done");
                    miVar.ix("wait_install_cost");
                } catch (Exception unused) {
                    com.byazt.ip.re.ix("TTPluginManager", "Install wait time out");
                    throw new k(8, "install wait timeout");
                }
            }
            if (Zeus.isPluginLoaded("com.byted.pangle") || Zeus.loadPlugin("com.byted.pangle")) {
                k = Zeus.getPlugin("com.byted.pangle").mClassLoader;
                z = true;
            } else {
                z = false;
            }
            miVar.ix("get_classloader_cost");
            Zeus.installFromDownloadDir();
            if (k == null) {
                if (this.re.getCount() != 0) {
                    if (ix2) {
                        i2 = 10;
                        str = "this device does not support arm64-v8a, and install wait time out";
                    } else {
                        str = "install wait time out";
                    }
                    com.byazt.ip.re.k("TTPluginManager", "Install wait time out");
                    throw new k(i2, str);
                }
                if (z) {
                    com.byazt.ip.re.k("TTPluginManager", "Get null after load");
                    throw new k(9, "Get null after load");
                }
            }
            miVar.ix("get_classloader_done");
            return k;
        }
        com.byazt.ip.re.k("TTPluginManager", "Zeus init failed.");
        throw new k(4, this.dm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(String str, int i) {
        if ("com.byted.pangle".equals(str) && i == 6) {
            com.byazt.ip.re.k("TTPluginManager", "notify to end wait");
            this.re.countDown();
        }
        st(i == 6, str);
    }

    public static String ix(String str) {
        int installedMaxVer;
        try {
            Plugin plugin = Zeus.getPlugin(str, false);
            if (plugin == null || (installedMaxVer = plugin.getInstalledMaxVer()) <= 0) {
                return null;
            }
            return st(installedMaxVer);
        } catch (Throwable unused) {
            com.byazt.ip.re.k("TTPluginManager", "Get local version failed");
            return null;
        }
    }

    public Bundle st(String str, Bundle bundle) {
        String st2 = st(str);
        if (!TextUtils.isEmpty(st2)) {
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, st2);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(str, bundle);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle(PluginConstants.KEY_PL_CONFIG_INFO, bundle2);
        return bundle3;
    }

    public void ix(TTPluginListener tTPluginListener) {
        String packageName = tTPluginListener.packageName();
        Plugin plugin = (Zeus.isPluginInstalled(packageName) && (Zeus.isPluginLoaded(packageName) || Zeus.loadPlugin(packageName))) ? Zeus.getPlugin(packageName) : null;
        StringBuilder sb = new StringBuilder("Find plugin:");
        sb.append(plugin != null);
        com.byazt.ip.re.ix("TTPluginManager", sb.toString());
        if (plugin != null) {
            st(plugin);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
        } else {
            sl = tTPluginListener;
        }
    }

    public static String st(String str) {
        Context context;
        Plugin plugin;
        try {
            if (!Zeus.isPluginInstalled(str, false) || (plugin = Zeus.getPlugin(str, false)) == null) {
                return null;
            }
            return st(plugin.getVersion());
        } finally {
            if (context != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(st stVar) {
        File file;
        if (stVar != null && (file = stVar.ix) != null) {
            boolean syncInstallPlugin = Zeus.syncInstallPlugin(stVar.l, file.getAbsolutePath());
            st(syncInstallPlugin, stVar.l);
            return syncInstallPlugin;
        }
        com.byazt.ip.re.k("TTPluginManager", "plugin config is null");
        return false;
    }

    public void ix() {
        EventListener eventListener = this.v;
        if (eventListener != null) {
            eventListener.onEvent(1, com.byazt.n.ix.st().st(true).ix());
        }
    }

    public void st(final TTPluginListener tTPluginListener) {
        if (!this.mi) {
            com.byazt.ip.re.k("TTPluginManager", "Zeus init failed.");
            if (tTPluginListener != null) {
                tTPluginListener.onPluginListener(1002, null, null, null);
                return;
            }
            return;
        }
        Handler ix2 = com.byazt.gc.st.st().ix();
        Runnable runnable = new Runnable() { // from class: com.byazt.nt.lg.7
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ip.re.ix("TTPluginManager", "Load plugin failed, caused by timeout.");
                tTPluginListener.onPluginListener(1001, null, null, null);
            }
        };
        ix2.postDelayed(runnable, c.g);
        String packageName = tTPluginListener.packageName();
        Plugin plugin = (Zeus.isPluginInstalled(packageName) && (Zeus.isPluginLoaded(packageName) || Zeus.loadPlugin(packageName))) ? Zeus.getPlugin(packageName) : null;
        StringBuilder sb = new StringBuilder("Find plugin:");
        sb.append(plugin != null);
        com.byazt.ip.re.ix("TTPluginManager", sb.toString());
        if (plugin != null) {
            st(plugin);
            ix2.removeCallbacks(runnable);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
        } else {
            ix.put(packageName, tTPluginListener);
            l.put(packageName, ix2);
        }
    }

    public void st(EventListener eventListener) {
        this.v = eventListener;
    }

    private static st st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        st stVar = new st();
        stVar.l = jSONObject.optString("package_name");
        stVar.k = jSONObject.optInt("version_code");
        stVar.eb = jSONObject.optString("download_url");
        stVar.mi = jSONObject.optString("md5");
        stVar.lg = jSONObject.optInt("min_version");
        stVar.m = jSONObject.optInt("max_version");
        stVar.st = jSONObject.optString("sign");
        stVar.re = jSONObject.optBoolean("is_revert") ? 3 : 2;
        stVar.ix = new File(jSONObject.optString("plugin_file"));
        return stVar;
    }

    private static void st(Plugin plugin) {
        if (plugin == null) {
            com.byazt.ip.re.k("TTPluginManager", "plugin is null.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("action", 0);
        bundle.putString("plugin_pkg_name", plugin.mPkgName);
        bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, st(plugin.getVersion()));
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager != null) {
            adManager.getExtra(Bundle.class, bundle);
        }
    }

    public static String st(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            }
        }
        return sb.toString();
    }

    private static boolean st(TTPluginListener tTPluginListener, String str) {
        if (tTPluginListener == null || tTPluginListener.packageName() == null) {
            return false;
        }
        return tTPluginListener.packageName().equals(str);
    }

    private static void st(boolean z, String str) {
        HashMap<String, TTPluginListener> hashMap = ix;
        TTPluginListener tTPluginListener = hashMap.get(str);
        StringBuilder sb = new StringBuilder("Install dl plugin ");
        sb.append(str);
        sb.append(z ? " success" : " failed");
        sb.append(", need notify: ");
        sb.append(tTPluginListener != null);
        com.byazt.ip.re.ix("TTPluginManager", sb.toString());
        HashMap<String, Handler> hashMap2 = l;
        Handler handler = hashMap2.get(str);
        if (z) {
            TTPluginListener tTPluginListener2 = sl;
            if (!st(tTPluginListener2, str) && (tTPluginListener == null || handler == null)) {
                return;
            }
            if (Zeus.loadPlugin(str)) {
                Plugin plugin = Zeus.getPlugin(str);
                st(plugin);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                if (tTPluginListener != null) {
                    tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                }
                if (st(tTPluginListener2, str)) {
                    tTPluginListener2.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                    sl = null;
                }
            } else {
                com.byazt.ip.re.ix("TTPluginManager", "handle installed, load failed");
                l(str, 1002);
            }
        } else {
            com.byazt.ip.re.ix("TTPluginManager", "handle installed failed");
            l(str, 1003);
        }
        hashMap.remove(str);
        hashMap2.remove(str);
    }

    public static void st(Throwable th) {
        if (th instanceof AbstractMethodError) {
            Zeus.unInstallPlugin("com.byted.pangle");
            com.byazt.ip.re.k("TTPluginManager", "AbstractMethodError, rollback to builtin version.");
            re.st("uninstall_plugin", null, th);
        }
    }
}
