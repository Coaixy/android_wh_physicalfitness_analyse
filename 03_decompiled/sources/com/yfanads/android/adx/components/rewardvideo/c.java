package com.yfanads.android.adx.components.rewardvideo;

import android.os.CountDownTimer;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f12469a;
    public final /* synthetic */ AdxRewardVideoActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AdxRewardVideoActivity adxRewardVideoActivity, long j, int[] iArr) {
        super(j, 1000L);
        this.b = adxRewardVideoActivity;
        this.f12469a = iArr;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        if (this.f12469a[0] != 0) {
            AdxRewardVideoActivity adxRewardVideoActivity = this.b;
            adxRewardVideoActivity.r = false;
            adxRewardVideoActivity.p = true;
            adxRewardVideoActivity.d();
            adxRewardVideoActivity.i();
            adxRewardVideoActivity.e();
            adxRewardVideoActivity.b.a();
            adxRewardVideoActivity.h = 0;
            adxRewardVideoActivity.g = 0;
            adxRewardVideoActivity.c();
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer completeExperience onFinish");
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.f12469a[0] = (int) (j / 1000);
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer onTick time=" + Arrays.toString(this.f12469a));
        if (this.f12469a[0] == 0) {
            AdxRewardVideoActivity adxRewardVideoActivity = this.b;
            adxRewardVideoActivity.r = false;
            adxRewardVideoActivity.p = true;
            adxRewardVideoActivity.d();
            adxRewardVideoActivity.i();
            adxRewardVideoActivity.e();
            adxRewardVideoActivity.b.a();
            adxRewardVideoActivity.h = 0;
            adxRewardVideoActivity.g = 0;
            adxRewardVideoActivity.c();
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer completeExperience " + Arrays.toString(this.f12469a));
        }
    }
}
