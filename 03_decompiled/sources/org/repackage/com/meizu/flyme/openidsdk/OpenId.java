package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class OpenId {

    /* renamed from: a, reason: collision with root package name */
    long f12766a;
    String b;
    String c;
    int d;

    public OpenId(String str) {
        this.c = str;
    }

    public void a(int i) {
        this.d = i;
    }

    public void b() {
        this.f12766a = 0L;
    }

    public void a(long j) {
        this.f12766a = j;
    }

    public void a(String str) {
        this.b = str;
    }

    public boolean a() {
        return this.f12766a > System.currentTimeMillis();
    }
}
