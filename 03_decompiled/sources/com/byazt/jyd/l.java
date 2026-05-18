package com.byazt.jyd;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.orw.eb;
import com.byazt.ys.qj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2138, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l st;
    public Map<String, com.byazt.np.st> l = new ConcurrentHashMap();
    public qj ix = com.byazt.wp.st.k();

    private l() {
    }

    private void ix(JSONObject jSONObject) {
        this.l.clear();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            com.byazt.np.st st2 = com.byazt.np.st.st(next, optJSONObject);
            if (optJSONObject != null && st2 != null) {
                this.l.put(next, st2);
            }
        }
    }

    private void l(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        eb.k(new Runnable() { // from class: com.byazt.jyd.l.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.kn.ix.st().st(jSONObject);
            }
        });
    }

    private Set<String> mi() {
        HashSet hashSet = new HashSet();
        if (this.l.size() != 0) {
            for (Map.Entry<String, com.byazt.np.st> entry : this.l.entrySet()) {
                com.byazt.np.st value = entry.getValue();
                if (value != null && !value.eb()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        return hashSet;
    }

    private void re() {
        String ix = this.ix.ix("adn_init_config");
        if (TextUtils.isEmpty(ix)) {
            return;
        }
        if (!ix.startsWith("[") && !ix.startsWith("{")) {
            ix = com.byazt.ys.st.ix(ix, com.byazt.ys.ix.st());
        }
        if (TextUtils.isEmpty(ix)) {
            return;
        }
        try {
            ix(new JSONObject(ix));
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static l st() {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public synchronized void eb() {
        try {
            Context context = com.byazt.cm.ix.getContext();
            if (context == null) {
                return;
            }
            Set<String> mi = mi();
            if (mi.size() == 0) {
                return;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ 聚合 接入信息 start ---------------------");
            com.byazt.orw.ix.st("TTMediationSDK_SDK_Init", "当前接入的聚合 SDK版本是：" + com.byazt.esl.ix.ix());
            List<String> st2 = st(context);
            if (st2 != null) {
                for (String str : mi) {
                    if (!MediationConstant.ADN_UNITY.equals(str) && !MediationConstant.ADN_MINTEGRAL.equals(str) && !"xiaomi".equals(str)) {
                        if (st2.contains(str)) {
                            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "已按要求接入三方广告sdk【" + str + "】");
                        } else {
                            com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "未按要求接入三方广告sdk【" + str + "】，请检查接入配置");
                        }
                    }
                }
            }
            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ GroMore 接入信息 end ---------------------");
            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 start ---------------------");
            for (String str2 : mi) {
                if (!TextUtils.equals(str2, MediationConstant.ADN_PANGLE) && !TextUtils.equals(str2, MediationConstant.ADN_UNITY) && !TextUtils.equals(str2, MediationConstant.ADN_MINTEGRAL)) {
                    com.byazt.sa.k st3 = com.byazt.de.ix.st().st(str2);
                    if (st3 != null) {
                        st3.k();
                    } else {
                        com.byazt.orw.ix.k("TTMediationSDK_InitChecker", "没有引入" + str2 + "Adapter,请检查相关引入情况");
                    }
                }
            }
            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 end ---------------------");
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean k() {
        if (this.l.size() == 0) {
            re();
        }
        return this.l.isEmpty();
    }

    public Map<String, com.byazt.np.st> l() {
        if (this.l.size() == 0) {
            re();
        }
        return new ConcurrentHashMap(this.l);
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            ix(jSONObject);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                this.ix.st("adn_init_config", jSONObject2);
            }
        }
        l(jSONObject);
    }

    public List<com.byazt.np.st> ix() {
        if (this.l.size() == 0) {
            re();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.byazt.np.st>> it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            com.byazt.np.st value = it.next().getValue();
            if (value != null && value.eb()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    public com.byazt.np.st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.l.size() == 0) {
            re();
        }
        return this.l.get(str);
    }

    public boolean ix(String str) {
        com.byazt.np.st stVar;
        if (this.l.size() == 0) {
            re();
        }
        Map<String, com.byazt.np.st> map = this.l;
        return (map == null || (stVar = map.get(str)) == null || !stVar.eb()) ? false : true;
    }

    private List<String> st(Context context) {
        List<ProviderInfo> queryContentProviders = context.getPackageManager().queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072);
        if (queryContentProviders == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        context.getPackageName();
        Iterator<ProviderInfo> it = queryContentProviders.iterator();
        while (it.hasNext()) {
            String str = it.next().name;
            str.hashCode();
            switch (str) {
                case "com.baidu.mobads.sdk.api.BdFileProvider":
                    arrayList.add("baidu");
                    break;
                case "com.mbridge.msdk.foundation.tools.MBFileProvider":
                    arrayList.add(MediationConstant.ADN_MINTEGRAL);
                    break;
                case "com.sigmob.sdk.SigmobFileProvider":
                case "com.sigmob.sdk.SigmobFileV4Provider":
                    arrayList.add(MediationConstant.ADN_SIGMOB);
                    break;
                case "com.tencent.klevin.utils.FileProvider":
                    arrayList.add(MediationConstant.ADN_KLEVIN);
                    break;
                case "com.google.android.gms.ads.MobileAdsInitProvider":
                    arrayList.add(MediationConstant.ADN_ADMOB);
                    break;
                case "com.bykv.vk.openvk.TTFileProvider":
                case "com.bytedance.sdk.openadsdk.TTFileProvider":
                    arrayList.add(MediationConstant.ADN_PANGLE);
                    break;
                case "com.kwad.sdk.api.proxy.app.AdSdkFileProvider":
                    arrayList.add(MediationConstant.ADN_KS);
                    break;
                case "com.unity":
                    arrayList.add(MediationConstant.ADN_UNITY);
                    break;
                case "com.qq.e.comm.GDTFileProvider":
                    arrayList.add(MediationConstant.ADN_GDT);
                    break;
            }
        }
        return arrayList;
    }
}
