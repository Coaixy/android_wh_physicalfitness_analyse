package com.kwad.components.core.e.d;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.hihonor.adsdk.base.ErrorCode;
import com.kwad.components.core.e.c.b;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.sdk.api.KsApkDownloadListener;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.adlog.c;
import com.kwad.sdk.core.diskcache.ApkCacheManager;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.ag;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.v;
import com.kwad.sdk.wrapper.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements NetworkMonitor.a, com.kwad.sdk.core.download.c, com.kwad.sdk.core.webview.a {
    private boolean QA;
    private a QB;
    private DialogInterface.OnShowListener QC;
    private List<KsAppDownloadListener> QD;

    @NonNull
    private AdTemplate Qz;
    private boolean downloadPauseEnable;
    private Handler iS;

    @NonNull
    private AdInfo mAdInfo;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private JSONObject mReportExtData;

    public interface a {
        boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener);
    }

    public d(@NonNull AdTemplate adTemplate, JSONObject jSONObject, KsAppDownloadListener ksAppDownloadListener) {
        this.iS = new Handler(Looper.getMainLooper());
        this.QD = new ArrayList();
        this.Qz = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.mReportExtData = jSONObject;
        if (ksAppDownloadListener != null) {
            b(ksAppDownloadListener);
        }
        pY();
        this.downloadPauseEnable = com.kwad.sdk.core.response.b.a.cM(com.kwad.sdk.core.response.b.e.eM(this.Qz));
        pX();
        com.kwad.sdk.a.a.c.Hh().br(this.Qz);
    }

    private int A(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        int E = E(c0705a);
        if (E == 1) {
            if (com.kwad.sdk.core.response.b.b.dL(adTemplate)) {
                com.kwad.components.core.e.c.b.a(context, new b.a().aD(adTemplate).am(com.kwad.sdk.core.response.b.b.dK(adTemplate)).a(this.QC).c(this.mOnDismissListener).pv());
            }
            return 8;
        }
        if (E == 2) {
            return d(c0705a.getContext(), c0705a.getAdTemplate());
        }
        if (E == 3) {
            return 1;
        }
        if (B(c0705a)) {
            return 8;
        }
        return qk();
    }

    private boolean B(a.C0705a c0705a) {
        if (c0705a.pK() || this.mAdInfo.status == 4 || !com.kwad.sdk.core.response.b.b.dO(this.Qz) || !C(c0705a)) {
            return false;
        }
        return com.kwad.components.core.e.c.b.a(c0705a.getContext(), new b.a().aD(this.Qz).am(com.kwad.sdk.core.response.b.b.dN(this.Qz)).a(this.QC).c(this.mOnDismissListener).pv());
    }

    private static boolean C(a.C0705a c0705a) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate());
        if (com.kwad.sdk.core.response.b.a.bA(eM) && (DownloadLandPageActivity.showingAdWebViewLandPage || AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity || c0705a.getAdTemplate().isWebViewDownload)) {
            return true;
        }
        return com.kwad.sdk.core.response.b.a.bB(eM) && !aq.isWifiConnected(c0705a.getContext());
    }

    private int D(a.C0705a c0705a) {
        Activity activityFromContext = m.getActivityFromContext(c0705a.getContext());
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.W(this.mAdInfo) || c0705a.pB() || c0705a.pG()) {
            return qh();
        }
        c0705a.aA(1);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        return 18;
    }

    public static int E(a.C0705a c0705a) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate());
        if (eM.downloadSafeInfo.complianceInfo == null) {
            return 0;
        }
        int dY = c0705a.dY();
        return dY != 2 ? dY != 3 ? eM.downloadSafeInfo.complianceInfo.actionBarType : eM.downloadSafeInfo.complianceInfo.materialJumpType : eM.downloadSafeInfo.complianceInfo.describeBarType;
    }

    private void pY() {
        com.kwad.sdk.core.download.b.Lt();
        int ew = com.kwad.sdk.core.download.b.ew(qa());
        if (ew != 0) {
            this.mAdInfo.status = ew;
        }
        qe();
        qd();
    }

    private boolean qc() {
        if (Build.VERSION.SDK_INT < 29) {
            if (this.Qz.mIsFromContent && com.kwad.sdk.core.config.e.Jf()) {
                r2 = qi();
                if (r2) {
                    com.kwad.sdk.core.adlog.c.cn(this.Qz);
                }
            } else if (!this.Qz.mIsFromContent && com.kwad.sdk.core.config.e.JL()) {
                boolean az = com.kwad.components.core.m.b.az(ServiceProvider.getContext());
                com.kwad.sdk.core.d.c.d("ApkDownloadHelper", "handleForceOpenApp enableForceOpen: " + az);
                r2 = az ? qi() : false;
                if (r2) {
                    com.kwad.sdk.core.adlog.c.co(this.Qz);
                }
            }
        }
        return r2;
    }

    private void qd() {
        this.iS.post(new bi() { // from class: com.kwad.components.core.e.d.d.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ArrayList<KsAppDownloadListener> arrayList = new ArrayList(d.this.QD.size());
                arrayList.addAll(d.this.QD);
                for (KsAppDownloadListener ksAppDownloadListener : arrayList) {
                    if (ksAppDownloadListener != null) {
                        d.this.a(ksAppDownloadListener);
                    }
                }
            }
        });
    }

    private boolean qg() {
        a aVar = this.QB;
        if (aVar != null) {
            return aVar.handleDownloadDialog(new DialogInterface.OnClickListener() { // from class: com.kwad.components.core.e.d.d.4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i == -1) {
                        switch (d.this.mAdInfo.status) {
                            case 0:
                            case 1:
                            case 5:
                            case 6:
                            case 7:
                                d.this.qk();
                                break;
                            case 4:
                                d.this.qm();
                                break;
                            case 8:
                            case 9:
                            case 11:
                                d.this.qj();
                                break;
                            case 12:
                                d.this.qh();
                                break;
                        }
                    }
                }
            });
        }
        return false;
    }

    private boolean qi() {
        Context context = ServiceProvider.getContext();
        if (e.a(new a.C0705a(context).aF(this.Qz), 1) == 1) {
            return true;
        }
        boolean az = au.az(context, com.kwad.sdk.core.response.b.a.aC(this.mAdInfo));
        if (az) {
            com.kwad.sdk.core.adlog.c.cm(this.Qz);
        }
        return az;
    }

    private int qn() {
        this.Qz.downLoadType = 1;
        qk();
        return 5;
    }

    private boolean x(a.C0705a c0705a) {
        boolean l = com.kwad.sdk.utils.f.l(c0705a.getContext(), this.Qz);
        if (l) {
            com.kwad.sdk.core.adlog.c.n(this.Qz, 0);
        }
        return l;
    }

    private int y(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        if (com.kwad.sdk.utils.f.a(context, com.kwad.sdk.core.response.b.a.db(this.mAdInfo), this.Qz)) {
            com.kwad.sdk.core.adlog.c.n(this.Qz, 1);
            return 11;
        }
        if (x(c0705a)) {
            return 11;
        }
        if (qg()) {
            return 10;
        }
        if (!aq.isNetworkConnected(context)) {
            ae.V(context, ag.dk(context));
            return 2;
        }
        if (c0705a.pR() && com.kwad.sdk.core.config.e.Jx()) {
            return z(c0705a);
        }
        if (com.kwad.sdk.core.response.b.e.fb(this.Qz) && c0705a.pT() != 2) {
            return d(c0705a.getContext(), c0705a.getAdTemplate());
        }
        if (c0705a.pN()) {
            return A(c0705a);
        }
        if (B(c0705a)) {
            return 8;
        }
        return qk();
    }

    private int z(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        int pS = c0705a.pS();
        if (pS == 1) {
            return qk();
        }
        if (pS != 2) {
            return 1;
        }
        if (!com.kwad.sdk.core.response.b.b.dL(adTemplate)) {
            return 8;
        }
        com.kwad.components.core.e.c.b.a(context, new b.a().aD(adTemplate).am(com.kwad.sdk.core.response.b.b.dK(adTemplate)).a(this.QC).c(this.mOnDismissListener).pv());
        return 8;
    }

    public final void aI(int i) {
        this.Qz.downloadSource = i;
    }

    @Override // com.kwad.sdk.core.download.c
    public final void b(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            if (this.mAdInfo.status != 4 && eVar.Lx()) {
                com.kwad.sdk.core.adlog.c.a(this.Qz, this.mReportExtData);
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.by(this.Qz);
            }
            this.mAdInfo.status = 4;
            qd();
        }
    }

    public final void clear() {
        qo();
    }

    @Override // com.kwad.sdk.core.download.c
    public final void f(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            qe();
            if (eVar.Lx()) {
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.bE(this.Qz);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.c
    public final void g(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str) && eVar.Lx()) {
            eVar.Lw();
            com.kwad.sdk.core.adlog.c.cl(this.Qz);
            com.kwad.sdk.commercial.a.a.bB(this.Qz);
        }
    }

    public final void pX() {
        com.kwad.sdk.core.download.b.Lt().a(this, this.Qz);
        if (com.kwad.sdk.core.config.e.JX()) {
            NetworkMonitor.getInstance().a(ServiceProvider.getContext(), this, this.Qz);
        }
    }

    public final int pZ() {
        qe();
        int i = this.mAdInfo.status;
        if (i == 3) {
            return 2;
        }
        return i;
    }

    @Override // com.kwad.sdk.core.download.c
    public final String qa() {
        return this.mAdInfo.downloadId;
    }

    @Override // com.kwad.sdk.core.download.c
    public final String qb() {
        return this.mAdInfo.adBaseInfo.appPackageName;
    }

    public final void qe() {
        if (au.ax(ServiceProvider.getContext(), this.mAdInfo.adBaseInfo.appPackageName)) {
            this.mAdInfo.status = 12;
            return;
        }
        AdInfo adInfo = this.mAdInfo;
        if (adInfo.status == 12) {
            adInfo.status = 0;
            adInfo.progress = 0;
        }
        int i = adInfo.status;
        if (i == 8 || i == 9) {
            String str = adInfo.downloadFilePath;
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                AdInfo adInfo2 = this.mAdInfo;
                adInfo2.status = 0;
                adInfo2.progress = 0;
            }
        }
        AdInfo adInfo3 = this.mAdInfo;
        if (adInfo3.status == 0) {
            String J = com.kwad.sdk.core.download.a.J(adInfo3);
            if (TextUtils.isEmpty(J) || !new File(J).exists()) {
                return;
            }
            AdInfo adInfo4 = this.mAdInfo;
            adInfo4.downloadFilePath = J;
            adInfo4.status = 8;
        }
    }

    @NonNull
    public final AdTemplate qf() {
        return this.Qz;
    }

    public final int qh() {
        i.execute(new bi() { // from class: com.kwad.components.core.e.d.d.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
            }
        });
        if (!au.az(ServiceProvider.getContext(), com.kwad.sdk.core.response.b.a.aC(this.mAdInfo))) {
            return 6;
        }
        com.kwad.sdk.core.adlog.c.cm(this.Qz);
        return 6;
    }

    public final int qj() {
        au.a(this.mAdInfo.downloadFilePath, new au.a() { // from class: com.kwad.components.core.e.d.d.6
            @Override // com.kwad.sdk.utils.au.a
            public final void d(Throwable th) {
                com.kwad.sdk.commercial.a.a.j(d.this.Qz, ErrorCode.d.hnadse, Log.getStackTraceString(th));
            }

            @Override // com.kwad.sdk.utils.au.a
            public final void qp() {
                com.kwad.sdk.core.adlog.c.k(d.this.Qz, 1);
                com.kwad.sdk.commercial.a.a.bC(d.this.Qz);
            }
        });
        return 7;
    }

    public final int qk() {
        com.kwad.sdk.core.download.a.K(this.mAdInfo);
        return 3;
    }

    public final int ql() {
        com.kwad.sdk.core.download.a.et(this.mAdInfo.downloadId);
        return 4;
    }

    public final int qm() {
        this.Qz.downLoadType = 2;
        qk();
        return 5;
    }

    @Override // com.kwad.sdk.core.webview.a
    public final void qo() {
        List<KsAppDownloadListener> list = this.QD;
        if (list != null) {
            list.clear();
        }
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.QC = onShowListener;
    }

    public final int u(a.C0705a c0705a) {
        int i = this.mAdInfo.status;
        if (i != 0 && i != 1) {
            switch (i) {
                case 4:
                case 5:
                case 6:
                case 7:
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                    return qj();
                case 12:
                    return D(c0705a);
                default:
                    return 0;
            }
        }
        return x(c0705a) ? 11 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int v(a.C0705a c0705a) {
        this.QA = false;
        qe();
        switch (this.mAdInfo.status) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
                return y(c0705a);
            case 2:
            case 3:
                if (c0705a.pI() && this.downloadPauseEnable) {
                    return ql();
                }
                return 0;
            case 4:
                return qm();
            case 8:
            case 9:
            case 11:
                return qj();
            case 10:
            default:
                return 0;
            case 12:
                return D(c0705a);
        }
    }

    public final boolean w(a.C0705a c0705a) {
        return this.mAdInfo.status == 0 && x(c0705a);
    }

    @Override // com.kwad.sdk.core.download.c
    public final void a(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 1;
            qd();
            if (eVar.Lx()) {
                this.mAdInfo.mStartDownloadTime = SystemClock.elapsedRealtime();
                com.kwad.sdk.core.adlog.c.ck(this.Qz);
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.x(this.Qz);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.c
    public final void c(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            WeakHashMap<String, Integer> weakHashMap = com.kwad.sdk.core.download.b.aRk;
            Integer num = weakHashMap.get(str);
            if (num != null && num.intValue() == 2) {
                this.Qz.downLoadType = 2;
                weakHashMap.remove(str);
            }
            if (this.mAdInfo.status != 2 && eVar.Lx()) {
                com.kwad.sdk.core.adlog.c.b(this.Qz, this.mReportExtData);
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.bz(this.Qz);
            }
            this.mAdInfo.status = 2;
            qd();
        }
    }

    @Override // com.kwad.sdk.core.download.c
    public final void d(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            if (this.mAdInfo.status != 5 && eVar.Lx()) {
                com.kwad.sdk.core.adlog.c.d(this.Qz, this.mReportExtData);
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.bA(this.Qz);
            }
            com.kwad.sdk.a.a.c.Hh().bs(this.Qz);
            com.kwad.sdk.a.a.b.He().bn(this.Qz);
            this.mAdInfo.status = 5;
            qd();
        }
    }

    public final void e(JSONObject jSONObject) {
        this.mReportExtData = jSONObject;
    }

    @Override // com.kwad.sdk.core.download.c
    public final void e(String str, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 9;
            qd();
            if (eVar.Lx()) {
                com.kwad.sdk.core.adlog.c.k(this.Qz, 2);
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.bC(this.Qz);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.c
    public final void b(String str, String str2, com.kwad.sdk.core.download.e eVar) {
        final boolean z;
        this.mAdInfo.status = 12;
        qd();
        if (eVar.Lx()) {
            com.kwad.sdk.core.adlog.c.e(this.Qz, this.mReportExtData);
            eVar.Lw();
            com.kwad.sdk.commercial.a.a.bD(this.Qz);
            z = qc();
            com.kwad.sdk.a.a.c.Hh().bu(this.Qz);
            com.kwad.sdk.a.a.c.Hh().bs(this.Qz);
            com.kwad.sdk.a.a.b.He().bn(this.Qz);
            com.kwad.components.core.e.a.e.pg().aA(this.Qz);
            com.kwad.sdk.core.a.ID().dT(qa());
        } else {
            z = false;
        }
        i.execute(new bi() { // from class: com.kwad.components.core.e.d.d.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
            }
        });
    }

    @Override // com.kwad.sdk.core.download.c
    public final void a(String str, int i, int i2, int i3) {
        if (this.mAdInfo.downloadId.equals(str)) {
            AdInfo adInfo = this.mAdInfo;
            adInfo.status = 3;
            adInfo.progress = i;
            adInfo.soFarBytes = i2;
            adInfo.totalBytes = i3;
            qd();
        }
    }

    public final void d(KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        qe();
        a(ksAppDownloadListener);
    }

    public d(@NonNull AdTemplate adTemplate, @NonNull KsAppDownloadListener ksAppDownloadListener) {
        this(adTemplate, null, ksAppDownloadListener);
    }

    private static int d(Context context, AdTemplate adTemplate) {
        if (context == null || adTemplate == null) {
            return 9;
        }
        DownloadLandPageActivity.launch(context, adTemplate, false);
        return 9;
    }

    public final void c(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.QD.remove(ksAppDownloadListener);
        } else {
            this.iS.post(new bi() { // from class: com.kwad.components.core.e.d.d.8
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    d.this.QD.remove(ksAppDownloadListener);
                }
            });
        }
    }

    public d(@NonNull AdTemplate adTemplate, JSONObject jSONObject) {
        this(adTemplate, jSONObject, null);
    }

    public d(@NonNull AdTemplate adTemplate) {
        this(adTemplate, null, null);
    }

    public d(@NonNull AdTemplate adTemplate, KsAppDownloadListener ksAppDownloadListener, String str, String str2) {
        this(adTemplate, null, null);
        AdInfo adInfo = this.mAdInfo;
        adInfo.adConversionInfo.appDownloadUrl = str;
        adInfo.adBaseInfo.appPackageName = str2;
        adInfo.downloadId = an.md5(str);
    }

    @Override // com.kwad.sdk.core.download.c
    public final void a(String str, String str2, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            AdInfo adInfo = this.mAdInfo;
            adInfo.downloadFilePath = str2;
            adInfo.progress = 100;
            adInfo.status = 8;
            qd();
            if (eVar.Lx()) {
                eVar.Lw();
                com.kwad.sdk.core.adlog.c.c(this.Qz, this.mReportExtData);
                com.kwad.sdk.commercial.a.a.k(this.Qz, SystemClock.elapsedRealtime() - this.mAdInfo.mStartDownloadTime);
                com.kwad.sdk.core.a.ID().e(str, this.Qz);
                i.execute(new Runnable() { // from class: com.kwad.components.core.e.d.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
                    }
                });
                com.kwad.sdk.a.a.c.Hh().bt(this.Qz);
                com.kwad.sdk.a.a.c.Hh().br(this.Qz);
                com.kwad.sdk.a.a.b.He().bm(this.Qz);
                ApkCacheManager.getInstance().Lg();
            }
        }
    }

    @UiThread
    public final void b(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.QD.contains(ksAppDownloadListener)) {
                this.QD.add(0, ksAppDownloadListener);
            }
        } else {
            this.iS.post(new bi() { // from class: com.kwad.components.core.e.d.d.7
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (d.this.QD.contains(ksAppDownloadListener)) {
                        return;
                    }
                    d.this.QD.add(0, ksAppDownloadListener);
                }
            });
        }
        qe();
        a(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.core.download.c
    public final void a(String str, int i, String str2, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 7;
            qd();
            if (eVar.Lx()) {
                c.a aVar = new c.a(i, str2);
                com.kwad.sdk.core.adlog.c.a(this.Qz, aVar);
                com.kwad.components.core.p.a.vK().a(this.Qz, this.mAdInfo.adConversionInfo.appDownloadUrl, aVar.toJson().toString());
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.i(this.Qz, i, str2);
            }
            if (this.mAdInfo.adConversionInfo.retryH5TimeStep <= 0 || this.QA) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            AdInfo adInfo = this.mAdInfo;
            if (elapsedRealtime - adInfo.mStartDownloadTime >= adInfo.adConversionInfo.retryH5TimeStep || TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aW(adInfo))) {
                return;
            }
            AdWebViewActivityProxy.launch(ServiceProvider.getContext(), this.Qz);
            this.QA = true;
        }
    }

    @Override // com.kwad.sdk.core.download.c
    public final void a(String str, Throwable th, com.kwad.sdk.core.download.e eVar) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 11;
            qd();
            if (eVar.Lx()) {
                eVar.Lw();
                com.kwad.sdk.commercial.a.a.j(this.Qz, ErrorCode.d.hnadse, Log.getStackTraceString(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NonNull KsAppDownloadListener ksAppDownloadListener) {
        int Gi = com.kwad.sdk.core.config.e.Gi();
        boolean Gh = com.kwad.sdk.core.config.e.Gh();
        com.kwad.sdk.core.d.c.d("ApkDownloadHelper", "DownloadProgressTransformUtil  go in updateDownloadProgress");
        AdInfo adInfo = this.mAdInfo;
        int a2 = v.a(adInfo.soFarBytes, adInfo.totalBytes, Gh, Gi);
        switch (this.mAdInfo.status) {
            case 0:
            case 5:
                ksAppDownloadListener.onIdle();
                break;
            case 1:
                ksAppDownloadListener.onProgressUpdate(0);
                if (ksAppDownloadListener instanceof com.kwad.sdk.core.download.a.a) {
                    ((com.kwad.sdk.core.download.a.a) ksAppDownloadListener).onDownloadStarted();
                    break;
                } else {
                    try {
                        ksAppDownloadListener.onDownloadStarted();
                        break;
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                        return;
                    }
                }
            case 2:
            case 3:
                ksAppDownloadListener.onProgressUpdate(a2);
                break;
            case 4:
                if (ksAppDownloadListener instanceof com.kwad.sdk.core.download.a.a) {
                    ((com.kwad.sdk.core.download.a.a) ksAppDownloadListener).onPaused(a2);
                }
                try {
                    if (ksAppDownloadListener instanceof KsApkDownloadListener) {
                        ((KsApkDownloadListener) ksAppDownloadListener).onPaused(a2);
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 7:
                ksAppDownloadListener.onDownloadFailed();
                break;
            case 8:
            case 9:
                ksAppDownloadListener.onDownloadFinished();
                break;
            case 12:
                ksAppDownloadListener.onInstalled();
                break;
        }
    }

    public final void a(a aVar) {
        this.QB = aVar;
    }

    @Override // com.kwad.sdk.core.NetworkMonitor.a
    public final void a(NetworkMonitor.NetworkState networkState) {
        if (this.mAdInfo.status == 7 && networkState == NetworkMonitor.NetworkState.NETWORK_WIFI) {
            qn();
        }
    }
}
