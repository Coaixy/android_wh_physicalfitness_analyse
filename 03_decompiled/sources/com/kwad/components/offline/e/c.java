package com.kwad.components.offline.e;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.request.h;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.tk.ITkOfflineCompo;
import com.kwad.components.offline.api.tk.TkLoggerReporter;
import com.kwad.components.offline.api.tk.model.report.TKDownloadMsg;
import com.kwad.library.solder.lib.i;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.core.offline.b.a<ITkOfflineCompo> {
    private static long axq;
    private final List<com.kwad.components.core.offline.a.f.a> axp;
    private final AtomicBoolean axr;

    /* renamed from: com.kwad.components.offline.e.c$1, reason: invalid class name */
    public class AnonymousClass1 implements InitCallBack {
        final /* synthetic */ ITkOfflineCompo axs;
        final /* synthetic */ boolean axt;
        final /* synthetic */ long axu;
        final /* synthetic */ long axv;
        final /* synthetic */ Context dx;

        public AnonymousClass1(ITkOfflineCompo iTkOfflineCompo, boolean z, long j, long j2, Context context) {
            this.axs = iTkOfflineCompo;
            this.axt = z;
            this.axu = j;
            this.axv = j2;
            this.dx = context;
        }

        @Override // com.kwad.components.offline.api.InitCallBack
        public final void onError(int i) {
            c.this.bg(i);
        }

        @Override // com.kwad.components.offline.api.InitCallBack
        public final void onSuccess(boolean z) {
            try {
                final b bVar = new b(this.axs);
                com.kwad.sdk.components.d.a(com.kwad.components.core.offline.a.f.c.class, bVar);
                c.this.axr.set(true);
                int i = z ? 2 : 1;
                int i2 = this.axt ? 2 : 1;
                c.this.b(i, i2, SystemClock.elapsedRealtime() - this.axu, this.axv);
                TkLoggerReporter.get().reportTKSOLoad(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setDownloadState(3).setOfflineLoadTime(this.axv).setSoLoadTime(SystemClock.elapsedRealtime() - this.axu).setInitSdkTimeConsuming(SystemClock.elapsedRealtime() - l.Gq().GS()).setThreadPoolCoreSize(i.DP().DJ().Ek()).setOfflineSource(i2).setSoSource(i).toJson());
                c.this.tw();
                h.b(new com.kwad.components.core.request.i() { // from class: com.kwad.components.offline.e.c.1.1
                    @Override // com.kwad.components.core.request.i, com.kwad.components.core.request.h.a
                    public final void d(@NonNull final SdkConfigData sdkConfigData) {
                        super.d(sdkConfigData);
                        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.components.offline.e.c.1.1.1
                            @Override // com.kwad.sdk.utils.bi
                            public final void doTask() {
                                C07561 c07561 = C07561.this;
                                bVar.onConfigRefresh(AnonymousClass1.this.dx, sdkConfigData.toJson());
                            }
                        });
                    }
                });
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    public static final class a {
        private static final c axB = new c(0);
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    public static c As() {
        return a.axB;
    }

    @InvokeBy(invokerClass = com.kwad.components.core.offline.b.b.class, methodId = "initOC")
    public static void aU(Context context) {
        axq = SystemClock.elapsedRealtime();
        As().init(context);
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String getTag() {
        return "TkInitModule";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final boolean isEnabled() {
        return com.kwad.sdk.core.h.a.Oo();
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tA() {
        return "https://p2-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/tk/ks_so-tachikomaNoSoRelease-4.11.20.2-62a6198d22-259.zip";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tB() {
        return "9574c2393e8bc4b0ca9b9c777d6919d9";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tC() {
        return "ks_tk_411202";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tD() {
        return ITkOfflineCompo.IMPL;
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tx() {
        return "TK";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String ty() {
        return ITkOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tz() {
        return "4.11.20.2";
    }

    private c() {
        this.axp = new CopyOnWriteArrayList();
        this.axr = new AtomicBoolean(false);
    }

    public final void b(com.kwad.components.core.offline.a.f.a aVar) {
        if (aVar == null) {
            return;
        }
        this.axp.remove(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2, long j, long j2) {
        Iterator<com.kwad.components.core.offline.a.f.a> it = this.axp.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(i, i2, j, j2);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.offline.b.a
    public void a(Context context, boolean z, ITkOfflineCompo iTkOfflineCompo) {
        iTkOfflineCompo.init(context, new d(), new AnonymousClass1(iTkOfflineCompo, z, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - axq, context));
    }

    public final void a(com.kwad.components.core.offline.a.f.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            if (this.axr.get()) {
                aVar.a(1, 1, 0L, 0L);
            }
            this.axp.add(aVar);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
