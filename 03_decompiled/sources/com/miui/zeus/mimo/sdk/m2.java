package com.miui.zeus.mimo.sdk;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f6798a;

    public m2(r2 r2Var) {
        this.f6798a = r2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2 r2Var = this.f6798a;
        r2Var.a((ViewGroup) r2Var.s, true);
        r2 r2Var2 = this.f6798a;
        RecyclerView recyclerView = r2Var2.s;
        t6 t6Var = new t6();
        r2Var2.v = t6Var;
        t6Var.a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new o2(r2Var2, recyclerView));
    }
}
