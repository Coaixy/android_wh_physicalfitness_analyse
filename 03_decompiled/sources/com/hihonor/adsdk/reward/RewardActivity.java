package com.hihonor.adsdk.reward;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.api.reward.RewardItem;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.base.widget.base.e;
import com.hihonor.adsdk.reward.e.e;
import com.hihonor.adsdk.reward.e.o;
import com.hihonor.adsdk.reward.e.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class RewardActivity extends com.hihonor.adsdk.base.widget.base.a implements x {
    private static final String l = "RewardActivity";
    private static final String m = "info";
    private static final String n = "reward";
    private static final String o = "KEY_REWARD_ALREADY";
    private static AdListener p;

    /* renamed from: a, reason: collision with root package name */
    private BaseAd f4995a;
    private Video b;
    private final e c = new e();
    private String d;
    private FrameLayout e;
    private int f;
    private AlertDialog g;
    private AlertDialog h;
    private o i;
    private com.hihonor.adsdk.reward.e.c j;
    private com.hihonor.adsdk.reward.e.a k;

    public class a implements e.a {
        public a() {
        }

        @Override // com.hihonor.adsdk.reward.e.e.a
        public void a() {
            if (RewardActivity.this.k != null) {
                RewardActivity.this.k.c(RewardActivity.this.j);
            }
        }

        @Override // com.hihonor.adsdk.reward.e.e.a
        public void b() {
            RewardActivity.this.f();
        }
    }

    private native void a(int i, String str);

    public static native void a(Activity activity, BaseAd baseAd, RewardItem rewardItem);

    private native boolean a(Intent intent);

    private native void d();

    /* JADX INFO: Access modifiers changed from: private */
    public native void e();

    /* JADX INFO: Access modifiers changed from: private */
    public native void f();

    private native void g();

    private native void h();

    private native void i();

    private native void k();

    private native void l();

    @Override // com.hihonor.adsdk.reward.e.x
    public native void a();

    @Override // com.hihonor.adsdk.reward.e.x
    public native void b();

    @Override // com.hihonor.adsdk.reward.e.x
    public native void c();

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native void hnadsb(Bundle bundle);

    public native boolean j();

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NonNull Configuration configuration);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int i, KeyEvent keyEvent);

    @Override // android.app.Activity
    public native void onPause();

    @Override // android.app.Activity
    public native void onRestoreInstanceState(@NonNull Bundle bundle);

    @Override // android.app.Activity
    public native void onResume();

    @Override // android.app.Activity
    public native void onSaveInstanceState(@NonNull Bundle bundle);

    @Override // android.app.Activity, android.view.Window.Callback
    public native void onWindowFocusChanged(boolean z);

    public static void a(AdListener adListener) {
        p = adListener;
    }
}
