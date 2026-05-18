package com.efs.sdk.base.core.e;

import com.efs.sdk.base.core.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private com.efs.sdk.base.core.e.a.a f4082a;

    public abstract com.efs.sdk.base.core.e.a.a a();

    public final void a(com.efs.sdk.base.core.d.b bVar) {
        try {
            if (this.f4082a == null) {
                synchronized (this) {
                    try {
                        if (this.f4082a == null) {
                            com.efs.sdk.base.core.e.a.a a2 = a();
                            this.f4082a = a2;
                            if (a2 == null) {
                                return;
                            }
                        }
                    } finally {
                    }
                }
            }
            this.f4082a.a(bVar);
        } catch (Throwable th) {
            Log.e("efs.processor", "log handle error", th);
        }
    }
}
