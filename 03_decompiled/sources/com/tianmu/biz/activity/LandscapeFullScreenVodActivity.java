package com.tianmu.biz.activity;

import android.view.View;
import com.tianmu.biz.listener.a;
import com.tianmu.biz.widget.c;
import com.tianmu.biz.widget.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class LandscapeFullScreenVodActivity extends RewardVodActivity {
    private k X;
    private c Y;

    /* renamed from: com.tianmu.biz.activity.LandscapeFullScreenVodActivity$1, reason: invalid class name */
    public class AnonymousClass1 extends a {
        final LandscapeFullScreenVodActivity d;

        public AnonymousClass1(LandscapeFullScreenVodActivity landscapeFullScreenVodActivity) {
            this.d = landscapeFullScreenVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.LandscapeFullScreenVodActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final LandscapeFullScreenVodActivity f10348a;

        public AnonymousClass2(LandscapeFullScreenVodActivity landscapeFullScreenVodActivity) {
            this.f10348a = landscapeFullScreenVodActivity;
        }

        @Override // android.view.View.OnLongClickListener
        public native boolean onLongClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.LandscapeFullScreenVodActivity$3, reason: invalid class name */
    public class AnonymousClass3 extends a {
        final LandscapeFullScreenVodActivity d;

        public AnonymousClass3(LandscapeFullScreenVodActivity landscapeFullScreenVodActivity) {
            this.d = landscapeFullScreenVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.LandscapeFullScreenVodActivity$4, reason: invalid class name */
    public class AnonymousClass4 extends a {
        final LandscapeFullScreenVodActivity d;

        public AnonymousClass4(LandscapeFullScreenVodActivity landscapeFullScreenVodActivity) {
            this.d = landscapeFullScreenVodActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void a();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void b();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void f();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void initActionBar();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public boolean k() {
        return true;
    }

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void l();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void m();

    @Override // com.tianmu.biz.activity.RewardVodActivity
    public native void o();
}
