package com.kwad.components.ad.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.j.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ai;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements Runnable {
    private static final Handler re = new Handler(Looper.getMainLooper());
    private static volatile boolean ri;
    private final long rf;
    private final AdTemplate rg;
    private boolean rh = false;

    @Nullable
    private d rj;

    public c(@NonNull com.kwad.components.core.internal.api.a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        this.rg = adTemplate;
        long dg = com.kwad.sdk.core.response.b.a.dg(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        this.rf = dg;
        com.kwad.sdk.core.d.c.d("PushAdManager", "PushAdManager create adTemplate: " + adTemplate.hashCode() + ", " + dg);
    }

    public static /* synthetic */ boolean access$002(boolean z) {
        ri = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void gd() {
        d dVar;
        if (!b.fY().ga()) {
            com.kwad.sdk.core.d.c.d("PushAdManager", "run preCheckResult false");
            return;
        }
        ri = false;
        if (this.rh || (dVar = this.rj) == null || !dVar.gi()) {
            return;
        }
        this.rh = true;
        this.rj.c(new com.kwad.components.ad.b.a.b() { // from class: com.kwad.components.ad.i.c.3
            @Override // com.kwad.components.ad.b.a.b
            public final void W() {
                ai.bb(System.currentTimeMillis());
                e.gl().gh();
            }

            @Override // com.kwad.components.ad.b.a.b
            public final void X() {
                com.kwad.sdk.core.d.c.d("PushAdManager", "onAdClose: ");
                e.gl().gj();
                b.fY().a(c.this);
            }
        });
    }

    public final void d(com.kwad.components.core.internal.api.a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        if (!adTemplate.equals(this.rg)) {
            com.kwad.sdk.core.d.c.d("PushAdManager", "onAdExit not current ad");
            return;
        }
        com.kwad.sdk.core.d.c.d("PushAdManager", "onAdExit showPushAdDelayTime: " + this.rf + ", adTemplate: " + adTemplate.hashCode());
        if (aVar.supportPushAd()) {
            a(1000001, this, this.rf);
        }
    }

    public final void gc() {
        com.kwad.sdk.core.d.c.w("PushAdManager", "startRequestPushAd processingPush: " + ri);
        if (ri || this.rg.mAdScene == null) {
            return;
        }
        ri = true;
        com.kwad.components.core.j.a.b(this.rg.mAdScene, new a.InterfaceC0720a() { // from class: com.kwad.components.ad.i.c.1
            @Override // com.kwad.components.core.j.a.InterfaceC0720a
            public final void e(@Nullable List<com.kwad.components.core.j.c> list) {
                com.kwad.sdk.core.d.c.d("PushAdManager", "onInnerAdLoad: " + list);
                if (list == null || list.size() <= 0) {
                    c.access$002(false);
                    return;
                }
                AdTemplate adTemplate = list.get(0).getAdTemplate();
                if (!com.kwad.sdk.core.response.b.a.de(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
                    c.access$002(false);
                    com.kwad.sdk.core.d.c.d("PushAdManager", "pushAdInfo templateId invalid");
                } else {
                    com.kwad.sdk.core.d.c.d("PushAdManager", "loadPushTK");
                    c.this.rj = new d(ServiceProvider.getContext(), adTemplate);
                }
            }

            @Override // com.kwad.components.core.j.a.InterfaceC0720a
            public final void onError(int i, String str) {
                com.kwad.sdk.core.d.c.d("PushAdManager", "onError: " + str);
                c.access$002(false);
            }

            @Override // com.kwad.components.core.j.a.InterfaceC0720a
            public final void onRequestResult(int i) {
            }
        });
    }

    public final void ge() {
        com.kwad.sdk.core.d.c.d("PushAdManager", "onOutSDKPage: ");
        if (re.hasMessages(1000001)) {
            return;
        }
        com.kwad.sdk.core.d.c.d("PushAdManager", "onOutSDKPage: sendMessageDelay MSG_WHAT_PAGE_OUT");
        a(1000002, this, 500L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.kwad.components.core.e.a.e.pg().isShowing()) {
            com.kwad.components.core.e.a.e.pg().a(new com.kwad.components.core.e.a.c() { // from class: com.kwad.components.ad.i.c.2
                @Override // com.kwad.components.core.e.a.c, com.kwad.components.core.e.a.b
                public final void gf() {
                    com.kwad.components.core.e.a.e.pg().b(this);
                    c.this.gd();
                }
            });
        } else {
            gd();
        }
    }

    private static void a(int i, Runnable runnable, long j) {
        Handler handler = re;
        Message obtain = Message.obtain(handler, runnable);
        obtain.what = i;
        handler.sendMessageDelayed(obtain, j);
    }
}
