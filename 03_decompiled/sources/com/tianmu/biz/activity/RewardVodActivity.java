package com.tianmu.biz.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.ad.RewardAd;
import com.tianmu.ad.bean.RewardAdInfo;
import com.tianmu.biz.listener.d;
import com.tianmu.biz.widget.AdVideoView;
import com.tianmu.biz.widget.RewardParentLayout;
import com.tianmu.biz.widget.j;
import com.tianmu.c.j.c;
import com.tianmu.c.j.g;
import com.tianmu.c.k.a;
import com.tianmu.c.k.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RewardVodActivity extends Activity implements AdVideoView.a, b {
    private static long W = 30000;
    private int A;
    private int B;
    protected int C;
    private int D;
    private int E;
    protected int F;
    protected g G;
    protected RewardAd H;
    protected RewardAdInfo I;
    protected c J;
    protected com.tianmu.biz.widget.g K;
    private FrameLayout L;
    protected com.tianmu.biz.widget.b M;
    private boolean P;
    private a Q;
    private com.tianmu.biz.widget.u.a S;
    protected boolean T;
    protected int U;
    protected CountDownTimer V;

    /* renamed from: a, reason: collision with root package name */
    private String f10349a;
    private String b;
    protected int c;
    private boolean d;
    protected RewardParentLayout e;
    private RelativeLayout f;
    protected AdVideoView g;
    protected TextView h;
    private ImageView i;
    private ImageView j;
    protected RelativeLayout k;
    protected RelativeLayout l;
    protected j m;
    protected FrameLayout n;
    private boolean o;
    protected boolean p;
    private CountDownTimer r;
    protected boolean s;
    private boolean t;
    private boolean u;
    protected int v;
    private long w;
    private boolean x;
    private boolean y;
    private boolean z;
    private Handler q = new Handler(Looper.getMainLooper());
    private Handler N = new Handler(Looper.getMainLooper());
    private boolean O = false;
    protected d R = new d(this) { // from class: com.tianmu.biz.activity.RewardVodActivity.10

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10351a;

        {
            this.f10351a = this;
        }

        @Override // com.tianmu.biz.listener.d
        public native void onClick(View view, int i, com.tianmu.c.q.e.a aVar);
    };

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements RewardParentLayout.a {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10350a;

        public AnonymousClass1(RewardVodActivity rewardVodActivity) {
            this.f10350a = rewardVodActivity;
        }

        @Override // com.tianmu.biz.widget.RewardParentLayout.a
        public native void onInteract();
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$11, reason: invalid class name */
    public class AnonymousClass11 implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10352a;

        public AnonymousClass11(RewardVodActivity rewardVodActivity) {
            this.f10352a = rewardVodActivity;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$12, reason: invalid class name */
    public class AnonymousClass12 extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10353a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(RewardVodActivity rewardVodActivity, long j, long j2) {
            super(j, j2);
            this.f10353a = rewardVodActivity;
        }

        @Override // android.os.CountDownTimer
        public native void onFinish();

        @Override // android.os.CountDownTimer
        public native void onTick(long j);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$13, reason: invalid class name */
    public class AnonymousClass13 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10354a;

        public AnonymousClass13(RewardVodActivity rewardVodActivity) {
            this.f10354a = rewardVodActivity;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$2, reason: invalid class name */
    public class AnonymousClass2 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass2(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$3, reason: invalid class name */
    public class AnonymousClass3 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass3(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$4, reason: invalid class name */
    public class AnonymousClass4 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass4(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$5, reason: invalid class name */
    public class AnonymousClass5 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass5(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$6, reason: invalid class name */
    public class AnonymousClass6 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass6(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$7, reason: invalid class name */
    public class AnonymousClass7 extends com.tianmu.biz.listener.a {
        final RewardVodActivity d;

        public AnonymousClass7(RewardVodActivity rewardVodActivity) {
            this.d = rewardVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$8, reason: invalid class name */
    public class AnonymousClass8 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10355a;

        public AnonymousClass8(RewardVodActivity rewardVodActivity) {
            this.f10355a = rewardVodActivity;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* renamed from: com.tianmu.biz.activity.RewardVodActivity$9, reason: invalid class name */
    public class AnonymousClass9 extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final RewardVodActivity f10356a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(RewardVodActivity rewardVodActivity, long j, long j2) {
            super(j, j2);
            this.f10356a = rewardVodActivity;
        }

        @Override // android.os.CountDownTimer
        public native void onFinish();

        @Override // android.os.CountDownTimer
        public native void onTick(long j);
    }

    private native void A();

    private native void B();

    private native void C();

    /* JADX INFO: Access modifiers changed from: private */
    public native void D();

    private native void E();

    private native void F();

    private native void G();

    private native void H();

    private native void I();

    /* JADX INFO: Access modifiers changed from: private */
    public native void J();

    private native void K();

    private native void L();

    private native void M();

    private native void a(int i, int i2);

    private native void a(long j);

    private native void b(long j);

    private native void b(boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public native void c(int i);

    private native void c(View view);

    private native void r();

    /* JADX INFO: Access modifiers changed from: private */
    public native void s();

    public static native void start(Context context, String str, String str2, int i, boolean z, boolean z2, int i2);

    private native void t();

    private native void u();

    private native void v();

    private native void w();

    private native boolean x();

    private native void y();

    private native void z();

    public native void a(int i);

    public native void a(View view);

    public native void a(boolean z);

    public void b() {
    }

    public native void b(View view);

    public native void c();

    public native void cancelRewardCountDown();

    public void d() {
    }

    public native void e();

    public void f() {
    }

    public native void g();

    public native String h();

    public void i() {
    }

    public void initActionBar() {
    }

    public boolean isFullScreen() {
        return false;
    }

    public native void j();

    public boolean k() {
        return false;
    }

    public native void l();

    public void m() {
    }

    public native void n();

    public void o() {
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onPause();

    @Override // android.app.Activity
    public native void onResume();

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoCompletion(int i);

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoError();

    public native boolean onVideoInfoChanged(int i, int i2);

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoPause(int i);

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoPosition(int i, int i2);

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoPrepared(long j);

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoReplay();

    public native void onVideoResume(int i);

    public void onVideoSizeChanged(int i, int i2) {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public native void onVideoStart();

    @Override // com.tianmu.c.k.b
    public native void onViewExpose();

    public native void p();

    public native void q();

    public native void releaseExposeChecker();

    public native void startExposeChecker();

    private void b(int i) {
    }

    public void a() {
    }
}
