package com.vivo.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IPushActionListener f11628a;
    final /* synthetic */ a b;

    public c(a aVar, IPushActionListener iPushActionListener) {
        this.b = aVar;
        this.f11628a = iPushActionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int a2 = com.vivo.push.restructure.a.a().h().a();
        IPushActionListener iPushActionListener = this.f11628a;
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(a2);
        }
    }
}
