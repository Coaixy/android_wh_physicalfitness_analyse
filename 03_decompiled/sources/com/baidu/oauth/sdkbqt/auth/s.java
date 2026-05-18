package com.baidu.oauth.sdkbqt.auth;

import android.view.View;
import android.widget.ProgressBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3688a;

    public s(i iVar) {
        this.f3688a = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressBar progressBar;
        View view;
        View view2;
        ProgressBar progressBar2;
        progressBar = this.f3688a.l;
        if (progressBar != null) {
            progressBar2 = this.f3688a.l;
            progressBar2.setVisibility(8);
        }
        view = this.f3688a.g;
        if (view != null) {
            view2 = this.f3688a.g;
            view2.setVisibility(0);
        }
    }
}
