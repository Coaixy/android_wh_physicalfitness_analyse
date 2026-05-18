package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class ValueData {

    /* renamed from: a, reason: collision with root package name */
    public String f12769a;
    public int b;
    public long c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f12769a = str;
        this.b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f12769a + "', code=" + this.b + ", expired=" + this.c + '}';
    }
}
