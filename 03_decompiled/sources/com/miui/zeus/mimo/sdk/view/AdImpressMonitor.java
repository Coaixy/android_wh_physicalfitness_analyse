package com.miui.zeus.mimo.sdk.view;

import android.os.Handler;
import android.view.View;
import com.miui.zeus.mimo.sdk.v8;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdImpressMonitor implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final int f6922a;
    public long b;
    public boolean c;
    public Handler d;
    public a e;
    public View f;

    public interface a {
        void onAdShow();
    }

    public AdImpressMonitor(Handler handler) {
        int i = v8.f6910a;
        this.f6922a = 500;
        this.b = 0L;
        this.c = false;
        this.d = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        NCall.IV(new Object[]{485, this});
    }
}
