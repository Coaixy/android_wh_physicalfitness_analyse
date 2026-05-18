package com.miui.zeus.mimo.sdk;

import android.app.Application;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u5 implements n5 {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f6900a;

        public a(u5 u5Var, Application application) {
            this.f6900a = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            o4.a(this.f6900a);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n5
    public void a(Application application) {
        o8.i.execute(new a(this, application));
    }
}
