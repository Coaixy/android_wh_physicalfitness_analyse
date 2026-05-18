package com.kwad.components.ad.reward.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.ad.reward.h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private static long wb;

    private static boolean N(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
    }

    private static boolean O(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.e.O(adTemplate);
    }

    private static boolean V(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.a.ao(com.kwad.sdk.core.response.b.e.eM(adTemplate));
    }

    public static void a(final com.kwad.components.ad.reward.g gVar, boolean z) {
        AdTemplate adTemplate = gVar.mAdTemplate;
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (!gVar.sr) {
            o(gVar);
            return;
        }
        q(gVar);
        boolean z2 = !gVar.hd() && V(gVar.mAdTemplate);
        if (N(adTemplate) || O(adTemplate) || gVar.sQ < com.kwad.sdk.core.response.b.a.ak(eM)) {
            if (z2) {
                a(gVar, new h.b() { // from class: com.kwad.components.ad.reward.presenter.f.2
                    @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
                    public final void H(boolean z3) {
                        super.H(z3);
                        if (com.kwad.components.ad.reward.a.b.l(AdInfo.this)) {
                            gVar.iH();
                        } else if (com.kwad.sdk.core.response.b.a.cb(AdInfo.this)) {
                            f.p(gVar);
                        } else {
                            f.r(gVar);
                            com.kwad.components.ad.reward.l.j(gVar);
                        }
                    }
                });
                return;
            } else if (com.kwad.sdk.core.response.b.a.cb(eM)) {
                p(gVar);
                return;
            } else {
                r(gVar);
                com.kwad.components.ad.reward.l.j(gVar);
                return;
            }
        }
        if (gVar.sK) {
            gVar.iH();
            return;
        }
        if (!gVar.sR && gVar.sQ < com.kwad.sdk.core.response.b.a.ak(eM)) {
            if (z) {
                gVar.iH();
                return;
            }
            return;
        }
        if (gVar.sR) {
            gVar.Z(2);
        } else {
            gVar.Z(1);
        }
        y(gVar);
        if (com.kwad.sdk.core.response.b.a.cb(eM)) {
            p(gVar);
        } else {
            r(gVar);
            com.kwad.components.ad.reward.l.j(gVar);
        }
    }

    private static void o(final com.kwad.components.ad.reward.g gVar) {
        if (com.kwad.sdk.core.response.b.a.ca(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate))) {
            p(gVar);
            return;
        }
        if (gVar.st) {
            r(gVar);
            return;
        }
        gVar.sw = true;
        com.kwad.components.ad.reward.g.a(gVar.sj, new com.kwad.sdk.g.a<com.kwad.components.ad.reward.k.a>() { // from class: com.kwad.components.ad.reward.presenter.f.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.g.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(com.kwad.components.ad.reward.k.a aVar) {
                aVar.kc();
            }
        });
        gVar.sb.onVideoSkipToEnd(0L);
        com.kwad.sdk.core.adlog.c.i(gVar.mAdTemplate, gVar.mReportExtData);
        com.kwad.components.ad.reward.m.e eVar = gVar.sc;
        if (eVar != null) {
            eVar.release();
        }
        gVar.gR();
        u(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(final com.kwad.components.ad.reward.g gVar) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.presenter.f.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.ad.reward.g.this.he();
                com.kwad.components.ad.reward.g gVar2 = com.kwad.components.ad.reward.g.this;
                gVar2.sb.onVideoSkipToEnd(gVar2.sQ);
                com.kwad.components.ad.reward.g.this.release();
                com.kwad.components.ad.reward.g.this.iH();
            }
        });
    }

    private static void q(com.kwad.components.ad.reward.g gVar) {
        long j = gVar.sP;
        int i = j != 0 ? (int) (j / 1000) : 0;
        long j2 = gVar.sQ;
        com.kwad.sdk.core.adlog.c.e(gVar.mAdTemplate, gVar.mReportExtData, new com.kwad.sdk.core.adlog.c.b().dU(69).dX(i).dY(j2 != 0 ? (int) (j2 / 1000) : 0));
    }

    public static void r(final com.kwad.components.ad.reward.g gVar) {
        gVar.sw = true;
        gVar.he();
        if (i.z(gVar)) {
            by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    f.s(com.kwad.components.ad.reward.g.this);
                }
            }, 200L);
        } else {
            s(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(final com.kwad.components.ad.reward.g gVar) {
        com.kwad.components.ad.reward.g.a(gVar.sj, new com.kwad.sdk.g.a<com.kwad.components.ad.reward.k.a>() { // from class: com.kwad.components.ad.reward.presenter.f.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.g.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(com.kwad.components.ad.reward.k.a aVar) {
                aVar.kc();
            }
        });
        com.kwad.components.ad.reward.m.e eVar = gVar.sc;
        if (eVar != null) {
            eVar.skipToEnd();
        }
    }

    public static void t(com.kwad.components.ad.reward.g gVar) {
        x(gVar);
        gVar.iH();
    }

    public static void u(com.kwad.components.ad.reward.g gVar) {
        com.kwad.sdk.core.d.c.d("openAppMarket", "tryOpenAppMarket");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - wb < 300) {
            com.kwad.sdk.core.d.c.d("openAppMarket", "连续点击");
            return;
        }
        wb = elapsedRealtime;
        AdTemplate adTemplate = gVar.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (a(eM, "openAppMarket")) {
            return;
        }
        Context context = gVar.mContext;
        if (a("openAppMarket", adTemplate, eM)) {
            return;
        }
        com.kwad.sdk.core.adlog.c.b ee = new com.kwad.sdk.core.adlog.c.b().dS(182).ee(8);
        boolean z = com.kwad.sdk.core.download.a.b.I(context, com.kwad.sdk.core.response.b.a.cY(eM)) == 1;
        com.kwad.sdk.core.d.c.i("openAppMarket", "handleDeepLink dpSuccess: " + z);
        if (z) {
            com.kwad.components.ad.reward.j.b.a(adTemplate, "native_id", "autoLaunchMarket", ee, (JSONObject) null);
            com.kwad.components.ad.reward.h.a.J(context);
            return;
        }
        String db = com.kwad.sdk.core.response.b.a.db(eM);
        com.kwad.sdk.core.d.c.i("openAppMarket", "tryOpenMiAppStore url：" + db);
        if (com.kwad.sdk.utils.f.a(context, db, adTemplate)) {
            com.kwad.components.ad.reward.j.b.a(adTemplate, "native_id", "autoLaunchMarket", ee, (JSONObject) null);
            com.kwad.sdk.core.adlog.c.h(adTemplate, 1, 8);
            com.kwad.components.ad.reward.h.a.J(context);
        } else {
            if (!com.kwad.sdk.utils.f.l(context, adTemplate)) {
                com.kwad.sdk.core.d.c.i("openAppMarket", "tryOpenMiAppStore failed");
                return;
            }
            com.kwad.components.ad.reward.j.b.a(adTemplate, "native_id", "autoLaunchMarket", ee, (JSONObject) null);
            com.kwad.sdk.core.adlog.c.h(adTemplate, 0, 8);
            com.kwad.components.ad.reward.h.a.J(context);
        }
    }

    public static void v(com.kwad.components.ad.reward.g gVar) {
        AdTemplate adTemplate = gVar.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (!gVar.sr) {
            x(gVar);
            gVar.iH();
            return;
        }
        if (!N(adTemplate) && !O(adTemplate)) {
            long ak = com.kwad.sdk.core.response.b.a.ak(eM);
            if (gVar.sR || gVar.sQ >= ak) {
                y(gVar);
            }
            x(gVar);
            gVar.iH();
            return;
        }
        q(gVar);
        if (!gVar.hd() && V(gVar.mAdTemplate) && !gVar.sw) {
            w(gVar);
        } else {
            x(gVar);
            gVar.iH();
        }
    }

    private static void w(final com.kwad.components.ad.reward.g gVar) {
        final AdTemplate adTemplate = gVar.mAdTemplate;
        com.kwad.components.ad.reward.g.a(gVar, com.kwad.components.ad.reward.h.a(gVar, (String) null), new h.b() { // from class: com.kwad.components.ad.reward.presenter.f.6
            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void H(boolean z) {
                com.kwad.components.ad.reward.g.this.F(false);
                if (!z) {
                    com.kwad.sdk.core.adlog.c.s(adTemplate, 151);
                }
                f.x(com.kwad.components.ad.reward.g.this);
                com.kwad.components.ad.reward.g.this.iH();
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hh() {
                com.kwad.components.ad.reward.g.this.F(true);
                com.kwad.sdk.core.adlog.c.b(adTemplate, 149, com.kwad.components.ad.reward.g.this.mReportExtData);
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hq() {
                com.kwad.components.ad.reward.g.this.F(false);
                com.kwad.sdk.core.adlog.c.s(adTemplate, 150);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x(com.kwad.components.ad.reward.g gVar) {
        gVar.sb.i(false);
    }

    private static void y(com.kwad.components.ad.reward.g gVar) {
        gVar.sb.onRewardVerify();
    }

    private static boolean a(String str, AdTemplate adTemplate, AdInfo adInfo) {
        if (com.kwad.sdk.core.response.b.a.bO(adInfo)) {
            com.kwad.sdk.core.d.c.i(str, "is playable return");
            return true;
        }
        if (!com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
            com.kwad.sdk.core.d.c.i(str, "is not Download type");
            return true;
        }
        if (com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(adInfo))) {
            com.kwad.sdk.core.d.c.i(str, "isRewardLaunchAppTask");
            return true;
        }
        if (!com.kwad.components.ad.reward.g.g(adInfo)) {
            return false;
        }
        com.kwad.sdk.core.d.c.i(str, "is Aggregation return");
        return true;
    }

    private static boolean a(AdInfo adInfo, String str) {
        if (!com.kwad.components.ad.reward.a.b.hS()) {
            com.kwad.sdk.core.d.c.e(str, "isEnable false");
            return true;
        }
        if (TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.db(adInfo))) {
            return true;
        }
        int hR = com.kwad.components.ad.reward.a.b.hR();
        com.kwad.sdk.core.d.c.d(str, "JumpDirectMaxCount " + hR);
        return hR <= 0 || com.kwad.components.ad.reward.h.a.dQ() >= hR;
    }

    private static void a(final com.kwad.components.ad.reward.g gVar, @NonNull final h.b bVar) {
        String str;
        final AdTemplate adTemplate = gVar.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        final JSONObject jSONObject = gVar.mReportExtData;
        long ag = com.kwad.sdk.core.response.b.a.ag(eM);
        if (ag > 0 && com.kwad.sdk.core.response.b.a.N(eM) > ag) {
            str = "观看视频" + ag + "s即可获取奖励";
        } else {
            str = "观看完整视频即可获取奖励";
        }
        final h.c a2 = com.kwad.components.ad.reward.h.a(gVar, str);
        com.kwad.components.ad.reward.g.a(gVar, a2, new h.b() { // from class: com.kwad.components.ad.reward.presenter.f.7
            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void H(boolean z) {
                com.kwad.components.ad.reward.g.this.F(false);
                if (!z) {
                    com.kwad.sdk.core.adlog.c.s(adTemplate, 151);
                }
                h.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.H(z);
                }
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.ad.reward.h.a
            public final void h(int i, int i2) {
                super.h(i, i2);
                com.kwad.components.ad.reward.g gVar2 = com.kwad.components.ad.reward.g.this;
                gVar2.a(1, gVar2.mContext, i, i2);
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hh() {
                com.kwad.components.ad.reward.m.e eVar = com.kwad.components.ad.reward.g.this.sc;
                if (eVar != null) {
                    eVar.pause();
                }
                com.kwad.components.ad.reward.g.this.F(true);
                if (a2.getStyle() == 0) {
                    com.kwad.sdk.core.adlog.c.j(adTemplate, jSONObject);
                } else {
                    com.kwad.sdk.core.adlog.c.b(adTemplate, 149, jSONObject);
                }
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.ad.reward.h.a
            public final void ho() {
                super.ho();
                com.kwad.sdk.core.adlog.c.s(adTemplate, 150);
                com.kwad.components.ad.reward.g gVar2 = com.kwad.components.ad.reward.g.this;
                gVar2.a(1, gVar2.mContext, 156, 1);
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hp() {
                super.hp();
                com.kwad.components.ad.reward.g.this.F(false);
            }

            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hq() {
                com.kwad.components.ad.reward.g.this.F(false);
                com.kwad.components.ad.reward.m.e eVar = com.kwad.components.ad.reward.g.this.sc;
                if (eVar != null) {
                    eVar.resume();
                }
                if (a2.getStyle() == 1 || a2.getStyle() == 2 || a2.getStyle() == 5 || a2.getStyle() == 8) {
                    com.kwad.sdk.core.adlog.c.s(adTemplate, 150);
                } else {
                    com.kwad.sdk.core.adlog.c.k(adTemplate, jSONObject);
                }
            }
        });
    }
}
