package com.byazt.og;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.baidu.mobads.sdk.internal.d;
import com.byazt.eex.k;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.mjm.eb;
import com.byazt.nt.PluginConstants;
import com.byazt.orw.mi;
import com.byazt.ys.dw;
import com.byazt.ys.ek;
import com.byazt.ys.i;
import com.byazt.ys.qj;
import com.byazt.ys.re;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.igexin.push.config.c;
import com.kuaishou.weapon.p0.t;
import com.obs.services.internal.utils.Mimetypes;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 164, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements mi.st {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile ix k = null;
    public static volatile boolean st = false;
    public final mi dm;
    public final com.byazt.og.st ix;
    public final Context l;
    public final AtomicInteger eb = new AtomicInteger(0);
    public final AtomicBoolean re = new AtomicBoolean(false);
    public final AtomicBoolean mi = new AtomicBoolean(false);
    public final AtomicBoolean lg = new AtomicBoolean(false);
    public int m = -1;

    @com.byazt.od.st(st = {0, 1, 164, 293})
    /* renamed from: com.byazt.og.ix$ix, reason: collision with other inner class name */
    public class RunnableC0237ix implements Runnable {
        public final eb ix;
        public int l;

        public RunnableC0237ix(eb ebVar, int i) {
            this.ix = ebVar;
            this.l = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!x.st(ix.this.l)) {
                try {
                    ix.this.ix.st(false);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            ix.this.re.set(true);
            boolean mp = com.byazt.cm.ix.ix().mp();
            if (!ix.st) {
                boolean unused2 = ix.st = true;
                k.st(mp);
            }
            if (com.byazt.ct.ix.st()) {
                return;
            }
            ix.this.st(mp, this.ix, this.l);
        }
    }

    @com.byazt.od.st(st = {0, 1, 164, 2330})
    public class l extends BroadcastReceiver {
        private l() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || dm.iy().wy()) {
                return;
            }
            com.byazt.orw.ix.st("SdkSettingsHelper", "--==-- settings receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                try {
                    if (TextUtils.equals(intent.getStringExtra("b_msg_process_name"), dw.ix(ix.this.l))) {
                        com.byazt.orw.ix.st("SdkSettingsHelper", "--==-- settings receiver, same process, return");
                    } else if (ix.this.ix != null) {
                        com.byazt.orw.ix.st("SdkSettingsHelper", "--==-- settings receiver loadData");
                        ix.this.ix.st(false);
                        com.byazt.jyd.k.st().ix();
                        com.byazt.orw.ix.st("SdkSettingsHelper", "--==-- settings receiver loadData end");
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
    }

    public interface st {
        public static final String st = y.st() + ".openadsdk.permission.TT_PANGOLIN";
    }

    private ix(com.byazt.og.st stVar) {
        this.ix = stVar == null ? com.byazt.cm.ix.ix() : stVar;
        Context context = com.byazt.cm.ix.getContext();
        this.l = context;
        this.dm = new mi(Looper.getMainLooper(), this);
        if (com.byazt.cm.st.v().t()) {
            try {
                context.registerReceiver(new l(), new IntentFilter("com.bytedance.msdk.core.setting.SettingsReceiver"), st.st, null);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    private JSONObject eb() {
        JSONObject jSONObject = new JSONObject();
        com.byazt.de.ix.st();
        List<String> re = re();
        if (re != null) {
            for (String str : re) {
                com.byazt.sa.k st2 = com.byazt.de.ix.st().st(str);
                if (st2 != null) {
                    try {
                        jSONObject.put(str, st2.ix());
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    private boolean k() {
        long ix = com.byazt.wp.st.st().ix("max_expire_time", 0L);
        if (this.mi.get() && System.currentTimeMillis() > ix) {
            com.byazt.orw.ix.ix("SdkSettingsHelper", "setting 缓存过期，再次发起请求...");
            this.mi.set(false);
            st();
        }
        return System.currentTimeMillis() > ix;
    }

    private static List<String> re() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MediationConstant.ADN_PANGLE);
        arrayList.add(MediationConstant.ADN_GDT);
        arrayList.add(MediationConstant.ADN_ADMOB);
        arrayList.add(MediationConstant.ADN_UNITY);
        arrayList.add("baidu");
        arrayList.add(MediationConstant.ADN_SIGMOB);
        arrayList.add(MediationConstant.ADN_MINTEGRAL);
        arrayList.add(MediationConstant.ADN_KS);
        arrayList.add(MediationConstant.ADN_KLEVIN);
        arrayList.add("xiaomi");
        return arrayList;
    }

    private static void l() {
        if (dm.iy().wy() || com.byazt.cm.ix.getContext() == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setPackage(y.st());
            intent.setAction("com.bytedance.msdk.core.setting.SettingsReceiver");
            intent.putExtra("b_msg_id", 1);
            intent.putExtra("b_msg_process_name", dw.ix(com.byazt.cm.ix.getContext()));
            com.byazt.cm.ix.getContext().sendBroadcast(intent, st.st);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void ix(int i) {
        if (this.lg.get()) {
            com.byazt.orw.ix.k("SdkSettingsHelper", "setting 正在尝试拉取配置中...");
            return;
        }
        com.byazt.orw.ix.k("SdkSettingsHelper", "setting 尝试拉取配置...");
        st();
        l(i);
    }

    public static ix st(com.byazt.og.st stVar) {
        if (k == null) {
            synchronized (ix.class) {
                try {
                    if (k == null) {
                        k = new ix(stVar);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    private JSONObject ix(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ts", System.currentTimeMillis());
            jSONObject2.put("media_sdk_version", com.byazt.esl.ix.ix());
            jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            jSONObject2.put("is_fusion", 1);
            jSONObject2.put("app_id", com.byazt.cm.st.v().sl());
            jSONObject2.put("package_name", y.st());
            jSONObject2.put("app_version", y.l());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, x.k());
            jSONObject3.put("imei", x.jf());
            jSONObject3.put(Constants.EXTRA_KEY_IMEI_MD5, i.st(x.jf()));
            jSONObject3.put(a.hnadsw, x.ix());
            jSONObject3.put(a.hnadsv, com.byazt.ys.dm.st().ix());
            jSONObject3.put("applog_did", x.st());
            jSONObject3.put("publisher_did", com.byazt.cm.st.v().iy());
            jSONObject3.put("conn_type", x.eb());
            jSONObject3.put("os", x.t());
            jSONObject3.put("os_version", x.ax());
            jSONObject3.put("vendor", x.iy());
            jSONObject3.put("device_model", x.mi());
            jSONObject3.put("mcc", x.v());
            jSONObject3.put("mnc", x.sl());
            jSONObject3.put("time_zone", x.f());
            jSONObject3.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, x.i());
            jSONObject3.put("locale_language", x.m());
            jSONObject3.put("total_space", x.e());
            jSONObject3.put("carrier_name", x.g());
            jSONObject3.put(bm.J, x.dm());
            jSONObject3.put("pb", "");
            jSONObject3.put("boot", x.q());
            jSONObject3.put("country_code", com.byazt.cm.ix.ix().lg());
            jSONObject3.put("total_mem", x.ek());
            jSONObject3.put(bm.ai, x.mi());
            jSONObject3.put("language", x.lg());
            jSONObject3.put("android_os_version_int", Build.VERSION.SDK_INT);
            jSONObject2.put(e.n, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(d.f3596a, com.byazt.cm.st.v().l());
            jSONObject2.put("app", jSONObject4);
            jSONObject2.put("grouping_params", st(com.byazt.cm.st.v().g()));
            JSONObject ix = ix(com.byazt.cm.st.v().g());
            if (ix != null) {
                jSONObject2.put("user_defined_grouping_params", ix);
            }
            if (!com.byazt.cm.st.v().mi()) {
                jSONObject2.put(FileDownloadModel.ETAG, com.byazt.cm.ix.ix().v());
            }
            if (re.st(this.l) != null) {
                jSONObject2.put("latitude", r1.st);
                jSONObject2.put("longitude", r1.ix);
            }
            jSONObject2.put("adn_version_list", eb());
            com.byazt.az.eb.k().st(jSONObject2, jSONObject);
            com.byazt.az.eb.k().st(jSONObject2);
            List<String> c = com.byazt.cm.st.v().c();
            if (c != null && c.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("primerit_list", jSONArray);
            }
            if (!ek.st()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("err_type", 1);
                jSONObject5.put("err_msg", "applog so加载失败");
                jSONObject2.put("monitor_alarm", jSONObject5);
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject2;
    }

    public void l(int i) {
        x.st();
        try {
            if (!k()) {
                com.byazt.orw.ix.ix("SdkSettingsHelper", "setting 缓存未过期，无需再次发起请求...");
            } else if (this.re.get()) {
                com.byazt.orw.ix.ix("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                com.byazt.orw.eb.k(new RunnableC0237ix(null, i));
            }
        } catch (Throwable th) {
            com.byazt.orw.ix.st("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    public ix st() {
        com.byazt.orw.ix.k("SdkSettingsHelper", "setting resetRetryCount...");
        this.eb.set(0);
        this.lg.set(false);
        mi miVar = this.dm;
        if (miVar != null) {
            miVar.removeCallbacksAndMessages(null);
        }
        return this;
    }

    public void st(int i) {
        try {
            if (this.re.get()) {
                this.m = i;
                com.byazt.orw.ix.ix("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                com.byazt.orw.eb.k(new RunnableC0237ix(null, i));
            }
        } catch (Throwable th) {
            com.byazt.orw.ix.st("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    private String l(JSONObject jSONObject) {
        JSONObject st2 = y.st(jSONObject);
        if (st2 != null) {
            return st2.toString();
        }
        return null;
    }

    private void st(eb ebVar, com.byazt.rc.st stVar, int i) throws Throwable {
        long j;
        com.byazt.wp.st.st().re("server_dist_host");
        st(ebVar, stVar);
        com.byazt.eex.l.re();
        com.byazt.orw.ix.k("SdkSettingsHelper", "setting 配置拉取失败，尝试再次拉取... mLoadingSuccess:" + this.mi.get() + " mRetryCount:" + (this.eb.get() + 1));
        this.re.set(false);
        if (this.mi.get()) {
            this.lg.set(false);
            this.dm.removeCallbacksAndMessages(null);
            return;
        }
        if (this.eb.get() > 3) {
            com.byazt.orw.ix.k("SdkSettingsHelper", "setting 最多尝试四次拉取... ");
            return;
        }
        this.lg.set(true);
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.eb.get();
        obtain.arg2 = i;
        int i2 = this.eb.get();
        if (i2 < 3) {
            long j2 = 1;
            for (int i3 = 0; i3 <= i2; i3++) {
                j2 *= 3;
            }
            j = j2 * 1000;
        } else {
            j = c.l;
        }
        this.eb.incrementAndGet();
        this.dm.removeCallbacksAndMessages(null);
        this.dm.sendMessageDelayed(obtain, j);
        com.byazt.orw.ix.ix("SdkSettingsHelper", "setting 重试次数:" + (i2 + 1) + "  重试间隔：" + j);
    }

    private Map<String, String> st(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str.toLowerCase(), map.get(str));
            }
        }
        return hashMap;
    }

    private void st(final eb ebVar, final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.og.ix.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void st(final eb ebVar) {
        int i = this.m;
        if (i == 2 || i == 3) {
            this.m = -1;
            st(i);
        }
        if (ebVar != null) {
            final List<String> c = com.byazt.cm.st.v().c();
            com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.og.ix.2
                @Override // java.lang.Runnable
                public void run() {
                    ebVar.st(com.byazt.cm.ix.ix().st(c));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final boolean z, final eb ebVar, final int i) {
        final int[] iArr = {0};
        final int[] iArr2 = new int[1];
        final long currentTimeMillis = System.currentTimeMillis();
        Map<String, JSONObject> ix = com.byazt.az.eb.k().ix(i);
        final JSONObject jSONObject = ix.get("event_label_value_root");
        JSONObject jSONObject2 = ix.get("config_req_label_value_root");
        com.byazt.rf.eb ix2 = com.byazt.fvo.ix.st().ix().ix();
        ix2.st(com.byazt.cm.l.st());
        String dm = com.byazt.cm.st.v().dm();
        if (!TextUtils.isEmpty(dm)) {
            ix2.ix("X-Tt-Env", dm);
            ix2.ix("x-use-ppe", "1");
        }
        ix2.ix("User-Agent", com.byazt.esl.ix.st);
        try {
            JSONObject ix3 = ix(jSONObject2);
            final boolean z2 = !com.byazt.cm.ix.ix().k();
            if (z2) {
                ix2.ix("x-pglcypher", "4");
                ix2.st(Mimetypes.MIMETYPE_OCTET_STREAM, y.ix(ix3.toString()));
                if (ix2.eb() != null && ix2.eb().eb != null) {
                    y.st(com.byazt.cm.l.st(), ix2.eb().eb, true);
                }
            } else {
                ix2.l(l(ix3));
                if (ix2.eb() != null && ix2.eb().k != null) {
                    y.st(com.byazt.cm.l.st(), ix2.eb().k, true);
                }
            }
            ix2.st(new com.byazt.ng.st() { // from class: com.byazt.og.ix.3
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, final com.byazt.kf.ix ixVar) {
                    com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.og.ix.3.1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0247  */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x024a  */
                        /* JADX WARN: Type inference failed for: r15v1 */
                        /* JADX WARN: Type inference failed for: r15v13 */
                        /* JADX WARN: Type inference failed for: r15v14 */
                        /* JADX WARN: Type inference failed for: r15v15 */
                        /* JADX WARN: Type inference failed for: r15v16 */
                        /* JADX WARN: Type inference failed for: r15v2 */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void run() {
                            /*
                                Method dump skipped, instructions count: 598
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.byazt.og.ix.AnonymousClass3.AnonymousClass1.run():void");
                        }
                    });
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, final IOException iOException) {
                    com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.og.ix.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.orw.ix.k("SdkSettingsHelper", "----网络错误，服务器无响应，稍后会尝试重新拉取配置----，setting request failed..." + iOException.getMessage());
                            ix.this.re.set(false);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            iArr[0] = 0;
                            iArr2[0] = -2;
                            ix.this.st(ebVar, i, -2, "request fail：" + iOException.getMessage(), z2);
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            int i2 = iArr[0];
                            int i3 = iArr2[0];
                            long currentTimeMillis2 = System.currentTimeMillis();
                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                            k.st(i2, i3, currentTimeMillis2 - currentTimeMillis, z, i == 0, jSONObject, -1L, null);
                        }
                    });
                }
            });
        } catch (UnsatisfiedLinkError e) {
            ax.st(e);
            com.byazt.dg.st.st().st(81017, "GM接口请求异常");
        }
    }

    private JSONObject ix(PluginValueSet pluginValueSet) {
        JSONObject jSONObject = new JSONObject();
        if (pluginValueSet == null) {
            return jSONObject;
        }
        try {
            com.byazt.mjm.re st2 = com.byazt.ra.l.st(com.byazt.dx.st.st(pluginValueSet).iy());
            jSONObject.put("need_simple_req", 1);
            jSONObject.put("app_id", pluginValueSet.objectValue(261001, String.class));
            jSONObject.put("media_sdk_version", com.byazt.esl.ix.ix());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("os", x.t());
            jSONObject.put(e.n, jSONObject2);
            if (st2 != null) {
                jSONObject.put("grouping_params", st(st2));
                jSONObject.put("user_defined_grouping_params", ix(st2));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void st(PluginValueSet pluginValueSet) {
        com.byazt.cm.st.v().l((String) pluginValueSet.objectValue(261001, String.class));
        final long currentTimeMillis = System.currentTimeMillis();
        com.byazt.vmi.re.ix();
        com.byazt.rf.eb ix = com.byazt.fvo.ix.st().ix().ix();
        ix.st(com.byazt.cm.l.st());
        ix.ix("User-Agent", com.byazt.esl.ix.st);
        try {
            JSONObject ix2 = ix(pluginValueSet);
            ix.ix("x-pglcypher", "4");
            ix.st(Mimetypes.MIMETYPE_OCTET_STREAM, y.ix(ix2.toString()));
            ix.st(new com.byazt.ng.st() { // from class: com.byazt.og.ix.4
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    JSONObject jSONObject;
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (ixVar == null) {
                        return;
                    }
                    try {
                        if (y.st(ixVar)) {
                            jSONObject = new JSONObject(y.st(ixVar.v()));
                        } else {
                            if (!TextUtils.isEmpty(ixVar.eb())) {
                                JSONObject jSONObject2 = new JSONObject(ixVar.eb());
                                if (jSONObject2.optInt("cypher", -1) == 4) {
                                    String optString = jSONObject2.optString("message");
                                    com.byazt.ze.st re = y.re();
                                    String decryptWithCBC = re != null ? re.decryptWithCBC(optString) : null;
                                    if (!TextUtils.isEmpty(decryptWithCBC)) {
                                        jSONObject = new JSONObject(decryptWithCBC);
                                    }
                                }
                            }
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            return;
                        }
                        int optInt = jSONObject.optInt("state_code", -80000);
                        if (optInt != 20000) {
                            com.byazt.vmi.re.st(currentTimeMillis2, false, jSONObject.optString("message"), optInt);
                        } else {
                            ix.this.ix.st(jSONObject);
                            com.byazt.vmi.re.st(currentTimeMillis2, true, "", 1);
                        }
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    com.byazt.vmi.re.st(System.currentTimeMillis() - currentTimeMillis, false, iOException.getMessage(), -2);
                }
            });
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static JSONObject ix(com.byazt.mjm.re reVar) {
        Map<String, String> st2;
        JSONObject jSONObject = new JSONObject();
        if (reVar != null && (st2 = reVar.st()) != null) {
            try {
                for (String str : st2.keySet()) {
                    jSONObject.put(str, st2.get(str));
                }
                return jSONObject;
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int[] iArr, int[] iArr2, com.byazt.kf.ix ixVar, JSONObject jSONObject, String str, int[] iArr3, eb ebVar, JSONObject jSONObject2, int i, boolean z, long j) throws Throwable {
        String str2;
        String str3;
        String str4;
        long currentTimeMillis = System.currentTimeMillis() - j;
        Map<String, String> st2 = st(ixVar.k());
        if (st2 != null) {
            str3 = st2.get("active-control");
            str4 = st2.get("ts");
            str2 = st2.get(t.s);
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        String st3 = i.st(str + str3 + str4);
        if (!TextUtils.isEmpty(st3) && st3.equalsIgnoreCase(str2)) {
            com.byazt.cm.ix.ix().k(str3);
        }
        st(jSONObject);
        int optInt = jSONObject.optInt("state_code", -80000);
        String optString = jSONObject.optString("message");
        if (optInt == 20000) {
            iArr[0] = 20000;
        }
        if (optInt == 30004) {
            iArr[0] = 30004;
            this.re.set(false);
            this.lg.set(false);
            this.dm.removeCallbacksAndMessages(null);
            this.ix.ix(jSONObject);
            st(ebVar);
            com.byazt.eex.l.eb();
            st(z, currentTimeMillis);
            return;
        }
        if (optInt == 20000 && !TextUtils.isEmpty(jSONObject.toString())) {
            iArr2[0] = 1;
            iArr[0] = 20000;
            String eb = ixVar.eb();
            if (eb != null) {
                iArr3[0] = eb.length();
            }
            this.lg.set(false);
            this.dm.removeCallbacksAndMessages(null);
            this.mi.set(true);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.ix.st(jSONObject, false, false);
            jSONObject2.put("parse_save_time", SystemClock.elapsedRealtime() - elapsedRealtime);
            this.re.set(false);
            st(ebVar);
            com.byazt.eex.l.eb();
            if (com.byazt.cm.st.v().t()) {
                l();
            }
            st(z, currentTimeMillis);
            return;
        }
        if (optInt != -80000) {
            iArr[0] = optInt;
        }
        if (TextUtils.isEmpty(optString) && !TextUtils.isEmpty(jSONObject.optString("msg"))) {
            optString = jSONObject.optString("msg");
        }
        st(ebVar, i, iArr[0], optString, z);
    }

    private void st(boolean z, long j) {
        qj.st(z ? "v4Enc_config" : "v2Enc_config", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(eb ebVar, int i, int i2, String str, boolean z) {
        if (z) {
            try {
                com.byazt.cm.ix.ix().ix(true);
            } catch (Throwable th) {
                ax.st(th);
                return;
            }
        }
        qj.st(z ? "v4Enc_config" : "v2Enc_config", false, 0L, "code = " + i2 + "，msg = " + str);
        com.byazt.orw.ix.k("SdkSettingsHelper", "----拉取配置失败: " + i2 + " msg = " + str);
        st(ebVar, new com.byazt.rc.st(i2, str), i);
        if (com.byazt.cm.ix.ix().mp()) {
            return;
        }
        com.byazt.dg.st.st().st(i2, "聚合config请求失败 code = " + i2 + " msg = " + str);
    }

    public static String st(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            try {
                th.printStackTrace(printWriter);
                String stringWriter2 = stringWriter.toString();
                try {
                    stringWriter.close();
                } catch (IOException unused) {
                }
                printWriter.close();
                return stringWriter2;
            } catch (IOException unused2) {
                printWriter.close();
                return null;
            }
        } catch (Exception unused3) {
            stringWriter.close();
            printWriter.close();
            return null;
        } catch (Throwable th2) {
            try {
                stringWriter.close();
            } catch (IOException unused4) {
            }
            printWriter.close();
            throw th2;
        }
    }

    private void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.optBoolean("remote_log_enabled")) {
                com.byazt.orw.ix.st();
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject st(com.byazt.mjm.re reVar) {
        String ix;
        JSONObject jSONObject = new JSONObject();
        if (reVar != null) {
            try {
                ix = reVar.ix();
            } catch (JSONException e) {
                ax.st(e);
            }
        } else {
            ix = "";
        }
        jSONObject.put(SocializeConstants.TENCENT_UID, ix);
        jSONObject.put("channel", reVar != null ? reVar.l() : "");
        jSONObject.put("sub_channel", reVar != null ? reVar.k() : "");
        jSONObject.put("age", reVar != null ? reVar.eb() : 0);
        jSONObject.put(CommonConstant.KEY_GENDER, reVar != null ? reVar.re() : "");
        jSONObject.put("user_value_group", reVar != null ? reVar.mi() : "");
        return jSONObject;
    }

    @Override // com.byazt.orw.mi.st
    public void st(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        if (i == 3) {
            this.lg.set(false);
        }
        com.byazt.orw.ix.k("SdkSettingsHelper", "setting 发起尝试拉取配置请求... mLoadingSuccess:" + this.mi.get() + "tryCount:" + (i + 1));
        try {
            if (this.mi.get()) {
                return;
            }
            l(i2);
        } catch (Throwable unused) {
        }
    }
}
