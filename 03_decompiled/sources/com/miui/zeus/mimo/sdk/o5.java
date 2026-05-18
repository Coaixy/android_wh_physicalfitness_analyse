package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.w3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o5 implements n5 {

    /* renamed from: a, reason: collision with root package name */
    public Activity f6821a;

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            o5.this.f6821a = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            o5.this.f6821a = activity;
            w3 w3Var = w3.a.f6979a;
            if (w3Var.f6978a) {
                w3Var.f6978a = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            o5.this.f6821a = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            if (activity == o5.this.f6821a) {
                w3 w3Var = w3.a.f6979a;
                if (w3Var.f6978a) {
                    return;
                }
                w3Var.f6978a = true;
            }
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n5
    public void a(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }
}
