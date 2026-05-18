package com.miui.zeus.mimo.sdk;

import android.widget.TextView;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class v7 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadButtonICP f6909a;

    public v7(DownloadButtonICP downloadButtonICP) {
        this.f6909a = downloadButtonICP;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView;
        int i;
        this.f6909a.setEnabled(true);
        this.f6909a.b.setText(ijiami_1011.s.s.s.d(new byte[]{-44, -34, -97, -42, -38, -56}, "3e81ae"));
        DownloadButtonICP downloadButtonICP = this.f6909a;
        if (downloadButtonICP.j) {
            int progress = downloadButtonICP.f6953a.getProgress();
            DownloadButtonICP downloadButtonICP2 = this.f6909a;
            if (progress >= downloadButtonICP2.l) {
                textView = downloadButtonICP2.b;
                i = downloadButtonICP2.g;
            } else {
                textView = downloadButtonICP2.b;
                i = downloadButtonICP2.h;
            }
            textView.setTextColor(i);
        }
        this.f6909a.c.setVisibility(0);
    }
}
