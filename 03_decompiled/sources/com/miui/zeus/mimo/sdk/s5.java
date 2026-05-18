package com.miui.zeus.mimo.sdk;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.jni.NativeUtils;
import com.miui.zeus.mimo.sdk.g4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s5 implements n5 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f6868a;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f6869a;

        public a(s5 s5Var, Application application) {
            this.f6869a = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s5.f6868a) {
                return;
            }
            boolean unused = s5.f6868a = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{114, 8, 46, 9, 101, 71, 56, 50, 86, 69, 85, 85, 125, 73, 1, 19, 10, 10, 59, 38, 7, 68, 86, 49, 2, 79, 59, 86, 14, 67, 45, 11, 90, SignedBytes.MAX_POWER_OF_TWO, 110, 49, 10, 77, 3, 55, 2, 95}, "39bd77")));
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6869a.registerReceiver(new b(), intentFilter, 2);
            } else {
                this.f6869a.registerReceiver(new b(), intentFilter);
            }
        }
    }

    public static class b extends BroadcastReceiver {

        public class a implements Runnable {
            public a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    g4.a.f6721a.b();
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null || !TextUtils.equals(intent.getAction(), NativeUtils.a(ijiami_1011.s.s.s.d(new byte[]{112, 83, Byte.MAX_VALUE, 91, 49, 66, 56, 50, 86, 69, 85, 85, Byte.MAX_VALUE, Ascii.DC2, 80, 65, 94, 15, 59, 38, 7, 68, 86, 49, 0, Ascii.DC4, 106, 4, 90, 70, 45, 11, 90, SignedBytes.MAX_POWER_OF_TWO, 110, 49, 8, Ascii.SYN, 82, 101, 86, 90}, "1b36c2")))) {
                return;
            }
            o8.h.execute(new a(this));
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n5
    public void a(Application application) {
        o8.h.execute(new a(this, application));
    }
}
