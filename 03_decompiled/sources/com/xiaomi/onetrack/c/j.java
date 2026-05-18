package com.xiaomi.onetrack.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11941a;
    public final /* synthetic */ String b;

    public j(String str, String str2) {
        this.f11941a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.api.c.a().e();
        i.c(this.f11941a, this.b);
    }
}
