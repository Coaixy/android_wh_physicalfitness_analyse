package com.zx.a.I8b7;

import com.zx.a.I8b7.m1;
import com.zx.module.base.Listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class d4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f12627a;

    public d4(g4 g4Var) {
        this.f12627a = g4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m1.a.f12680a.a();
            if (!this.f12627a.b.get()) {
                throw new IllegalStateException("ZXSdkImpl not init, should init firstly");
            }
            g4.a(this.f12627a);
        } catch (Throwable th) {
            Listener listener = this.f12627a.c;
            if (listener != null) {
                listener.onMessage("MESSAGE_ON_ZXID_RECEIVED", o2.a(10000, th.getMessage()));
                StringBuilder sb = new StringBuilder();
                sb.append("ZXCore start failed: ");
                r3.a(th, sb);
            }
        }
    }
}
