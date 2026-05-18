package com.kwad.components.ad.h.a.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.core.webview.c.a {
    public static int qI = 1;
    public static int qJ = 2;
    private com.kwad.sdk.core.webview.c.c qH;
    private int qK;
    private int qL;
    private InterfaceC0648b qN;
    private c qM = new c(this, 0);

    @Nullable
    private Runnable qO = null;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public int qQ;
        public int qR;
    }

    /* renamed from: com.kwad.components.ad.h.a.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0648b {
        void Q(int i);
    }

    private b(int i, int i2) {
        this.qK = i;
        this.qL = i2;
    }

    @Nullable
    public static b I(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        if (!(!com.kwad.sdk.core.response.b.a.bg(eM))) {
            return null;
        }
        if (com.kwad.sdk.core.response.b.a.bO(eM)) {
            return new b(qJ, f(eM));
        }
        int i = eM.adInsertScreenInfo.autoCloseTime;
        if (i > 0) {
            return new b(qI, i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i) {
        com.kwad.sdk.core.d.c.d("RegisterTimer", "updateTimer: " + i + ", mCallBackFunction: " + this.qH);
        if (i >= 0 && this.qH != null) {
            InterfaceC0648b interfaceC0648b = this.qN;
            if (interfaceC0648b != null && i == 0) {
                interfaceC0648b.Q(this.qK);
            }
            a aVar = new a();
            aVar.qR = i;
            aVar.qQ = this.qK;
            com.kwad.sdk.core.webview.c.c cVar = this.qH;
            if (cVar != null) {
                cVar.b(aVar);
            }
        }
    }

    private static int f(AdInfo adInfo) {
        int b = com.kwad.components.ad.interstitial.b.b.b(adInfo);
        if (b <= 0) {
            b = 60;
        }
        int i = adInfo.adInsertScreenInfo.autoCloseTime;
        return i > 0 ? Math.min(b, i) : b;
    }

    public final void au() {
        com.kwad.sdk.core.d.c.d("RegisterTimer", "startTimer: mCallBackFunction: " + this.qH);
        if (this.qH == null) {
            this.qO = new Runnable() { // from class: com.kwad.components.ad.h.a.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.au();
                }
            };
        } else {
            this.qM.X(this.qL);
            by.runOnUiThread(this.qM);
        }
    }

    public final void fW() {
        this.qM.z(true);
    }

    public final void fX() {
        this.qM.z(false);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerTimerListener";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.qH = null;
    }

    public final void a(InterfaceC0648b interfaceC0648b) {
        this.qN = interfaceC0648b;
    }

    public class c implements Runnable {
        private boolean qS;
        private int qT;

        private c() {
            this.qS = false;
            this.qT = -1;
        }

        public final void X(int i) {
            this.qT = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.kwad.sdk.core.d.c.d("RegisterTimer", "TimerRunnable run timerPaused:  " + this.qS + ", currentTime: " + this.qT);
            if (this.qS) {
                by.a(this, null, 1000L);
                return;
            }
            int i = this.qT;
            if (i < 0) {
                return;
            }
            b.this.W(i);
            this.qT--;
            by.a(this, null, 1000L);
        }

        public final void z(boolean z) {
            this.qS = z;
        }

        public /* synthetic */ c(b bVar, byte b) {
            this();
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.qH = cVar;
        Runnable runnable = this.qO;
        if (runnable != null) {
            runnable.run();
            this.qO = null;
        }
    }
}
