package com.miui.zeus.mimo.sdk;

import android.widget.Toast;
import com.miui.zeus.mimo.sdk.download.AutoDownloadController;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoDownloadController f6738a;

    public i4(AutoDownloadController autoDownloadController) {
        this.f6738a = autoDownloadController;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f6738a.b == -4) {
            Toast.makeText(p8.f6839a, ijiami_1011.s.s.s.d(new byte[]{-126, -36, -70, -118, -115, -119, -124, -63, -125, -40, -125, -61}, "fd1b04"), 0).show();
        }
    }
}
