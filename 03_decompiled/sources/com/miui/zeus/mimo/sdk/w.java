package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6977a;
    public final /* synthetic */ s b;

    public w(s sVar, String str) {
        this.b = sVar;
        this.f6977a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.f6860a.c(this.f6977a, null);
    }
}
