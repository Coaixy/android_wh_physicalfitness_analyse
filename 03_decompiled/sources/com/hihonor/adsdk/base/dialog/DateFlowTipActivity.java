package com.hihonor.adsdk.base.dialog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.download.f;
import com.hihonor.adsdk.base.download.g;
import com.hihonor.adsdk.base.download.p;
import com.hihonor.adsdk.base.g.j.d.x0;
import com.hihonor.adsdk.base.g.j.d.y0;
import com.hihonor.adsdk.base.g.k.c.o;
import com.hihonor.adsdk.base.j.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class DateFlowTipActivity extends com.hihonor.adsdk.base.widget.base.a {
    private static final String hnadsi = "DateFlowTipActivityTAG";
    private static final String hnadsj = "key_base_ad";
    private static final String hnadsk = "key_scene";
    private static final String hnadsl = "androidhwext:style/Theme." + m.hnadsc() + ".Dialog.Alert";
    private static final String hnadsm = "androidhwext:style/Theme." + m.hnadsc() + ".Dark.Emphasize.Dialog";
    private static b hnadsn;
    private BaseAd hnadse;
    private int hnadsf;
    private f hnadsg;
    private c hnadsh;

    public interface b {
        void hnadsa();
    }

    public class c implements p {
        private boolean hnadsa;

        private c() {
            this.hnadsa = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hnadsb() {
            this.hnadsa = true;
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadsc(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(DateFlowTipActivity.hnadsi, "onPauseFail, code: " + i + ", msg: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadsd(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(DateFlowTipActivity.hnadsi, "onGetAppStatusFail, code: " + i + ", msg: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadse(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(DateFlowTipActivity.hnadsi, "onCancelFail, code: " + i + ", msg: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadsa(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(DateFlowTipActivity.hnadsi, "onStartInstallFail, code: " + i + ", msg: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadsb(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(DateFlowTipActivity.hnadsi, "onStartDownloadFail, code: " + i + ", msg: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.base.download.p
        public void hnadsa(g gVar) {
            if (gVar == null) {
                com.hihonor.adsdk.common.b.b.hnadsa(DateFlowTipActivity.hnadsi, (Object) "onStatusChange#adDiInfo is null");
                return;
            }
            if (this.hnadsa) {
                com.hihonor.adsdk.common.b.b.hnadsa(DateFlowTipActivity.hnadsi, (Object) "onStatusChange#isInterceptionReporting is true");
                return;
            }
            if (gVar.hnadsz() == 1) {
                com.hihonor.adsdk.common.b.b.hnadsa(DateFlowTipActivity.hnadsi, "onStatusChange adDiInfo from manual status:%s", Integer.valueOf(gVar.k()));
                return;
            }
            com.hihonor.adsdk.common.b.b.hnadsa(DateFlowTipActivity.hnadsi, "onStatusChange#adDiInfo.getStatus = %s ", Integer.valueOf(gVar.k()));
            if (gVar.k() == 2003) {
                new y0(DateFlowTipActivity.this.hnadsf, DateFlowTipActivity.this.hnadse.getAdUnitId(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(DateFlowTipActivity.this.hnadse)).hnadse();
                new o(DateFlowTipActivity.this.hnadsf).hnadsa(DateFlowTipActivity.this.hnadse, DateFlowTipActivity.this.hnadse.getTrackUrl().getCommons());
                hnadsa();
                return;
            }
            if (gVar.k() == 2008) {
                new x0(DateFlowTipActivity.this.hnadsf, DateFlowTipActivity.this.hnadse.getAdUnitId(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(DateFlowTipActivity.this.hnadse)).hnadse();
                new o(DateFlowTipActivity.this.hnadsf).hnadsa(DateFlowTipActivity.this.hnadse, DateFlowTipActivity.this.hnadse.getTrackUrl().getCommons());
                hnadsa();
            }
        }

        private void hnadsa() {
            if (DateFlowTipActivity.this.isFinishing()) {
                return;
            }
            DateFlowTipActivity.this.finish();
        }
    }

    private native String hnadsa(long j);

    private native void hnadsa(AlertDialog alertDialog);

    public static native void hnadsa(BaseAd baseAd, int i);

    public static native void hnadsa(BaseAd baseAd, int i, b bVar);

    private native void hnadsa(com.hihonor.adsdk.base.g.j.d.h1.a aVar);

    private native int hnadsb();

    private native void hnadsb(@NonNull AlertDialog alertDialog);

    private native void hnadsb(com.hihonor.adsdk.base.g.j.d.h1.a aVar);

    private native void hnadsc(com.hihonor.adsdk.base.g.j.d.h1.a aVar);

    @Override // android.app.Activity
    public native void finish();

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native void hnadsb(@Nullable Bundle bundle);

    public native void hnadsc();

    @Override // android.app.Activity
    public native void onDestroy();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsb(com.hihonor.adsdk.base.g.j.d.h1.a aVar, DialogInterface dialogInterface, int i) {
        hnadsa(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(com.hihonor.adsdk.base.g.j.d.h1.a aVar, DialogInterface dialogInterface, int i) {
        this.hnadsh.hnadsb();
        this.hnadsg.hnadsa(null, this.hnadsf, true);
        hnadsb(aVar);
        b bVar = hnadsn;
        if (bVar != null) {
            bVar.hnadsa();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(DialogInterface dialogInterface) {
        if (isFinishing()) {
            return;
        }
        finish();
    }
}
