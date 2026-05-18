package com.baidu.oauth.sdkbqt.view;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f3708a;

    public f(e eVar) {
        this.f3708a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3708a.f3707a.setVisibility(4);
        this.f3708a.b.oauthWebView.reload();
    }
}
