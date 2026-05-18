package com.tianmu.c.p.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f10785a;
    private final String b;
    private final com.tianmu.c.p.y.a c;
    private final d d;

    public class a implements f {

        /* renamed from: a, reason: collision with root package name */
        final g f10786a;
        final c b;

        public a(c cVar, g gVar) {
            this.b = cVar;
            this.f10786a = gVar;
        }

        @Override // com.tianmu.c.p.y.f
        public void a(String str, Object obj) {
            if (this.b.d != null) {
                try {
                    this.b.d.a(str, obj);
                } catch (Exception e) {
                    System.err.println("Error in onSuccess for task " + str + ": " + e.getMessage());
                }
            }
            if (this.b.d != null) {
                try {
                    this.b.d.a(str);
                } catch (Exception e2) {
                    System.err.println("Error in onCompleted for task " + str + ": " + e2.getMessage());
                }
            }
            g gVar = this.f10786a;
            if (gVar != null) {
                gVar.a(this.b.f10785a, str, true, obj, null);
            }
        }
    }

    public c(String str, String str2, com.tianmu.c.p.y.a aVar, d dVar) {
        if (str == null || str2 == null || aVar == null) {
            throw new IllegalArgumentException("Key, taskId and asyncTask cannot be null");
        }
        this.f10785a = str;
        this.b = str2;
        this.c = aVar;
        this.d = dVar;
    }

    public void a(g gVar) {
        d dVar = this.d;
        if (dVar != null) {
            try {
                dVar.b(this.b);
            } catch (Exception e) {
                System.err.println("Error in onBeforeExecute for task " + this.b + ": " + e.getMessage());
            }
        }
        this.c.a(new a(this, gVar));
    }
}
