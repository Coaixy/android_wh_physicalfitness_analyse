package com.baidu.oauth.sdkbqt.auth;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3685a;
    final /* synthetic */ i b;

    public p(i iVar, String str) {
        this.b = iVar;
        this.f3685a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        z = this.b.i;
        if (z) {
            return;
        }
        super/*android.webkit.WebView*/.loadUrl(this.f3685a);
    }
}
