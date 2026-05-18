package com.kwad.components.ad.reward.c;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.webview.jshandler.j;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static volatile a uE;
    private g tM;

    @Nullable
    private b uF;
    private volatile boolean uG = false;
    private volatile boolean uH = false;
    private List<WeakReference<j>> uI = new CopyOnWriteArrayList();

    private a() {
    }

    public static a ic() {
        if (uE == null) {
            synchronized (a.class) {
                try {
                    if (uE == null) {
                        uE = new a();
                    }
                } finally {
                }
            }
        }
        return uE;
    }

    private synchronized boolean ie() {
        b bVar = this.uF;
        if (bVar != null) {
            if (bVar.uM == b.uJ) {
                return true;
            }
        }
        return false;
    }

    private boolean isNeoScan() {
        AdGlobalConfigInfo adGlobalConfigInfo = this.tM.mAdResultData.adGlobalConfigInfo;
        return adGlobalConfigInfo != null && adGlobalConfigInfo.neoPageType == 1;
    }

    public final void R(Context context) {
        boolean ie = ie();
        com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "checkStatusAndToast isCurrentHadExtra: " + ie + ", hadToast: " + this.uH);
        if (this.uH || !ie) {
            return;
        }
        this.uH = true;
        ae.V(context, "恭喜获得第2份奖励");
    }

    public final synchronized void a(AdTemplate adTemplate, b bVar) {
        if (adTemplate == null) {
            return;
        }
        try {
            com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "updateExtraReward: " + bVar.toJson().toString());
            this.uF = bVar;
            if (bVar.uM == b.uJ && !this.uG) {
                this.uG = true;
                c.a(this.uF, com.kwad.components.ad.reward.e.f.M(adTemplate.getUniqueId()));
                com.kwad.sdk.core.adlog.c.k(adTemplate, isNeoScan());
            }
            for (WeakReference<j> weakReference : this.uI) {
                if (weakReference.get() == null) {
                    this.uI.remove(weakReference);
                } else {
                    b id = id();
                    com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "GetNativeDataHandler callback: " + id.toJson().toString());
                    weakReference.get().a(id);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "updateExtraReward: " + i);
        g gVar = this.tM;
        if (gVar != null && gVar.hd() && i == b.STATUS_NONE) {
            com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "updateExtraReward: cant update to status 2");
            return;
        }
        b id = ic().id();
        id.aa(i);
        ic().a(adTemplate, id);
    }

    @NonNull
    public final synchronized b id() {
        try {
            if (this.uF == null) {
                b ig = c.ig();
                this.uF = ig;
                ig.uM = 0;
            }
            com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "getCurrentExtraReward: " + this.uF.uM);
        } catch (Throwable th) {
            throw th;
        }
        return this.uF;
    }

    public final synchronized void reset() {
        this.uF = null;
        this.uH = false;
        this.uG = false;
        this.tM = null;
    }

    public final void setCallerContext(g gVar) {
        this.tM = gVar;
    }

    public final void a(j jVar) {
        com.kwad.sdk.core.d.c.d("CurrentExtraRewardHolder", "addGetNativeHandler: " + jVar);
        if (jVar != null) {
            this.uI.add(new WeakReference<>(jVar));
        }
    }
}
