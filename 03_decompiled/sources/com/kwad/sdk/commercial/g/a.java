package com.kwad.sdk.commercial.g;

import android.content.Context;
import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.ksad.annotation.invoker.InvokeBy;
import com.kuaishou.weapon.p0.t;
import com.kwad.sdk.core.c.b;
import com.kwad.sdk.core.c.d;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.i.g;
import com.kwad.sdk.i.h;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.d.a.a {
    private final AtomicBoolean mHasInit;

    /* renamed from: com.kwad.sdk.commercial.g.a$a, reason: collision with other inner class name */
    public static final class C0776a {
        private static final a aJO = new a(0);
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static a Ir() {
        return C0776a.aJO;
    }

    @InvokeBy(invokerClass = c.class, methodId = "registerLogger")
    public static void register() {
        c.a(Ir());
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void d(String str, String str2) {
        h.RG().g(t.t, str, str2);
    }

    public final void dA(String str) {
        try {
            if (this.mHasInit.get()) {
                return;
            }
            Context TU = ServiceProvider.TU();
            final f fVar = (f) ServiceProvider.get(f.class);
            h.RG().a(str, g.RB().gN(ServiceProvider.getSDKConfig().appId).gO(ServiceProvider.getSdkVersion()).gP(bf.getOaid()).gS(bf.dN(TU)).gQ(bf.getDeviceId()).gR(bf.dO(TU)).n(fVar.FB()).cc(com.kwad.sdk.components.g.encryptDisable()).gT(fVar.FA()).i(fVar.FD()).o(fVar.FC()), new com.kwad.sdk.i.f() { // from class: com.kwad.sdk.commercial.g.a.1
                @Override // com.kwad.sdk.i.f
                public final void a(String str2, Map<String, String> map, String str3) {
                    fVar.a(str2, map, str3);
                }

                @Override // com.kwad.sdk.i.f
                public final String av(String str2) {
                    return fVar.av(str2);
                }
            });
            b.LQ();
            b.a(new d() { // from class: com.kwad.sdk.commercial.g.a.2
                @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
                public final void onBackToBackground() {
                    super.onBackToBackground();
                }

                @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
                public final void onBackToForeground() {
                    super.onBackToForeground();
                    i.schedule(new bi() { // from class: com.kwad.sdk.commercial.g.a.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            h.RG().RH();
                        }
                    }, 3L, TimeUnit.SECONDS);
                }
            });
            this.mHasInit.set(true);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void e(String str, String str2) {
        h.RG().g(nt.h, str, str2);
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void i(String str, String str2) {
        h.RG().g("i", str, str2);
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void printStackTraceOnly(Throwable th) {
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void v(String str, String str2) {
        h.RG().g("v", str, str2);
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void w(String str, String str2) {
        h.RG().g(IAdInterListener.AdReqParam.WIDTH, str, str2);
    }

    private a() {
        this.mHasInit = new AtomicBoolean(false);
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void v(String str, String str2, boolean z) {
        h.RG().g("v", str, str2);
    }

    @Override // com.kwad.sdk.core.d.a.a
    public final void w(String str, String str2, boolean z) {
        h.RG().g(IAdInterListener.AdReqParam.WIDTH, str, str2);
    }
}
