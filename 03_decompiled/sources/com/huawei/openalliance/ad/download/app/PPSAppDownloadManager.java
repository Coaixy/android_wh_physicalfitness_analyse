package com.huawei.openalliance.ad.download.app;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.huawei.hms.ads.annotation.AllApi;
import com.huawei.hms.ads.dd;
import com.huawei.hms.ads.dr;
import com.huawei.hms.ads.ds;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.ji;
import com.huawei.hms.ads.jk;
import com.huawei.hms.ads.ke;
import com.huawei.hms.ads.kk;
import com.huawei.hms.ads.kl;
import com.huawei.hms.ads.kw;
import com.huawei.hms.ads.reward.RewardVerifyConfig;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.constant.aj;
import com.huawei.openalliance.ad.constant.bf;
import com.huawei.openalliance.ad.constant.v;
import com.huawei.openalliance.ad.download.app.AppDownloadTask;
import com.huawei.openalliance.ad.download.app.g;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.AppInfo;
import com.huawei.openalliance.ad.inter.data.VideoInfo;
import com.huawei.openalliance.ad.inter.data.s;
import com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager;
import com.huawei.openalliance.ad.utils.ag;
import com.huawei.openalliance.ad.utils.al;
import com.huawei.openalliance.ad.utils.z;
import com.huawei.openalliance.ad.views.PPSNativeView;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@AllApi
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class PPSAppDownloadManager implements IAppDownloadManager {
    private String L;

    /* renamed from: a, reason: collision with root package name */
    private boolean f5783a;
    private final ds B = new dr();
    private Map<String, Pair<String, Long>> C = new HashMap();
    private int S = 2;
    private Integer F = 6;
    private com.huawei.openalliance.ad.download.g b = new com.huawei.openalliance.ad.download.g() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.1
        @Override // com.huawei.openalliance.ad.download.g
        public void Code(AppDownloadTask appDownloadTask) {
        }

        @Override // com.huawei.openalliance.ad.download.g
        public void I(String str) {
        }

        @Override // com.huawei.openalliance.ad.download.g
        public void V(AppDownloadTask appDownloadTask) {
            if (appDownloadTask == null || appDownloadTask.o() != 7) {
                return;
            }
            appDownloadTask.B(0);
            PPSAppDownloadManager.this.Code.I(appDownloadTask);
            PPSAppDownloadManager.this.Code.V(appDownloadTask.L(), this);
        }

        @Override // com.huawei.openalliance.ad.download.g
        public void Code(String str) {
        }

        @Override // com.huawei.openalliance.ad.download.g
        public void V(String str) {
        }

        @Override // com.huawei.openalliance.ad.download.f
        public void Code(String str, int i) {
        }
    };
    g Code = g.I();

    @AllApi
    public PPSAppDownloadManager() {
    }

    private int D(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        if (dVar == null) {
            fh.V("PPSAppDownloadManager", "ad is empty");
            return -1;
        }
        if (!Z(dVar.E())) {
            return -1;
        }
        if (b(context, dVar)) {
            fh.V("PPSAppDownloadManager", "app is installed, open it.");
            return 0;
        }
        if (L(context, dVar)) {
            fh.V("PPSAppDownloadManager", "open landing page action");
            return -4;
        }
        Integer V = V(context, dVar);
        if (V != null) {
            return V.intValue();
        }
        if (this.B.Code(context, dVar, true)) {
            return a(context, dVar);
        }
        fh.V("PPSAppDownloadManager", "download has not permission, please add white list");
        return -2;
    }

    private boolean L(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        AppInfo E;
        if (context == null || dVar == null || (E = dVar.E()) == null) {
            return false;
        }
        if ("21".equals(E.T()) || Code(context, dVar.q())) {
            return new kl(context, dVar.q(), true, dVar instanceof com.huawei.openalliance.ad.inter.data.l ? ((com.huawei.openalliance.ad.inter.data.l) dVar).au() : null).Code();
        }
        return false;
    }

    private int a(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        if (c(context, dVar)) {
            fh.V("PPSAppDownloadManager", "do app click action.");
            return 0;
        }
        AppInfo E = dVar.E();
        Code(E);
        AppDownloadTask Code = this.Code.Code(E);
        if (Code == null) {
            AppDownloadTask Code2 = Code(dVar);
            if (Code2 == null) {
                fh.V("PPSAppDownloadManager", "failed when create task");
                return -1;
            }
            if (E != null) {
                Code(E.Code(), E.e());
            }
            Code(dVar, Code2);
            if (!Code()) {
                I(context, null, dVar);
                Code(context, dVar, E, com.huawei.openalliance.ad.utils.b.Code(context));
            }
            this.Code.Code(Code2);
        } else {
            V(dVar, Code);
            Code(dVar, Code);
            this.Code.I(Code);
        }
        return 0;
    }

    private boolean b(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        String str;
        if (dVar == null || dVar.E() == null) {
            str = "param is empty";
        } else {
            AppInfo E = dVar.E();
            if (com.huawei.openalliance.ad.utils.h.Code(context, E.Code()) || !com.huawei.openalliance.ad.utils.h.Code()) {
                String Code = Code(E.Code());
                if (!TextUtils.isEmpty(Code)) {
                    E.V(Code);
                }
                kw.a aVar = new kw.a();
                aVar.Code(E).Code(dVar.q());
                if (com.huawei.openalliance.ad.utils.h.Code(context, E.Code(), E.D(), aVar.Code())) {
                    Code(context, E);
                    jk.Code(context, dVar.q(), "intentSuccess", (Integer) 1, (Integer) null);
                    if (!Code()) {
                        I(context, null, dVar);
                        Code(context, dVar, com.huawei.openalliance.ad.utils.b.Code(context));
                    }
                    return true;
                }
                fh.V("PPSAppDownloadManager", "handleClick, openAppIntent failed");
                jk.Code(context, dVar.q(), aj.D, (Integer) 1, (Integer) 2);
                if (com.huawei.openalliance.ad.utils.h.Code(context, E.Code(), aVar.Code())) {
                    Code(context, E);
                    jk.Code(context, dVar.q(), (Integer) 6);
                    if (!Code()) {
                        I(context, null, dVar);
                        Code(context, dVar, com.huawei.openalliance.ad.utils.b.Code(context));
                    }
                    return true;
                }
                str = "handleClick, openAppMainPage failed";
            } else {
                str = "app not installed, need download";
            }
        }
        fh.V("PPSAppDownloadManager", str);
        return false;
    }

    private boolean c(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        AppInfo E;
        boolean z = dVar instanceof s;
        if (!this.f5783a || !z || (E = dVar.E()) == null || ag.Code(E.E()) || !ke.Code(context, dVar.q(), Code(dVar.q()), E.E()).Code()) {
            return false;
        }
        I(context, null, dVar);
        Code(context, dVar.q(), com.huawei.openalliance.ad.utils.b.Code(context));
        return true;
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public int B(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        if (L(context, dVar)) {
            fh.V("PPSAppDownloadManager", "open landing page action");
            return -4;
        }
        if (V(context, dVar) != null) {
            fh.V("PPSAppDownloadManager", "ad is invalid ad when pause");
            return -1;
        }
        if (!this.B.Code(context, dVar, false)) {
            fh.V("PPSAppDownloadManager", "pauseDownload has not permission, please add white list");
            return -2;
        }
        AppDownloadTask Code = this.Code.Code(dVar.E());
        if (Code == null) {
            return 1;
        }
        V(dVar, Code);
        Code(dVar, Code);
        this.Code.V(Code);
        return 1;
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public void C(final Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        String str;
        if (V(context, dVar) != null) {
            str = "ad is invalid ad when cancel";
        } else {
            if (this.B.Code(context, dVar, false)) {
                final AppInfo E = dVar.E();
                AppDownloadTask Code = this.Code.Code(E);
                if (Code != null) {
                    V(dVar, Code);
                    Code(dVar, Code);
                    this.Code.Code(E, new g.a() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.2
                        @Override // com.huawei.openalliance.ad.download.app.g.a
                        public void Code(boolean z, String str2) {
                            if (z && PPSAppDownloadManager.this.F != null) {
                                if (PPSAppDownloadManager.this.F.intValue() == 14 || PPSAppDownloadManager.this.F.intValue() == 10005) {
                                    PPSAppDownloadManager.V(context, E);
                                }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            str = "cancelDownload has not permission, please add white list";
        }
        fh.V("PPSAppDownloadManager", str);
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public int Code(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        int D = D(context, dVar);
        if (dVar != null) {
            dd.Code(context, dVar.r(), dVar.d(), dVar.q() == null ? null : dVar.q().aa(), D);
        }
        return D;
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public int F(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        String str;
        if (dVar == null) {
            str = "ad is empty";
        } else if (V(dVar)) {
            AppDownloadTask Code = this.Code.Code(dVar.E());
            if (Code != null) {
                return Code.S();
            }
            str = "task is not exist.";
        } else {
            str = "ad is not native ad";
        }
        fh.V("PPSAppDownloadManager", str);
        return 0;
    }

    public Integer I(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        return (context == null || dVar == null) ? -1 : null;
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public AppStatus S(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        AppDownloadTask Code;
        if (dVar == null) {
            return AppStatus.DOWNLOAD;
        }
        if (!I(dVar)) {
            fh.V("PPSAppDownloadManager", "this ad is not a native ad");
            return AppStatus.DOWNLOAD;
        }
        AppInfo E = dVar.E();
        if (E != null && com.huawei.openalliance.ad.utils.h.Code(context, E.Code())) {
            fh.V("PPSAppDownloadManager", "app installed");
            return AppStatus.INSTALLED;
        }
        if (Z(dVar.E()) && (Code = this.Code.Code(E)) != null) {
            Code.C(dVar.d());
            return com.huawei.hms.ads.utils.a.Code(Code);
        }
        return AppStatus.DOWNLOAD;
    }

    public Integer V(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        Integer I = I(context, dVar);
        return I != null ? I : !V(dVar) ? -1 : null;
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public int Z(Context context, com.huawei.openalliance.ad.inter.data.d dVar) {
        if (L(context, dVar)) {
            fh.V("PPSAppDownloadManager", "open landing page action");
            return -4;
        }
        Integer V = V(context, dVar);
        if (V != null) {
            return V.intValue();
        }
        if (!this.B.Code(context, dVar, true)) {
            fh.V("PPSAppDownloadManager", "resumeDownload has not permission, please add white list");
            return -2;
        }
        if (b(context, dVar)) {
            fh.V("PPSAppDownloadManager", "app is installed, open it.");
            return 0;
        }
        if (c(context, dVar)) {
            fh.V("PPSAppDownloadManager", "do app click action.");
            return 0;
        }
        AppDownloadTask Code = this.Code.Code(dVar.E());
        if (Code == null) {
            fh.V("PPSAppDownloadManager", "app download info is empty, must first invoke startDownload method");
            return -1;
        }
        V(dVar, Code);
        Code(dVar, Code);
        this.Code.I(Code);
        return 0;
    }

    private boolean B(AppInfo appInfo) {
        if (appInfo == null) {
            return true;
        }
        return appInfo.S() && TextUtils.isEmpty(appInfo.C());
    }

    private AppDownloadTask Code(com.huawei.openalliance.ad.inter.data.d dVar) {
        AppDownloadTask Code = new AppDownloadTask.a().Code(true).Code(dVar.E()).Code();
        if (Code != null) {
            Code.C(dVar.d());
            Code.Z(dVar.r());
            AdContentData q = dVar.q();
            Code.Code(q);
            if (q != null) {
                Code.B(q.w());
                Code.I(q.D());
                Code.D(q.M());
                Code.b(q.aE());
                Code.C(q.aF());
            }
        }
        return Code;
    }

    private void I(Context context, View view, com.huawei.openalliance.ad.inter.data.d dVar) {
        if (view != null && (view instanceof PPSNativeView)) {
            ((PPSNativeView) view).Code((Integer) 6, true);
            return;
        }
        if (dVar != null) {
            String D = dVar instanceof s ? ((s) dVar).q().D() : null;
            if (D == null || !D.equals(this.L)) {
                this.L = D;
                ji.a aVar = new ji.a();
                aVar.V(Long.valueOf(z.Code())).Code(Long.valueOf(dVar.x())).Code(Integer.valueOf(dVar.y())).V((Integer) 6).I(com.huawei.openalliance.ad.utils.b.Code(context));
                jk.Code(context, dVar.q(), aVar.Code());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        if (al.Code(this.C)) {
            return;
        }
        fh.Code("PPSAppDownloadManager", "clean invalid uniqueId");
        try {
            Set<Map.Entry<String, Pair<String, Long>>> entrySet = this.C.entrySet();
            if (entrySet == null) {
                return;
            }
            for (Map.Entry<String, Pair<String, Long>> entry : entrySet) {
                if (entry != null && entry.getValue() != null && entry.getValue().second != null && z.Code() - ((Long) entry.getValue().second).longValue() > 86400000) {
                    this.C.remove(entry.getKey());
                }
            }
        } catch (Throwable th) {
            fh.I("PPSAppDownloadManager", "clear uniqueIdMap ex: %s", th.getClass().getSimpleName());
        }
    }

    private boolean Z(AppInfo appInfo) {
        String str;
        if (appInfo == null) {
            str = " download app info is empty";
        } else if (TextUtils.isEmpty(appInfo.Code())) {
            str = "app packageName is empty";
        } else {
            if ("11".equals(appInfo.i())) {
                return true;
            }
            if (!V(appInfo) && !com.huawei.hms.ads.utils.a.Code(appInfo) && (TextUtils.isEmpty(appInfo.Z()) || B(appInfo) || appInfo.B() <= 0)) {
                str = " download app info is invalid";
            } else {
                if (this.Code != null) {
                    return true;
                }
                str = " download manager is not init";
            }
        }
        fh.V("PPSAppDownloadManager", str);
        return false;
    }

    private boolean I(AppInfo appInfo) {
        if (appInfo == null) {
            return false;
        }
        String z = appInfo.z();
        return (TextUtils.isEmpty(z) || TextUtils.isEmpty(appInfo.Code()) || !z.equals("6")) ? false : true;
    }

    public static void V(Context context, final AppInfo appInfo) {
        if (appInfo == null) {
            fh.V("PPSAppDownloadManager", "appInfo is empty.");
        } else {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.5
                @Override // java.lang.Runnable
                public void run() {
                    com.huawei.openalliance.ad.download.a Code = com.huawei.openalliance.ad.download.a.Code();
                    if (Code != null) {
                        Code.V(AppInfo.this);
                    }
                }
            });
        }
    }

    private String Code(String str) {
        if (TextUtils.isEmpty(str) || !this.C.containsKey(str) || this.C.get(str) == null) {
            return null;
        }
        return (String) this.C.get(str).first;
    }

    private boolean I(com.huawei.openalliance.ad.inter.data.d dVar) {
        return (dVar instanceof com.huawei.openalliance.ad.inter.data.l) || (dVar instanceof s);
    }

    private void V(com.huawei.openalliance.ad.inter.data.d dVar, AppDownloadTask appDownloadTask) {
        AdContentData q = dVar.q();
        if (q != null) {
            appDownloadTask.I(q.D());
        }
    }

    public Map<String, String> Code(AdContentData adContentData) {
        HashMap hashMap = new HashMap();
        if (adContentData != null) {
            MetaData S = adContentData.S();
            hashMap.put("appId", S == null ? "" : S.b());
            hashMap.put(kk.V, S != null ? S.a() : "");
            if (adContentData.t() == null) {
                return hashMap;
            }
            VideoInfo videoInfo = new VideoInfo(adContentData.t());
            hashMap.put(bf.m, adContentData.D());
            int L = videoInfo.L();
            fh.V("PPSAppDownloadManager", "buildLinkedAdConfig, set progress from native view " + L);
            hashMap.put(bf.p, String.valueOf(adContentData.J()));
            hashMap.put(bf.s, adContentData.H() ? "true" : "false");
            hashMap.put(bf.r, videoInfo.a());
            hashMap.put(bf.q, String.valueOf(L));
        }
        return hashMap;
    }

    private void Code(Context context, AdContentData adContentData, String str) {
        if (adContentData != null) {
            jk.Code(context, adContentData, 0, 0, "app", 6, str);
        }
    }

    private boolean V(AppInfo appInfo) {
        if (appInfo == null) {
            return false;
        }
        return appInfo.w();
    }

    public static void Code(Context context, final AppInfo appInfo) {
        if (appInfo == null) {
            fh.V("PPSAppDownloadManager", "appInfo is empty.");
        } else {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.3
                @Override // java.lang.Runnable
                public void run() {
                    com.huawei.openalliance.ad.download.a Code = com.huawei.openalliance.ad.download.a.Code();
                    if (Code != null) {
                        Code.Code(AppInfo.this.Code());
                    }
                }
            });
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.4
                @Override // java.lang.Runnable
                public void run() {
                    com.huawei.openalliance.ad.download.a Code = com.huawei.openalliance.ad.download.a.Code();
                    if (Code != null) {
                        Code.Code(AppInfo.this);
                    }
                }
            });
        }
    }

    private boolean V(com.huawei.openalliance.ad.inter.data.d dVar) {
        return I(dVar) && Z(dVar.E());
    }

    private void Code(Context context, com.huawei.openalliance.ad.inter.data.d dVar, AppInfo appInfo, String str) {
        if (dVar == null || dVar.q() == null) {
            return;
        }
        String str2 = I(appInfo) ? v.F : "download";
        if (appInfo != null && "11".equals(appInfo.y())) {
            str2 = "restore";
        }
        if (dVar instanceof com.huawei.openalliance.ad.inter.data.l) {
            com.huawei.openalliance.ad.inter.data.l lVar = (com.huawei.openalliance.ad.inter.data.l) dVar;
            if (lVar.g_() != null) {
                fh.V("PPSAppDownloadManager", "fastAppClickInfo is %s ", lVar.g_());
                jk.Code(context, dVar.q(), lVar.g_(), 0, 0, str2, 6, str);
                return;
            }
        }
        jk.Code(context, dVar.q(), 0, 0, str2, 6, str);
    }

    private void Code(Context context, com.huawei.openalliance.ad.inter.data.d dVar, String str) {
        if (dVar == null || dVar.q() == null) {
            return;
        }
        if (dVar instanceof com.huawei.openalliance.ad.inter.data.l) {
            com.huawei.openalliance.ad.inter.data.l lVar = (com.huawei.openalliance.ad.inter.data.l) dVar;
            if (lVar.g_() != null) {
                fh.V("PPSAppDownloadManager", "fastAppClickInfo is %s ", lVar.g_());
                jk.Code(context, dVar.q(), lVar.g_(), 0, 0, "app", 6, str);
                return;
            }
        }
        jk.Code(context, dVar.q(), 0, 0, "app", 6, str);
    }

    private void Code(AppInfo appInfo) {
        if (appInfo == null || !"11".equals(appInfo.y())) {
            return;
        }
        this.Code.Code(appInfo, this.b);
    }

    private void Code(com.huawei.openalliance.ad.inter.data.d dVar, AppDownloadTask appDownloadTask) {
        RewardVerifyConfig P = dVar.P();
        if (P != null) {
            appDownloadTask.S(P.getData());
            appDownloadTask.F(P.getUserId());
            AdContentData f = appDownloadTask.f();
            if (f != null) {
                f.q(P.getData());
                f.r(P.getUserId());
            }
        }
        if (dVar.q() != null) {
            AdContentData q = dVar.q();
            if (!TextUtils.isEmpty(q.L())) {
                appDownloadTask.Z(q.L());
            }
            if (!TextUtils.isEmpty(q.aE())) {
                appDownloadTask.b(q.aE());
            }
            if (q.aF() >= 0) {
                appDownloadTask.C(q.aF());
            }
        }
        appDownloadTask.C(dVar.d());
        appDownloadTask.Code(this.F);
        appDownloadTask.V(this.F);
        appDownloadTask.I(Integer.valueOf(this.S));
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public void Code(Integer num) {
        this.F = num;
    }

    private void Code(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        fh.Code("PPSAppDownloadManager", "update uniqueIdMap, pkg: %s, uniqueId: %s", str, str2);
        this.C.put(str, new Pair<>(str2, Long.valueOf(z.Code())));
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.openalliance.ad.download.app.PPSAppDownloadManager.6
            @Override // java.lang.Runnable
            public void run() {
                PPSAppDownloadManager.this.V();
            }
        });
    }

    @Override // com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager
    public void Code(boolean z) {
        this.f5783a = z;
    }

    private boolean Code() {
        return this.F.intValue() == 14 || this.F.intValue() == 10005;
    }

    private boolean Code(Context context, AdContentData adContentData) {
        return (adContentData == null || adContentData.y() == null || adContentData.j() != 7 || com.huawei.openalliance.ad.utils.h.Code(context, adContentData.y().Code())) ? false : true;
    }
}
