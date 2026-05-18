package com.kwad.components.core.webview.jshandler;

import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class z implements com.kwad.sdk.core.webview.c.a {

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

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, boolean z, int i, boolean z2, boolean z3) {
        this.apq = false;
        this.apt = new ArrayList();
        this.apq = z;
        this.ape = bVar;
        this.app = i;
        if (dVar != null) {
            dVar.aI(1);
            this.apt.add(dVar);
        }
        this.fa = aVar;
        this.apr = z2;
        this.apu = z3;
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

    public void Y(int i) {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "clickAction";
    }

    public void kI() {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.fa = null;
    }

    public static /* synthetic */ boolean a(z zVar, com.kwad.sdk.core.webview.d.b.a aVar) {
        return b(aVar);
    }

    private static boolean b(com.kwad.sdk.core.webview.d.b.a aVar) {
        return aVar.aqv == 1;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        final com.kwad.sdk.core.webview.d.b.a aVar = new com.kwad.sdk.core.webview.d.b.a();
        try {
            aVar.parseJson(new JSONObject(str));
        } catch (JSONException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
        if (this.ape.Pl() && aVar.adTemplate == null) {
            cVar.onError(-1, "native adTemplate is null");
            return;
        }
        if (this.ape.baZ && !aVar.bck) {
            by.runOnUiThread(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.z.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    String str2;
                    TKAdLiveShopItemInfo tKAdLiveShopItemInfo;
                    com.kwad.sdk.core.webview.b bVar = z.this.ape;
                    if (bVar.bba) {
                        com.kwad.sdk.core.webview.d.b.a aVar2 = aVar;
                        AdTemplate adTemplate = aVar2.adTemplate;
                        if (adTemplate != null) {
                            z.this.apt.add(new com.kwad.components.core.e.d.d(adTemplate));
                        } else if (aVar2.creativeId >= 0) {
                            List<AdTemplate> Pk = bVar.Pk();
                            com.kwad.sdk.core.webview.d.b.a aVar3 = aVar;
                            adTemplate = com.kwad.sdk.core.response.b.e.a(Pk, aVar3.creativeId, aVar3.adStyle);
                        } else {
                            adTemplate = bVar.getAdTemplate();
                            aVar.creativeId = com.kwad.sdk.core.response.b.e.eW(adTemplate);
                            aVar.adStyle = com.kwad.sdk.core.response.b.e.eH(adTemplate);
                        }
                        com.kwad.components.core.e.d.d T = z.this.T(aVar.creativeId);
                        if (z.this.BT != null && T != null) {
                            T.setOnDismissListener(z.this.BT);
                        }
                        if (TextUtils.isEmpty(aVar.Qw)) {
                            str2 = (adTemplate == null || (tKAdLiveShopItemInfo = adTemplate.tkLiveShopItemInfo) == null) ? null : tKAdLiveShopItemInfo.itemId;
                        } else {
                            try {
                                str2 = com.kwad.components.core.e.b.a.y(Long.parseLong(aVar.Qw));
                            } catch (Exception unused) {
                                str2 = aVar.Qw;
                            }
                        }
                        z.this.Y(com.kwad.components.core.e.d.a.a(z.this.a(new a.C0705a(z.this.ape.ads.getContext()).aF(adTemplate).b(T).an(str2).as(z.a(z.this, aVar)).at(z.this.apq).d(z.this.ape.mReportExtData).aD(aVar.aqv).aB(aVar.bcj).aC(aVar.mO).au(z.this.apr || aVar.Qi).aH(z.this.app).ap(z.this.apu).aw(z.this.aps).aA(true).a(new a.b() { // from class: com.kwad.components.core.webview.jshandler.z.1.1
                            @Override // com.kwad.components.core.e.d.a.b
                            public final void onAdClicked() {
                                z.this.kI();
                                if (z.this.fa != null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (aVar.bcl) {
                                        return;
                                    }
                                    z.this.fa.a(aVar);
                                }
                            }
                        }), aVar, adTemplate)));
                    }
                }
            });
        } else if (this.fa != null) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.z.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (z.this.fa == null || aVar.bcl) {
                        return;
                    }
                    z.this.fa.a(aVar);
                }
            });
        }
        cVar.b(null);
    }

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        this(bVar, dVar, aVar, false, 0, false, false);
        this.BT = onDismissListener;
    }

    public a.C0705a a(a.C0705a c0705a, com.kwad.sdk.core.webview.d.b.a aVar, AdTemplate adTemplate) {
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

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar) {
        this(bVar, dVar, aVar, false, 0, false, false);
    }

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, boolean z) {
        this(bVar, dVar, aVar, false, 0, false, false);
        this.aps = true;
    }

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, int i, boolean z) {
        this(bVar, dVar, null, false, 2, z, false);
    }

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, int i) {
        this(bVar, dVar, aVar, false, 1, false, false);
    }

    public z(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable List<com.kwad.components.core.e.d.d> list, @Nullable com.kwad.sdk.core.webview.d.a.a aVar) {
        this(bVar, null, aVar, false, 0, false, false);
        if (list != null) {
            this.apt.addAll(list);
        }
    }
}
