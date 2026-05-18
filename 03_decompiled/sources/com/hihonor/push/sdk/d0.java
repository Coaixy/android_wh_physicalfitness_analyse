package com.hihonor.push.sdk;

import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.z;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d0 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f5173a = new AtomicInteger(1);
    public volatile IPushInvoke b;
    public final b0.a c;
    public f0 d;

    public d0(b0.a aVar) {
        this.c = aVar;
    }

    public boolean a() {
        return this.f5173a.get() == 3 || this.f5173a.get() == 4;
    }

    public final void a(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("notifyFailed result: ");
        sb.append(i);
        b0.a aVar = this.c;
        if (aVar != null) {
            z.a aVar2 = (z.a) aVar;
            if (Looper.myLooper() == z.this.f5217a.getLooper()) {
                aVar2.a(HonorPushErrorEnum.fromCode(i));
            } else {
                z.this.f5217a.post(new y(aVar2, i));
            }
        }
    }
}
