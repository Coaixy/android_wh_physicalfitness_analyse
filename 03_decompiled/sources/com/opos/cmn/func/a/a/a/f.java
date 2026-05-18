package com.opos.cmn.func.a.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7400a;
    public final long b;
    public final String c;
    public final String d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7401a = true;
        private long b = 0;
        private String c = "";
        private String d = "";

        public f a() {
            if (this.b <= 0) {
                this.b = com.opos.cmn.func.a.b.a.a.a() ? 173525275249090560L : 183258695109709824L;
            }
            return new f(this);
        }
    }

    private f(a aVar) {
        this.f7400a = aVar.f7401a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public String toString() {
        return "IPv6Config{useIpv6Switcher=" + this.f7400a + ", ipv6ConfigId=" + this.b + ", channelId='" + this.c + "', buildNumber='" + this.d + "'}";
    }
}
