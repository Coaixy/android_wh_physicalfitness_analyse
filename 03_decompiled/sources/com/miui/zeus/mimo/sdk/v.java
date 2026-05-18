package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6905a;
    public final /* synthetic */ String b;
    public final /* synthetic */ s c;

    public v(s sVar, String str, String str2) {
        this.c = sVar;
        this.f6905a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f6860a.b(this.f6905a, this.b);
    }
}
