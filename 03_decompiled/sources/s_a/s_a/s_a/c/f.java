package s_a.s_a.s_a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public String f12800a;
    public long b;

    public f(String str, long j) {
        this.f12800a = str;
        this.b = j;
    }

    public boolean a(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.b;
        if (currentTimeMillis >= j) {
            h.a("invalid");
            return false;
        }
        if (Math.abs(j - currentTimeMillis) <= a.b(str)) {
            return true;
        }
        h.a("invalid");
        return false;
    }
}
