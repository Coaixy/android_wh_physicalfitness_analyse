package com.kwad.components.core.p;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.pw.BaseConstants;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.kwad.components.core.proxy.a.b;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.collector.f;
import com.kwad.sdk.components.d;
import com.kwad.sdk.components.p;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.report.g;
import com.kwad.sdk.core.report.n;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.o;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static boolean aiU = false;

    /* renamed from: com.kwad.components.core.p.a$a, reason: collision with other inner class name */
    public static final class C0725a {
        private static final a aiW = new a();
    }

    public static n P(long j) {
        return new n(j);
    }

    private static n a(long j, AdTemplate adTemplate, String str) {
        return new n(j, adTemplate, str);
    }

    private static n b(long j, AdTemplate adTemplate) {
        return new n(j, adTemplate);
    }

    public static a vK() {
        return C0725a.aiW;
    }

    public final void aK(Context context) {
        n P = P(11L);
        p pVar = (p) d.f(p.class);
        if (pVar != null) {
            JSONArray[] b = pVar.b(context, e.FK());
            P.aUQ = b[0];
            P.aUR = b[1];
            g.a2(P);
        }
    }

    public final void aZ(@NonNull AdTemplate adTemplate) {
        g.a2(b(10007L, adTemplate));
    }

    public final void bG(int i) {
        n P = P(10104L);
        P.aUY = i;
        g.a2(P);
    }

    public final void bH(int i) {
        n P = P(10107L);
        P.aUZ = i;
        g.a2(P);
    }

    public final void ba(@NonNull AdTemplate adTemplate) {
        g.a2(b(10208L, adTemplate));
    }

    public final void bb(@NonNull AdTemplate adTemplate) {
        g.a2(b(10209L, adTemplate));
    }

    public final void c(@NonNull JSONArray jSONArray) {
        n P = P(10200L);
        P.aVc = jSONArray;
        g.a2(P);
    }

    public final void e(@NonNull JSONObject jSONObject, int i) {
        n P = P(10201L);
        ac.putValue(jSONObject, "appChangeType", i);
        P.aVb = jSONObject;
        g.a2(P);
    }

    public final void f(@NonNull AdTemplate adTemplate, int i, int i2) {
        n b = b(12006L, adTemplate);
        b.aqm = i;
        b.aLN = i2;
        g.a2(b);
    }

    public final void g(@NonNull AdTemplate adTemplate, int i, int i2) {
        n b = b(10002L, adTemplate);
        b.MW();
        if (com.kwad.sdk.core.response.b.e.eE(adTemplate)) {
            b.aUX = com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        } else {
            b.aUX = com.kwad.sdk.core.response.b.e.eO(adTemplate);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("what", i);
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, i2);
            b.errorMsg = jSONObject.toString();
        } catch (JSONException e) {
            c.printStackTraceOnly(e);
        }
        g.a2(b);
    }

    public final void h(AdTemplate adTemplate, int i) {
        n b = b(10108L, adTemplate);
        b.aUZ = i;
        g.a2(b);
    }

    public final void i(AdTemplate adTemplate, long j) {
        n b = b(10206L, adTemplate);
        b.aVw = j;
        g.a2(b);
    }

    public final void j(AdTemplate adTemplate, long j) {
        n b = b(10207L, adTemplate);
        b.aVx = j;
        g.a2(b);
    }

    public final n n(String str, String str2) {
        n P = P(12200L);
        P.aVF = str;
        P.aVG = str2;
        return P;
    }

    public final void vL() {
        if (aiU) {
            return;
        }
        aiU = true;
        i.execute(new bi() { // from class: com.kwad.components.core.p.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                n P = a.P(8L);
                P.aVy = f.HW();
                g.a2(P);
            }
        });
    }

    public final void vM() {
        g.a2(P(10101L));
    }

    public final void vN() {
        g.a2(P(10106L));
    }

    public final void a(@NonNull AdTemplate adTemplate, String str, String str2) {
        n b = b(10003L, adTemplate);
        b.aUX = str;
        b.errorMsg = str2;
        g.a2(b);
    }

    public final void b(@NonNull AdTemplate adTemplate, String str, String str2) {
        n b = b(10005L, adTemplate);
        if (com.kwad.sdk.core.response.b.e.eE(adTemplate)) {
            b.aUX = com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        } else {
            b.aUX = com.kwad.sdk.core.response.b.e.eO(adTemplate);
        }
        b.aUX = str;
        b.errorMsg = str2;
        g.a2(b);
    }

    public final void c(long j, int i) {
        if (e.Kl()) {
            n P = P(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
            P.timestamp = System.currentTimeMillis();
            P.aVH = i;
            P.posId = j;
            P.aVI = BuildConfig.VERSION_CODE;
            g.a2(P);
        }
    }

    public final void h(@NonNull AdTemplate adTemplate, long j) {
        n b = b(10202L, adTemplate);
        b.aVg = j;
        g.a2(b);
    }

    public final void i(@NonNull AdTemplate adTemplate, int i) {
        if (e.Kl()) {
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            n P = P(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
            P.timestamp = System.currentTimeMillis();
            P.aVH = i;
            P.trace = eM.trace;
            P.aVI = BuildConfig.VERSION_CODE;
            P.posId = com.kwad.sdk.core.response.b.e.eF(adTemplate);
            g.a2(P);
        }
    }

    public final void e(String str, String str2, boolean z) {
        g.a(n(str, str2), z);
    }

    public final void a(int i, @NonNull AdTemplate adTemplate, String str) {
        g.a2(a(i, adTemplate, str));
    }

    public final void h(@NonNull AdTemplate adTemplate, int i, String str) {
        n b = b(107L, adTemplate);
        b.errorCode = i;
        b.errorMsg = str;
        g.a2(b);
    }

    public final void a(@NonNull AdTemplate adTemplate, long j, long j2, int i) {
        n b = b(10203L, adTemplate);
        b.aoQ = j;
        b.blockDuration = j2;
        b.aUN = i;
        g.a2(b);
    }

    public final void a(boolean z, List<Integer> list) {
        n P = P(10204L);
        P.aVi = z;
        if (list.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            P.aVh = jSONArray;
        }
        g.a2(P);
    }

    public final void g(AdTemplate adTemplate, int i, String str) {
        n b = b(10109L, adTemplate);
        b.aUZ = 1;
        b.aVa = str;
        g.a2(b);
    }

    public final void a(SceneImpl sceneImpl, boolean z, String str) {
        n P = P(10216L);
        P.aVi = z;
        P.aVj = str;
        P.adScene = sceneImpl;
        g.a2(P);
    }

    public final void a(@NonNull AdTemplate adTemplate, long j, int i) {
        n b = b(104L, adTemplate);
        b.clickTime = o.fq(adTemplate);
        b.aVm = j;
        b.aVn = i;
        g.a2(b);
    }

    public final void a(b bVar) {
        n P = P(10215L);
        P.aiK = bVar.aiK;
        P.aiR = bVar.aiR;
        P.aiS = bVar.aiS;
        P.aiT = bVar.aiT;
        g.a2(P);
    }
}
