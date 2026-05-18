package com.oplus.log.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b implements com.oplus.log.a {

    /* renamed from: a, reason: collision with root package name */
    private int f7158a = 1;
    private int b = 1;

    public int a() {
        return this.f7158a;
    }

    public abstract void a(String str, String str2, boolean z, byte b);

    public int b() {
        return this.b;
    }

    public int c() {
        return 101;
    }

    @Override // com.oplus.log.a
    public void d(String str, String str2, boolean z) {
        a(str, str2, z, (byte) 4);
    }

    @Override // com.oplus.log.a
    public void e(String str, String str2, boolean z) {
        a(str, str2, z, (byte) 5);
    }

    public void a(int i) {
        this.f7158a = i;
    }

    public void b(int i) {
        this.b = i;
    }

    @Override // com.oplus.log.a
    public void c(String str, String str2) {
        a(str, str2, this.b != -1, (byte) 5);
    }

    @Override // com.oplus.log.a
    public void a(String str, String str2) {
        a(str, str2, this.b != -1, (byte) 2);
    }

    @Override // com.oplus.log.a
    public void b(String str, String str2) {
        a(str, str2, this.b != -1, (byte) 4);
    }

    @Override // com.oplus.log.a
    public void c(String str, String str2, boolean z) {
        a(str, str2, z, (byte) 3);
    }

    @Override // com.oplus.log.a
    public void a(String str, String str2, boolean z) {
        a(str, str2, z, (byte) 2);
    }

    @Override // com.oplus.log.a
    public void b(String str, String str2, boolean z) {
        a(str, str2, z, (byte) 1);
    }
}
