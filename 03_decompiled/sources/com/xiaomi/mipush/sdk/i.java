package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dg;
import com.xiaomi.push.gg;
import com.xiaomi.push.gt;
import com.xiaomi.push.hf;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i implements dg {

    /* renamed from: a, reason: collision with root package name */
    private Context f11822a;

    public i(Context context) {
        this.f11822a = context;
    }

    @Override // com.xiaomi.push.dg
    public String a() {
        return b.m158a(this.f11822a).d();
    }

    @Override // com.xiaomi.push.dg
    public void a(hf hfVar, gg ggVar, gt gtVar) {
        u.a(this.f11822a).a((u) hfVar, ggVar, gtVar);
    }
}
