package com.kwad.components.ad.splashscreen;

import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static int Gf;
    private String Gg;
    private int Gh = 2;

    public static d a(AdTemplate adTemplate, AdInfo adInfo, com.kwad.components.core.e.d.d dVar, int i) {
        d dVar2 = new d();
        Gf = i;
        if (adInfo != null && dVar != null) {
            if (i == 1 || i == 4) {
                dVar2.ab(a(adTemplate, adInfo, dVar));
            } else if (i == 10) {
                if (com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
                    int pZ = dVar.pZ();
                    if (pZ == 2) {
                        dVar2.ab(a(adTemplate, adInfo, pZ, 0));
                    } else {
                        dVar2.ab("扭动或点击" + a(adTemplate, adInfo, pZ, 0));
                    }
                } else {
                    try {
                        String dP = com.kwad.sdk.core.response.b.b.dP(adInfo);
                        if (TextUtils.isEmpty(dP)) {
                            dVar2.ab("或点击跳转详情页或第三方应用");
                        } else {
                            dVar2.ab("扭动或点击" + dP);
                        }
                    } catch (Exception unused) {
                        dVar2.ab("或点击跳转详情页或第三方应用");
                    }
                }
            } else if (com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
                dVar2.ab("或点击" + a(adTemplate, adInfo, dVar.pZ(), 0));
            } else {
                String a2 = com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GL);
                if (TextUtils.isEmpty(a2)) {
                    a2 = "点击跳转详情页或第三方应用";
                }
                dVar2.ab("或" + a2);
            }
        }
        dVar2.al(com.kwad.sdk.core.response.b.b.dS(adInfo));
        return dVar2;
    }

    private void ab(String str) {
        this.Gg = str;
    }

    private void al(int i) {
        this.Gh = i;
    }

    public final String lR() {
        return this.Gg;
    }

    public final int lS() {
        return this.Gh;
    }

    public static String a(AdTemplate adTemplate, AdInfo adInfo, int i, int i2) {
        String aI = com.kwad.sdk.core.response.b.a.aI(adInfo);
        if (i == 2) {
            return i2 + "%";
        }
        if (i == 4) {
            return "继续下载";
        }
        if (i != 8) {
            return i != 12 ? aI : com.kwad.sdk.core.response.b.a.af(adInfo);
        }
        return com.kwad.sdk.core.response.b.a.cF(adTemplate);
    }

    private static String a(AdInfo adInfo, int i) {
        if (i == 1) {
            if (com.kwad.sdk.core.response.b.b.dP(adInfo) == null) {
                return "";
            }
            return com.kwad.sdk.core.response.b.b.dP(adInfo);
        }
        if (i != 4 || com.kwad.sdk.core.response.b.b.dQ(adInfo) == null) {
            return "";
        }
        return com.kwad.sdk.core.response.b.b.dQ(adInfo);
    }

    private static String a(AdTemplate adTemplate, AdInfo adInfo, com.kwad.components.core.e.d.d dVar) {
        if (com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
            return a(adTemplate, adInfo, dVar.pZ(), 0);
        }
        String a2 = a(adInfo, Gf);
        return TextUtils.isEmpty(a2) ? "点击跳转详情页或第三方应用" : a2;
    }
}
