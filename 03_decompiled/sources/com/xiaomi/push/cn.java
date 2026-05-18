package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cn implements fg, fl {

    /* renamed from: a, reason: collision with root package name */
    private Context f12110a;

    public cn(Context context) {
        this.f12110a = context;
    }

    @Override // com.xiaomi.push.fg
    public void a(es esVar) {
        if (esVar != null && esVar.a() == 0 && "PING".equals(esVar.m473a())) {
            cu.c(this.f12110a);
        } else {
            cu.a(this.f12110a);
        }
    }

    @Override // com.xiaomi.push.fg
    public void a(fp fpVar) {
        cu.a(this.f12110a);
    }

    @Override // com.xiaomi.push.fl
    /* renamed from: a */
    public boolean mo323a(fp fpVar) {
        return true;
    }
}
