package com.hihonor.adsdk.base.callback;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g implements View.OnClickListener {
    private static final String hnadsb = "ClickListener";
    private static final int hnadsc = 800;
    private static long hnadsd;
    private final View.OnClickListener hnadsa;

    public g(View.OnClickListener onClickListener) {
        this.hnadsa = onClickListener;
    }

    private boolean hnadsa() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = hnadsd;
        if (currentTimeMillis <= j) {
            hnadsd = currentTimeMillis;
            return false;
        }
        if (currentTimeMillis - j <= 800) {
            return true;
        }
        hnadsd = currentTimeMillis;
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (hnadsa()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onDownloadAndInstallClick: fast click", new Object[0]);
        } else {
            this.hnadsa.onClick(view);
        }
    }
}
