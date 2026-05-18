package com.acse.ottn.activity;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.acse.ottn.a0;
import com.acse.ottn.e4;
import com.acse.ottn.h2;
import com.acse.ottn.l4;
import com.acse.ottn.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SeedingLoadingActivity extends a0 {
    public int e;
    public boolean f;

    public class a implements e4.h {

        /* renamed from: com.acse.ottn.activity.SeedingLoadingActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0047a implements Runnable {
            public RunnableC0047a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SeedingLoadingActivity.this.finish();
            }
        }

        public a() {
        }

        @Override // com.acse.ottn.e4.h
        public void a(String str, String str2) {
            if (SeedingLoadingActivity.this.f) {
                SeedingLoadingActivity.this.finish();
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                h2.a("SeedingLoadingActivity", "write code = " + str);
                o.c().a(SeedingLoadingActivity.this, str);
            }
            try {
                if (!TextUtils.isEmpty(str2)) {
                    l4.c().a(SeedingLoadingActivity.this, str2, "", "");
                }
            } catch (Throwable unused) {
            }
            new Handler().postDelayed(new RunnableC0047a(), SeedingLoadingActivity.this.e);
        }
    }

    public final native String a(Context context);

    @Override // com.acse.ottn.a0, androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // com.acse.ottn.a0, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // com.acse.ottn.a0, androidx.fragment.app.FragmentActivity, android.app.Activity
    @RequiresApi(api = 21)
    public native void onPause();
}
