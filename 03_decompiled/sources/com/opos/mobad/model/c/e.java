package com.opos.mobad.model.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private String f8509a;
    private String b;
    private String c;

    public String a() {
        return this.f8509a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8509a.equals(eVar.a()) && this.b.equals(eVar.b());
    }

    public int hashCode() {
        return this.f8509a.hashCode() * this.b.hashCode();
    }

    public String toString() {
        return "FetchMaterialEntity{url='" + this.f8509a + "', md5='" + this.b + "', savePath='" + this.c + "'}";
    }

    public void a(String str) {
        this.f8509a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }
}
