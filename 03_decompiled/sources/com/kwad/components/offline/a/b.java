package com.kwad.components.offline.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.sdk.components.d;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.bz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.core.offline.b.a<IAdInnerEcOfflineCompo> {
    private static Handler iS;

    public static final class a {
        private static final b awh = new b();
    }

    private static b Ai() {
        return a.awh;
    }

    @InvokeBy(invokerClass = com.kwad.components.core.offline.b.b.class, methodId = "initOC")
    public static void aU(Context context) {
        Ai().init(context);
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String getTag() {
        return "AdInnerEcInitModule";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final boolean isEnabled() {
        return ((Boolean) e.b(com.kwad.sdk.core.config.c.aPI)).booleanValue() && bz.aD(((f) ServiceProvider.get(f.class)).getApiVersion(), (String) e.b(com.kwad.sdk.core.config.c.aPN));
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tA() {
        return "https://p2-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/adInnerEc/ks_so-adInnerEcNoSoRelease-4.10.30.2-08303dddd3-280.zip";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tB() {
        return "0984ab7e4173f1240f90ed23696757e9";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tC() {
        return "ks_adinnerec_410302";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tD() {
        return IAdInnerEcOfflineCompo.IMPL;
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tx() {
        return "INNEREC";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String ty() {
        return IAdInnerEcOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.b.a
    public final String tz() {
        return "4.10.30.2";
    }

    @Override // com.kwad.components.core.offline.b.a
    public final /* bridge */ /* synthetic */ void a(Context context, boolean z, IAdInnerEcOfflineCompo iAdInnerEcOfflineCompo) {
        a(context, iAdInnerEcOfflineCompo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(com.kwad.components.core.offline.a.a.a aVar) {
        com.kwad.sdk.core.d.c.d("AdInnerEcInitModule", ": setHostProvider 执行：");
        if (ServiceProvider.TU() != null) {
            aVar.tr();
        }
    }

    private void a(Context context, final IAdInnerEcOfflineCompo iAdInnerEcOfflineCompo) {
        iAdInnerEcOfflineCompo.init(context, new c(), new InitCallBack() { // from class: com.kwad.components.offline.a.b.1
            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onError(int i) {
                b.this.bg(i);
            }

            @Override // com.kwad.components.offline.api.InitCallBack
            public final void onSuccess(boolean z) {
                try {
                    com.kwad.sdk.core.d.c.d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件初始化成功");
                    final com.kwad.components.offline.a.a aVar = new com.kwad.components.offline.a.a(iAdInnerEcOfflineCompo);
                    d.a(com.kwad.components.core.offline.a.a.a.class, aVar);
                    b.this.tw();
                    if (b.iS == null) {
                        Handler unused = b.iS = new Handler(Looper.getMainLooper());
                    }
                    b.iS.postDelayed(new Runnable() { // from class: com.kwad.components.offline.a.b.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            b bVar = b.this;
                            b.a(aVar);
                        }
                    }, 3000L);
                    com.kwad.sdk.core.d.c.d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件 注册 完成：");
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.d("AdInnerEcInitModule", "onOfflineCompoLoaded: 电商内循环离线组件 异常：" + th.getMessage());
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }
}
