package cn.fly.verify;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f1592a;
    private String b;
    private int c;
    private String d;
    private int e;
    private String f;
    private long g;
    private long h;
    private long i;
    private boolean j;
    private boolean k;
    private String l;
    private boolean m;
    private String o;
    private String p;
    private boolean q;
    private Integer s;
    private String t;
    private Integer u;
    private Integer v;
    private Integer w;
    private Integer x;
    private boolean r = false;
    private final long n = System.currentTimeMillis();

    /* renamed from: cn.fly.verify.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1593a;

        static {
            int[] iArr = new int[f.values().length];
            f1593a = iArr;
            try {
                iArr[f.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1593a[f.PREVERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1593a[f.AUTHPAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1593a[f.VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1593a[f.LOG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(f fVar, String str) {
        String str2;
        int i = AnonymousClass1.f1593a[fVar.ordinal()];
        if (i == 1) {
            str2 = "init";
        } else if (i == 2) {
            str2 = "preVerify";
        } else if (i == 3) {
            str2 = "authPageOpend";
        } else {
            if (i != 4) {
                if (i == 5) {
                    str2 = "log";
                }
                this.b = str;
            }
            str2 = "verify";
        }
        this.f1592a = str2;
        this.b = str;
    }

    public void a(int i) {
        this.c = i;
    }

    public String b() {
        return this.p;
    }

    public String c() {
        return this.f1592a;
    }

    public String d() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    public String f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public String h() {
        return this.f;
    }

    public long i() {
        return this.g;
    }

    public long j() {
        return this.h;
    }

    public long k() {
        return this.i;
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.k;
    }

    public String n() {
        return this.l;
    }

    public boolean o() {
        return this.m;
    }

    public boolean p() {
        return this.q;
    }

    public String q() {
        return this.o;
    }

    public Integer r() {
        return this.s;
    }

    public String s() {
        return this.t;
    }

    public Integer t() {
        return this.u;
    }

    public Integer u() {
        return this.v;
    }

    public Integer v() {
        return this.w;
    }

    public Integer w() {
        return this.x;
    }

    public void a(long j) {
        this.g = j;
    }

    public void b(int i) {
        this.e = i;
    }

    public void c(int i) {
        this.v = Integer.valueOf(i);
    }

    public void d(Integer num) {
        this.x = num;
    }

    public void e(String str) {
        this.o = str;
    }

    public void f(String str) {
        this.t = str;
    }

    public void a(Integer num) {
        this.s = num;
    }

    public void b(long j) {
        this.h = j;
    }

    public void c(long j) {
        this.i = j;
    }

    public void d(String str) {
        this.l = str;
    }

    public void a(String str) {
        this.p = str;
    }

    public void b(Integer num) {
        this.u = num;
    }

    public void c(Integer num) {
        this.w = num;
    }

    public void a(boolean z) {
        this.r = z;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.f = str;
    }

    public boolean a() {
        return this.r;
    }

    public void b(boolean z) {
        this.m = z;
    }

    public void c(boolean z) {
        this.q = z;
    }
}
