package com.miui.zeus.mimo.sdk;

import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m5 extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f6800a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l5.a(m5.this.f6800a);
        }
    }

    public m5(l5 l5Var) {
        this.f6800a = l5Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.f6800a.c()) {
            o8.d(new a());
        }
    }
}
