package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class u7 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadButtonICP f6902a;

    public u7(DownloadButtonICP downloadButtonICP) {
        this.f6902a = downloadButtonICP;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f6902a.setEnabled(true);
        this.f6902a.f6953a.setProgress(0);
        this.f6902a.f6953a.setVisibility(0);
        this.f6902a.b.setText(ijiami_1011.s.s.s.d(new byte[]{86, 19}, "f68937"));
        DownloadButtonICP downloadButtonICP = this.f6902a;
        downloadButtonICP.b.setTextColor(downloadButtonICP.h);
        this.f6902a.c.setVisibility(8);
        this.f6902a.f();
    }
}
