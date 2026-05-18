package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class px extends py {

    /* renamed from: a, reason: collision with root package name */
    protected int f3103a;
    protected long b;
    private String d;
    private Context e;

    public px(Context context, int i, String str, py pyVar) {
        super(pyVar);
        this.f3103a = i;
        this.d = str;
        this.e = context;
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final void a_(boolean z) {
        super.a_(z);
        if (z) {
            String str = this.d;
            long currentTimeMillis = System.currentTimeMillis();
            this.b = currentTimeMillis;
            nt.a(this.e, str, String.valueOf(currentTimeMillis));
        }
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final boolean c() {
        if (this.b == 0) {
            String a2 = nt.a(this.e, this.d);
            this.b = TextUtils.isEmpty(a2) ? 0L : Long.parseLong(a2);
        }
        return System.currentTimeMillis() - this.b >= ((long) this.f3103a);
    }
}
