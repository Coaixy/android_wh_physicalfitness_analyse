package com.tianmu.e.r.q;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class y {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10961a;
    private final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).d();
            return true;
        }
    }

    public void a(v<?> vVar, boolean z) {
        synchronized (this) {
            try {
                if (!this.f10961a && !z) {
                    this.f10961a = true;
                    vVar.d();
                    this.f10961a = false;
                }
                this.b.obtainMessage(1, vVar).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
