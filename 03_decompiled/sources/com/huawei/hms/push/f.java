package com.huawei.hms.push;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<a> f5651a;

    public interface a {
        void a(Message message);
    }

    public f(a aVar) {
        this.f5651a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        a aVar = this.f5651a.get();
        if (aVar != null) {
            aVar.a(message);
        }
    }
}
