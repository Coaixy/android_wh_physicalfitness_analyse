package cn.fly.verify.util;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1651a;
    private Object b;
    private String c;
    private cn.fly.verify.d d;

    public i(String str) {
        this.c = str == null ? getClass().getSimpleName() : str;
    }

    public synchronized Object a() {
        if (!this.f1651a) {
            this.b = null;
            this.f1651a = true;
            cn.fly.verify.e.a().a(this.c + " do lock");
            return null;
        }
        try {
            cn.fly.verify.e.a().a(this.c + " wait lock");
            wait();
            cn.fly.verify.e.a().a(this.c + " after wait, result = " + this.b);
            return this.b;
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
            return null;
        }
    }

    public synchronized Object b() {
        if (!this.f1651a) {
            return null;
        }
        try {
            cn.fly.verify.e.a().a(this.c + " wait lock");
            wait();
            cn.fly.verify.e.a().a(this.c + " after wait, result = " + this.b);
            return this.b;
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
            return null;
        }
    }

    public cn.fly.verify.d c() {
        cn.fly.verify.e.a().a("last:" + this.d.a());
        return this.d;
    }

    public void a(cn.fly.verify.d dVar) {
        this.d = dVar;
        cn.fly.verify.e.a().a("last:" + dVar.a());
    }

    public synchronized void a(Object obj) {
        if (obj != null) {
            this.b = obj;
        }
        try {
            if (this.f1651a) {
                cn.fly.verify.e.a().a(this.c + " notify wait");
                notifyAll();
                this.f1651a = false;
            }
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
        }
    }
}
