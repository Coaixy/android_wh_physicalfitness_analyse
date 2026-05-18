package com.baidu.oauth.sdkbqt.auth;

import android.view.View;
import android.widget.ProgressBar;
import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3687a;

    public r(i iVar) {
        this.f3687a = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressBar progressBar;
        i.C0096i c0096i;
        i.j jVar;
        String str;
        View view;
        View view2;
        ProgressBar progressBar2;
        progressBar = this.f3687a.l;
        if (progressBar != null) {
            progressBar2 = this.f3687a.l;
            progressBar2.setVisibility(8);
        }
        c0096i = this.f3687a.f;
        jVar = this.f3687a.o;
        str = jVar.b;
        c0096i.f3677a = str;
        view = this.f3687a.h;
        if (view != null) {
            view2 = this.f3687a.h;
            view2.setVisibility(0);
        }
    }
}
