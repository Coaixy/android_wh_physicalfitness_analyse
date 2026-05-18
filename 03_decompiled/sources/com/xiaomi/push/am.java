package com.xiaomi.push;

import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class am implements aj {

    /* renamed from: a, reason: collision with root package name */
    private Context f12048a;

    /* renamed from: a, reason: collision with other field name */
    private Class<?> f153a;

    /* renamed from: a, reason: collision with other field name */
    private Object f154a;

    /* renamed from: a, reason: collision with other field name */
    private Method f155a = null;
    private Method b = null;
    private Method c = null;
    private Method d = null;

    public am(Context context) {
        this.f12048a = context;
        a(context);
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo219a() {
        return a(this.f12048a, this.b);
    }

    private String a(Context context, Method method) {
        Object obj = this.f154a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui invoke error", e);
            return null;
        }
    }

    private void a(Context context) {
        try {
            Class<?> a2 = s.a(context, "com.android.id.impl.IdProviderImpl");
            this.f153a = a2;
            this.f154a = a2.newInstance();
            this.b = this.f153a.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui load class error", e);
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo220a() {
        return (this.f153a == null || this.f154a == null) ? false : true;
    }
}
