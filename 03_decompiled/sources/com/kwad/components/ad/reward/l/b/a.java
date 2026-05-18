package com.kwad.components.ad.reward.l.b;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.au;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.l.a {
    private c BZ = new c();
    private C0672a Ca = new C0672a();
    private final b Cb = new b(com.kwad.components.ad.reward.a.b.hI());

    /* renamed from: com.kwad.components.ad.reward.l.b.a$a, reason: collision with other inner class name */
    public static class C0672a extends com.kwad.components.ad.reward.l.b {
        public C0672a() {
            this.BV = "安装应用";
        }
    }

    public static class b extends com.kwad.components.ad.reward.l.b {
        public b(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.BV = String.format("进阶奖励：安装并激活APP %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.BW = String.format("进阶奖励：安装并激活APP %ss", sb2.toString());
        }
    }

    public static class c extends com.kwad.components.ad.reward.l.b {
        public c() {
            this.BV = "基础奖励：观看视频";
            this.BW = "基础奖励：需再观看%ss视频";
        }
    }

    public static void a(a aVar, Context context, AdTemplate adTemplate) {
        if (au.ax(context, com.kwad.sdk.core.response.b.a.aC(e.eM(adTemplate)))) {
            aVar.le();
        } else {
            aVar.lf();
        }
    }

    private void ld() {
        if (this.BZ.isCompleted() && this.Ca.isCompleted() && this.Cb.isCompleted()) {
            kT();
        } else {
            kU();
        }
    }

    private void lf() {
        com.kwad.sdk.core.d.c.d("LaunchAppTask", "markInstallUncompleted");
        this.Ca.kU();
        ld();
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.components.ad.reward.l.c
    public final boolean isCompleted() {
        return this.Ca.isCompleted() && this.Cb.isCompleted();
    }

    @Override // com.kwad.components.ad.reward.l.a
    public final List<com.kwad.components.ad.reward.l.c> kR() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.BZ);
        arrayList.add(this.Cb);
        return arrayList;
    }

    @Override // com.kwad.components.ad.reward.l.a
    public final int kS() {
        Iterator<com.kwad.components.ad.reward.l.c> it = kR().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!it.next().isCompleted()) {
                i++;
            }
        }
        return i;
    }

    public final void lb() {
        com.kwad.sdk.core.d.c.d("LaunchAppTask", "markWatchVideoCompleted");
        this.BZ.kT();
        ld();
    }

    public final boolean lc() {
        return this.BZ.isCompleted();
    }

    public final void le() {
        com.kwad.sdk.core.d.c.d("LaunchAppTask", "markInstallCompleted");
        this.Ca.kT();
        ld();
    }

    public final void lg() {
        com.kwad.sdk.core.d.c.d("LaunchAppTask", "markUseAppCompleted");
        this.Cb.kT();
        ld();
    }

    public final boolean lh() {
        com.kwad.sdk.core.d.c.d("LaunchAppTask", "isInstallCompleted");
        return this.Ca.isCompleted();
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.BZ.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.Cb.parseJson(jSONObject.optJSONObject("mUseAppTask"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.a(jSONObject, "mWatchVideoTask", this.BZ);
        ac.a(jSONObject, "mInstallAppTask", this.Ca);
        ac.a(jSONObject, "mUseAppTask", this.Cb);
        return jSONObject;
    }
}
