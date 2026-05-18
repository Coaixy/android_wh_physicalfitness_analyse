package com.vivo.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    protected Context f11701a;
    private int b;
    private v c;

    public s(v vVar) {
        this.b = -1;
        this.c = vVar;
        int b = vVar.b();
        this.b = b;
        if (b < 0) {
            throw new IllegalArgumentException("PushTask need a > 0 task id.");
        }
        this.f11701a = m.a().h();
    }

    public final int a() {
        return this.b;
    }

    public abstract void a(v vVar);

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f11701a;
        if (context != null && !(this.c instanceof com.vivo.push.b.n)) {
            com.vivo.push.util.t.a(context, "[执行指令]" + this.c);
        }
        a(this.c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        v vVar = this.c;
        sb.append(vVar == null ? "[null]" : vVar.toString());
        sb.append(com.alipay.sdk.util.f.d);
        return sb.toString();
    }
}
