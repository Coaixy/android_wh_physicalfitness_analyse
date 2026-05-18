package com.hihonor.adsdk.base.download;

import android.text.TextUtils;
import com.hihonor.adsdk.base.download.k;
import com.hihonor.adsdk.common.f.t;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class k {
    private static final String hnadsc = "DownloadUrlManager";
    private static final String hnadsd = "pkgType";
    private static final String hnadse = "packageSet";
    private final t hnadsa;
    private final t hnadsb;

    public static class b {
        private static final k hnadsa = new k();
        private static final Boolean hnadsb = Boolean.TRUE;

        private b() {
        }
    }

    public static k hnadsa() {
        return b.hnadsa;
    }

    public void hnadsb(g gVar) {
        if (b.hnadsb.booleanValue() || gVar == null) {
            return;
        }
        if (gVar.d() == 2 && gVar.hnadsv() == 0) {
            return;
        }
        String hnadsd2 = gVar.hnadsd();
        String a2 = gVar.a();
        int d = gVar.d();
        if (TextUtils.isEmpty(hnadsd2) || TextUtils.isEmpty(a2) || !TextUtils.isEmpty(this.hnadsa.hnadsg(hnadsd2))) {
            return;
        }
        this.hnadsa.hnadsa(hnadsd2, a2, true);
        this.hnadsb.hnadsa(hnadsd2, d, true);
        Set<String> hnadsh = this.hnadsa.hnadsh(hnadse);
        hnadsh.add(hnadsd2);
        this.hnadsa.hnadsa(hnadse, hnadsh, true);
    }

    private k() {
        this.hnadsa = t.hnadsd(hnadsc);
        this.hnadsb = t.hnadsd(hnadsd);
    }

    public void hnadsa(String str) {
        if (b.hnadsb.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        this.hnadsb.hnadsc(str, true);
        this.hnadsa.hnadsc(str, true);
        Set<String> hnadsh = this.hnadsa.hnadsh(hnadse);
        hnadsh.remove(str);
        this.hnadsa.hnadsa(hnadse, hnadsh, true);
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "clearDownloadUrl pkg:" + str + " set:" + hnadsh, new Object[0]);
    }

    public void hnadsa(g gVar) {
        if (b.hnadsb.booleanValue() || gVar == null) {
            return;
        }
        if (gVar.d() == 2 && gVar.hnadsv() == 0) {
            return;
        }
        String hnadsg = this.hnadsa.hnadsg(gVar.hnadsd());
        if (TextUtils.isEmpty(hnadsg)) {
            return;
        }
        gVar.hnadsi(hnadsg);
    }

    public void hnadsb(String str, int i) {
        if (b.hnadsb.booleanValue()) {
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "removeStatus pkg:" + str + " status:" + i, new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (i == -1 || i == 2008 || i == 2005 || i == 2011 || i == 2100 || i == 2012) {
            hnadsa(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(String str, int i) {
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "queryAppStatus package:" + str + " status:" + i, new Object[0]);
        hnadsb(str, i);
    }

    public void hnadsb() {
        if (b.hnadsb.booleanValue()) {
            return;
        }
        Set<String> hnadsh = this.hnadsa.hnadsh(hnadse);
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "getDownloadUrlListAppStatus onInitResult set: " + hnadsh.size(), new Object[0]);
        if (hnadsh.isEmpty()) {
            return;
        }
        for (String str : hnadsh) {
            int hnadsa = this.hnadsb.hnadsa(str, -1);
            if (hnadsa >= 0) {
                d.hnadsa().hnadsa(str, hnadsa, new m() { // from class: ms1
                    @Override // com.hihonor.adsdk.base.download.m
                    public final void hnadsa(String str2, int i) {
                        k.this.hnadsa(str2, i);
                    }
                });
            }
        }
    }
}
