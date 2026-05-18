package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.core.video.k;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.l;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SplashPreloadManager {
    private HashMap<String, PreLoadItem> Gj;
    private List<String> Gk;
    private volatile SharedPreferences Gl;
    private final Object mLock;

    @KsJson
    public static class PreLoadItem extends com.kwad.sdk.core.response.a.a implements Serializable {
        public long cacheTime;
        public long expiredTime;
        public int materialType;
        public String preloadId;
    }

    public static class a {
        private static final SplashPreloadManager Gm = new SplashPreloadManager(0);
    }

    public /* synthetic */ SplashPreloadManager(byte b) {
        this();
    }

    public static File ac(String str) {
        if (str == null) {
            return null;
        }
        com.kwad.sdk.core.d.c.d("PreloadManager", "getVideoFile preloadId " + str + "  url " + str);
        File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(str);
        if (cM == null || !cM.exists()) {
            return null;
        }
        return cM;
    }

    @AnyThread
    public static boolean i(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                return com.kwad.sdk.core.response.b.a.bh(adTemplate.adInfoList.get(0));
            }
        }
        return false;
    }

    private void init() {
        Context context = ServiceProvider.getContext();
        if (context != null) {
            this.Gl = context.getSharedPreferences("ksadsdk_splash_preload_id_list", 0);
            initData();
        }
    }

    private void initData() {
        Map<String, ?> all = this.Gl.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            PreLoadItem preLoadItem = new PreLoadItem();
            try {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (TextUtils.isEmpty(str2)) {
                        continue;
                    } else {
                        preLoadItem.parseJson(new JSONObject(str2));
                        if (TextUtils.isEmpty(preLoadItem.preloadId)) {
                            continue;
                        } else {
                            File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(preLoadItem.preloadId);
                            if (cM == null || !cM.exists()) {
                                arrayList.add(preLoadItem.preloadId);
                                com.kwad.sdk.core.d.c.d("PreloadManager", "Remove null file list " + preLoadItem.preloadId);
                            } else {
                                synchronized (this.mLock) {
                                    try {
                                        this.Gj.put(str, preLoadItem);
                                        if (!this.Gk.contains(str)) {
                                            this.Gk.add(str);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        SharedPreferences.Editor edit = this.Gl.edit();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }

    @AnyThread
    public static boolean j(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                return com.kwad.sdk.core.response.b.a.bg(adTemplate.adInfoList.get(0));
            }
        }
        return false;
    }

    @AnyThread
    public static SplashPreloadManager lU() {
        SplashPreloadManager splashPreloadManager = a.Gm;
        if (splashPreloadManager.Gl == null) {
            splashPreloadManager.init();
        }
        return splashPreloadManager;
    }

    @AnyThread
    private void p(AdInfo adInfo) {
        PreLoadItem preLoadItem = new PreLoadItem();
        preLoadItem.cacheTime = System.currentTimeMillis();
        preLoadItem.expiredTime = System.currentTimeMillis() + (adInfo.adPreloadInfo.validityPeriod * 1000);
        preLoadItem.preloadId = com.kwad.sdk.core.response.b.a.bd(adInfo);
        preLoadItem.materialType = com.kwad.sdk.core.response.b.a.bg(adInfo) ? 2 : 1;
        synchronized (this.mLock) {
            try {
                this.Gj.put(adInfo.adPreloadInfo.preloadId, preLoadItem);
                if (!this.Gk.contains(adInfo.adPreloadInfo.preloadId)) {
                    this.Gk.add(adInfo.adPreloadInfo.preloadId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.Gl != null) {
            SharedPreferences.Editor edit = this.Gl.edit();
            edit.putString(adInfo.adPreloadInfo.preloadId, preLoadItem.toJson().toString());
            edit.apply();
        }
    }

    private static boolean q(AdInfo adInfo) {
        return com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN) && com.kwad.sdk.core.response.b.a.bh(adInfo);
    }

    @AnyThread
    private boolean r(AdInfo adInfo) {
        if (q(adInfo)) {
            return KSImageLoader.isImageExist(com.kwad.sdk.core.response.b.a.aY(adInfo).materialUrl);
        }
        String str = adInfo.adPreloadInfo.preloadId;
        if (str != null) {
            File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(str);
            StringBuilder sb = new StringBuilder("check preloadId ");
            sb.append(str);
            sb.append(" file exists ");
            sb.append(cM == null ? com.igexin.push.core.b.m : Boolean.valueOf(cM.exists()));
            com.kwad.sdk.core.d.c.d("PreloadManager", sb.toString());
            if (cM != null && cM.exists()) {
                return true;
            }
        }
        return false;
    }

    public final List<String> U() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            try {
                com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdList start ");
                for (int i = 0; i < this.Gk.size(); i++) {
                    String str = this.Gk.get(i);
                    File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(str);
                    if (cM != null && cM.exists()) {
                        arrayList.add(str);
                    }
                }
                com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdList end ");
            } catch (Throwable th) {
                throw th;
            }
        }
        com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdList " + this.Gk.size());
        return arrayList;
    }

    public final void a(long j, int i) {
        int i2;
        int i3;
        int i4;
        int size;
        char c;
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        int size2 = this.Gk.size();
        synchronized (this.mLock) {
            try {
                ArrayList<String> arrayList = new ArrayList();
                i3 = 0;
                i4 = 0;
                for (String str : this.Gj.keySet()) {
                    PreLoadItem preLoadItem = this.Gj.get(str);
                    if (preLoadItem != null && preLoadItem.expiredTime < currentTimeMillis) {
                        arrayList.add(str);
                        int i5 = preLoadItem.materialType;
                        if (i5 == 2) {
                            i3++;
                        } else if (i5 == 1) {
                            i4++;
                        }
                    }
                }
                SharedPreferences.Editor edit = this.Gl.edit();
                for (String str2 : arrayList) {
                    this.Gk.remove(str2);
                    this.Gj.remove(str2);
                    edit.remove(str2);
                    com.kwad.sdk.core.diskcache.b.a.Lr().remove(str2);
                }
                edit.apply();
                size = this.Gk.size();
            } finally {
            }
        }
        if (size > 30) {
            com.kwad.sdk.core.d.c.d("PreloadManager", "大于 30 按失效日期远近顺序移除");
            int i6 = size - 15;
            for (i2 = 0; i2 < i6; i2++) {
                String str3 = "";
                synchronized (this.mLock) {
                    try {
                        long j2 = Long.MAX_VALUE;
                        for (PreLoadItem preLoadItem2 : this.Gj.values()) {
                            long j3 = preLoadItem2.expiredTime;
                            if (j3 < j2) {
                                str3 = preLoadItem2.preloadId;
                                j2 = j3;
                            }
                        }
                        if (TextUtils.isEmpty(str3)) {
                            c = 2;
                            z = true;
                        } else {
                            PreLoadItem preLoadItem3 = this.Gj.get(str3);
                            if (preLoadItem3 != null) {
                                int i7 = preLoadItem3.materialType;
                                c = 2;
                                if (i7 == 2) {
                                    i3++;
                                } else {
                                    z = true;
                                    if (i7 == 1) {
                                        i4++;
                                    }
                                    this.Gk.remove(str3);
                                    this.Gj.remove(str3);
                                    this.Gl.edit().remove(str3).apply();
                                    com.kwad.sdk.core.d.c.d("PreloadManager", "移除 preloadId = " + str3 + " expiredTime =  " + j2);
                                }
                            } else {
                                c = 2;
                            }
                            z = true;
                            this.Gk.remove(str3);
                            this.Gj.remove(str3);
                            this.Gl.edit().remove(str3).apply();
                            com.kwad.sdk.core.d.c.d("PreloadManager", "移除 preloadId = " + str3 + " expiredTime =  " + j2);
                        }
                    } finally {
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    com.kwad.sdk.core.diskcache.b.a.Lr().remove(str3);
                }
            }
        }
        int i8 = i3;
        List<String> lV = lV();
        int size3 = size2 - lV.size();
        List<Integer> i9 = i(lV);
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.a(j, lV, i9, i, size3, i4, i8);
    }

    @AnyThread
    public final boolean h(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                AdInfo adInfo = adTemplate.adInfoList.get(0);
                if (adInfo.adPreloadInfo != null) {
                    return q(adInfo) ? KSImageLoader.isImageExist(com.kwad.sdk.core.response.b.a.aY(adInfo).materialUrl) : r(adInfo);
                }
            }
        }
        return false;
    }

    public final List<String> lV() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdListWithoutClean start ");
            arrayList = new ArrayList(this.Gk);
            com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdListWithoutClean end ");
        }
        com.kwad.sdk.core.d.c.d("PreloadManager", "getPreloadIdListWithoutClean " + this.Gk.size());
        return arrayList;
    }

    private SplashPreloadManager() {
        this.mLock = new Object();
        this.Gj = new HashMap<>();
        this.Gk = new ArrayList();
        init();
    }

    public final List<Integer> i(List<String> list) {
        PreLoadItem preLoadItem;
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        synchronized (this.mLock) {
            try {
                com.kwad.sdk.core.d.c.d("PreloadManager", "getMaterialTypeList start ");
                for (int i = 0; i < list.size(); i++) {
                    String str = list.get(i);
                    if (this.Gj.containsKey(str) && (preLoadItem = this.Gj.get(str)) != null) {
                        arrayList.add(Integer.valueOf(preLoadItem.materialType));
                    }
                }
                com.kwad.sdk.core.d.c.d("PreloadManager", "getMaterialTypeList end ");
            } catch (Throwable th) {
                throw th;
            }
        }
        com.kwad.sdk.core.d.c.d("PreloadManager", "getMaterialTypeList " + arrayList.size());
        return arrayList;
    }

    @AnyThread
    public final int a(AdResultData adResultData, boolean z, int i) {
        Iterator<AdInfo> it;
        String str;
        boolean a2;
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.k(adResultData);
        int i2 = 0;
        for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
            if (adTemplate != null) {
                Iterator<AdInfo> it2 = adTemplate.adInfoList.iterator();
                while (it2.hasNext()) {
                    AdInfo next = it2.next();
                    if (next.adPreloadInfo != null && this.Gl != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (!r(next)) {
                            if (com.kwad.sdk.core.response.b.a.bg(next)) {
                                str = com.kwad.sdk.core.response.b.a.M(next);
                            } else {
                                str = com.kwad.sdk.core.response.b.a.bh(next) ? com.kwad.sdk.core.response.b.a.aY(next).materialUrl : null;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                String bd = com.kwad.sdk.core.response.b.a.bd(next);
                                if (next.adPreloadInfo.preloadType == 1 && !aq.isWifiConnected(ServiceProvider.getContext()) && !z) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.d(adTemplate, 1, SplashMonitorInfo.ERROR_NET_MSG);
                                    it = it2;
                                } else {
                                    com.kwad.sdk.core.d.c.d("PreloadManager", "start Download preloadId " + bd + " true url " + str);
                                    it = it2;
                                    a(adResultData.getPosId(), 1);
                                    a.C0792a c0792a = new a.C0792a();
                                    if (q(next)) {
                                        a2 = KSImageLoader.loadImageSync(str) != null;
                                    } else {
                                        a2 = k.a(str, bd, c0792a);
                                    }
                                    if (a2) {
                                        p(next);
                                        i2++;
                                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                                        com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, SystemClock.elapsedRealtime() - elapsedRealtime, 1, i);
                                    } else {
                                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                                        com.kwad.components.ad.splashscreen.monitor.b.d(adTemplate, 4, c0792a.msg);
                                        com.kwad.components.core.p.a.vK().g(adTemplate, 1, c0792a.msg);
                                    }
                                }
                            } else {
                                it = it2;
                                com.kwad.components.ad.splashscreen.monitor.b.mq();
                                com.kwad.components.ad.splashscreen.monitor.b.d(adTemplate, 2, SplashMonitorInfo.ERROR_URL_INVALID_MSG);
                            }
                        } else {
                            it = it2;
                            com.kwad.components.ad.splashscreen.monitor.b.mq();
                            com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, SystemClock.elapsedRealtime() - elapsedRealtime, 2, i);
                            p(next);
                            i2++;
                        }
                    } else {
                        it = it2;
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        com.kwad.components.ad.splashscreen.monitor.b.d(adTemplate, 3, SplashMonitorInfo.ERROR_PRELOAD_ID_INVALID_MSG);
                    }
                    it2 = it;
                }
            }
        }
        AdTemplate adTemplate2 = adResultData.getAdTemplateList().size() > 0 ? adResultData.getAdTemplateList().get(0) : null;
        if (i2 > 0) {
            l.as("splashAd_", "onSplashVideoAdCacheSuccess");
            com.kwad.components.core.p.a.vK().h(adTemplate2, i2);
        } else {
            l.as("splashAd_", "onSplashVideoAdCacheFailed");
        }
        return i2;
    }
}
