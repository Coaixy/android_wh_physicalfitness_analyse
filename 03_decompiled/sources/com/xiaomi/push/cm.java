package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cm implements fg, fl {

    /* renamed from: a, reason: collision with root package name */
    private Context f12109a;

    public cm(Context context) {
        this.f12109a = context;
    }

    @Override // com.xiaomi.push.fg
    public void a(es esVar) {
        if (esVar != null && esVar.a() == 0 && "PING".equals(esVar.m473a())) {
            cu.d(this.f12109a);
        } else {
            cu.b(this.f12109a);
        }
    }

    @Override // com.xiaomi.push.fg
    public void a(fp fpVar) {
        cu.b(this.f12109a);
    }

    @Override // com.xiaomi.push.fl
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo323a(fp fpVar) {
        return true;
    }
}
