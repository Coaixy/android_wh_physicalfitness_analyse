package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6881a;
    public final /* synthetic */ String b;
    public final /* synthetic */ s c;

    public t(s sVar, String str, String str2) {
        this.c = sVar;
        this.f6881a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f6860a.a(this.f6881a, this.b);
    }
}
