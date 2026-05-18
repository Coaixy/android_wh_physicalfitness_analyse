package com.kwad.components.ad.reward.l.a;

import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.l.c;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.utils.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.l.a {
    private b BX = new b();
    private final C0671a BY = new C0671a(e.JT());

    /* renamed from: com.kwad.components.ad.reward.l.a.a$a, reason: collision with other inner class name */
    public static class C0671a extends com.kwad.components.ad.reward.l.b {
        public C0671a(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.BV = String.format("进阶奖励：浏览详情页 %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.BW = String.format("进阶奖励：浏览详情页 %ss", sb2.toString());
        }
    }

    public static class b extends com.kwad.components.ad.reward.l.b {
        public b() {
            this.BV = "基础奖励：观看视频";
            this.BW = "基础奖励：需再观看%ss视频";
        }
    }

    private void ld() {
        if (this.BY.isCompleted()) {
            kT();
        } else {
            kU();
        }
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.components.ad.reward.l.c
    public final boolean isCompleted() {
        return this.BY.isCompleted();
    }

    @Override // com.kwad.components.ad.reward.l.a
    public final List<c> kR() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.BX);
        arrayList.add(this.BY);
        return arrayList;
    }

    @Override // com.kwad.components.ad.reward.l.a
    public final int kS() {
        Iterator<c> it = kR().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!it.next().isCompleted()) {
                i++;
            }
        }
        return i;
    }

    public final void lb() {
        com.kwad.sdk.core.d.c.d("LandPageOpenTask", "markWatchVideoCompleted");
        this.BX.kT();
        ld();
    }

    public final boolean lc() {
        return this.BX.isCompleted();
    }

    public final void markOpenNsCompleted() {
        com.kwad.sdk.core.d.c.d("LandPageOpenTask", "markOpenNsCompleted");
        this.BY.kT();
        ld();
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.BX.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.BY.parseJson(jSONObject.optJSONObject("mOpenNsTask"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.ad.reward.l.b, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.a(jSONObject, "mWatchVideoTask", this.BX);
        ac.a(jSONObject, "mOpenNsTask", this.BY);
        return jSONObject;
    }
}
