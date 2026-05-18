package com.kwad.components.core.webview.tachikoma.a;

import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.components.m;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements m {

    @Nullable
    private DialogInterface.OnDismissListener BT;
    protected final com.kwad.sdk.core.webview.b ape;
    private int app;
    private boolean apq;
    private final boolean apr;
    private boolean aps;
    private List<com.kwad.components.core.e.d.d> apt;
    private boolean apu;

    @Nullable
    private com.kwad.sdk.core.webview.d.a.a fa;

    private a(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, boolean z, int i, boolean z2, boolean z3) {
        this.apq = false;
        this.apt = new ArrayList();
        this.apq = false;
        this.ape = bVar;
        this.app = 0;
        if (dVar != null) {
            dVar.aI(1);
            this.apt.add(dVar);
        }
        this.fa = aVar;
        this.apr = false;
        this.apu = false;
    }

    @Nullable
    public final com.kwad.components.core.e.d.d T(long j) {
        List<com.kwad.components.core.e.d.d> list = this.apt;
        if (list == null) {
            return null;
        }
        if (j < 0 && list.size() == 1) {
            return this.apt.get(0);
        }
        for (com.kwad.components.core.e.d.d dVar : this.apt) {
            if (com.kwad.sdk.core.response.b.e.eW(dVar.qf()) == j) {
                return dVar;
            }
        }
        return null;
    }

    @Override // com.kwad.sdk.components.m
    public final Object call(@Nullable Object... objArr) {
        final com.kwad.sdk.core.webview.d.b.a aVar = new com.kwad.sdk.core.webview.d.b.a();
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        aVar.parseJson(new JSONObject((String) obj));
                    }
                }
            } catch (JSONException e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        if (this.ape.Pl() && aVar.adTemplate == null) {
            return null;
        }
        if (this.ape.baZ && !aVar.bck) {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.a.a.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    String str;
                    TKAdLiveShopItemInfo tKAdLiveShopItemInfo;
                    com.kwad.sdk.core.webview.b bVar = a.this.ape;
                    if (bVar.bba) {
                        com.kwad.sdk.core.webview.d.b.a aVar2 = aVar;
                        AdTemplate adTemplate = aVar2.adTemplate;
                        if (adTemplate != null) {
                            a.this.apt.add(new com.kwad.components.core.e.d.d(adTemplate));
                        } else if (aVar2.creativeId >= 0) {
                            List<AdTemplate> Pk = bVar.Pk();
                            com.kwad.sdk.core.webview.d.b.a aVar3 = aVar;
                            adTemplate = com.kwad.sdk.core.response.b.e.a(Pk, aVar3.creativeId, aVar3.adStyle);
                        } else {
                            adTemplate = bVar.getAdTemplate();
                            aVar.creativeId = com.kwad.sdk.core.response.b.e.eW(adTemplate);
                            aVar.adStyle = com.kwad.sdk.core.response.b.e.eH(adTemplate);
                        }
                        com.kwad.components.core.e.d.d T = a.this.T(aVar.creativeId);
                        if (a.this.BT != null && T != null) {
                            T.setOnDismissListener(a.this.BT);
                        }
                        if (TextUtils.isEmpty(aVar.Qw)) {
                            str = (adTemplate == null || (tKAdLiveShopItemInfo = adTemplate.tkLiveShopItemInfo) == null) ? null : tKAdLiveShopItemInfo.itemId;
                        } else {
                            try {
                                str = com.kwad.components.core.e.b.a.y(Long.parseLong(aVar.Qw));
                            } catch (Exception unused) {
                                str = aVar.Qw;
                            }
                        }
                        com.kwad.components.core.e.d.a.a(a.this.a(new a.C0705a(a.this.ape.ads.getContext()).aF(adTemplate).b(T).an(str).as(a.a(a.this, aVar)).at(a.this.apq).d(a.this.ape.mReportExtData).aD(aVar.aqv).aB(aVar.bcj).aC(aVar.mO).au(a.this.apr || aVar.Qi).aH(a.this.app).ap(a.this.apu).aw(a.this.aps).aA(true).a(new a.b() { // from class: com.kwad.components.core.webview.tachikoma.a.a.1.1
                            @Override // com.kwad.components.core.e.d.a.b
                            public final void onAdClicked() {
                                if (a.this.fa != null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (aVar.bcl) {
                                        return;
                                    }
                                    a.this.fa.a(aVar);
                                }
                            }
                        }), aVar, adTemplate));
                    }
                }
            });
        } else if (this.fa != null) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.a.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.fa == null || aVar.bcl) {
                        return;
                    }
                    a.this.fa.a(aVar);
                }
            });
        }
        return null;
    }

    public static /* synthetic */ boolean a(a aVar, com.kwad.sdk.core.webview.d.b.a aVar2) {
        return b(aVar2);
    }

    private static boolean b(com.kwad.sdk.core.webview.d.b.a aVar) {
        return aVar.aqv == 1;
    }

    public final a.C0705a a(a.C0705a c0705a, com.kwad.sdk.core.webview.d.b.a aVar, AdTemplate adTemplate) {
        com.kwad.sdk.core.webview.d.b.d dVar;
        int i;
        com.kwad.sdk.core.webview.d.b.d dVar2 = aVar.aqw;
        if (dVar2 != null && !TextUtils.isEmpty(dVar2.Qk)) {
            c0705a.ao(aVar.aqw.Qk);
        }
        com.kwad.sdk.core.webview.d.b.d dVar3 = aVar.aqw;
        if (dVar3 != null && (i = dVar3.convertType) != 0) {
            c0705a.aF(i);
        }
        if (com.kwad.sdk.core.response.b.e.ff(adTemplate) && (dVar = aVar.aqw) != null && dVar.bcm != null) {
            al.a aVar2 = new al.a();
            com.kwad.sdk.core.webview.d.b.c cVar = aVar.aqw.bcm;
            aVar2.k((float) cVar.x, (float) cVar.y);
            com.kwad.sdk.core.webview.d.b.c cVar2 = aVar.aqw.bcm;
            aVar2.j((float) cVar2.x, (float) cVar2.y);
            com.kwad.sdk.core.webview.d.b.c cVar3 = aVar.aqw.bcm;
            aVar2.H(cVar3.width, cVar3.height);
            c0705a.d(aVar2);
        } else {
            com.kwad.sdk.widget.g gVar = this.ape.baX;
            if (gVar != null) {
                c0705a.d(gVar.getTouchCoords());
            }
        }
        c0705a.a(null, null, null);
        return c0705a;
    }

    public a(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, boolean z) {
        this(bVar, dVar, aVar, false, 0, false, false);
        this.aps = true;
    }
}
