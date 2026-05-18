package com.kwad.components.core.innerEc.live;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.innerEc.e;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.slide.LiveDetailActivity;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.utils.ab;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    @Nullable
    public static a ST;
    private static AtomicBoolean SU = new AtomicBoolean(false);

    public static void b(Context context, final AdTemplate adTemplate, final a.C0705a c0705a) {
        com.kwad.components.core.innerEc.logger.a.aO(adTemplate);
        ST = new a() { // from class: com.kwad.components.core.innerEc.live.b.1
            @Override // com.kwad.components.core.innerEc.live.a
            public final void rr() {
                c.d("FullLiveModule", "FullLiveModule onLaunchSuccess");
            }

            @Override // com.kwad.components.core.innerEc.live.a
            public final void rs() {
                c.d("FullLiveModule", "FullLiveModule onLaunchFail");
                AdTemplate.this.setHasInnerEcFailed(true);
                com.kwad.components.core.innerEc.logger.a.k(AdTemplate.this, "onLaunchFail");
                a.C0705a c0705a2 = c0705a;
                if (c0705a2 != null) {
                    f.G(c0705a2);
                }
                b.ST = null;
            }
        };
        StringBuilder sb = new StringBuilder();
        sb.append(e.qR().getUserId());
        String sb2 = sb.toString();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        LiveInfo liveInfo = adTemplate.liveInfo;
        liveInfo.kwaiUserId = sb2;
        liveInfo.deeplink = com.kwad.sdk.core.response.b.a.cY(eM);
        long fj = com.kwad.sdk.core.response.b.e.fj(adTemplate);
        if (com.kwad.sdk.core.response.b.e.eG(adTemplate) != 2 || c0705a == null || c0705a.eb() != 115 || fj == 0) {
            adTemplate.liveInfo.shopItemId = "";
        } else {
            adTemplate.liveInfo.shopItemId = String.valueOf(fj);
        }
        LiveDetailActivity.launch(context, adTemplate.createAdResultData());
    }

    public static void c(Application application) {
        if (SU.get()) {
            return;
        }
        com.kwad.components.core.emotion.a.a(application);
        SU.set(true);
    }

    public static boolean rt() {
        boolean z = false;
        try {
            if (ab.a("java.lang.String", "join", new Class[]{CharSequence.class, Iterable.class}) != null) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        c.d("FullLiveModule", "checkEnv envEnable" + z);
        return z;
    }
}
