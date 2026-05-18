package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.ad.template.TemplateAdWebView;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f6728a;
    public final /* synthetic */ TemplateAdWebView b;

    public h3(TemplateAdWebView templateAdWebView, View view) {
        this.b = templateAdWebView;
        this.f6728a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        TemplateAdWebView.a(this.b, AdEvent.CLOSE, null, this.f6728a);
    }
}
