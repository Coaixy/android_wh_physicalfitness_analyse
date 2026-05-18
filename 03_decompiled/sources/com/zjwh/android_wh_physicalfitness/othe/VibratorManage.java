package com.zjwh.android_wh_physicalfitness.othe;

import android.content.Context;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mContext", "mVibrator", "Landroid/os/Vibrator;", "mVibratorRunnable", "Ljava/lang/Runnable;", "pattern", "", "vibratorHandler", "Landroid/os/Handler;", "onDestroy", "", "vibratorPhone", "repeat", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VibratorManage {

    @NotNull
    private final Context mContext;

    @Nullable
    private Vibrator mVibrator;

    @Nullable
    private Runnable mVibratorRunnable;

    @NotNull
    private final long[] pattern;

    @Nullable
    private Handler vibratorHandler;

    public VibratorManage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        this.vibratorHandler = new Handler();
        this.pattern = new long[]{100, 400};
        Object systemService = context.getApplicationContext().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.mVibrator = (Vibrator) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vibratorPhone$lambda$0(VibratorManage this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Vibrator vibrator = this$0.mVibrator;
        if (vibrator != null) {
            Intrinsics.checkNotNull(vibrator);
            vibrator.cancel();
        }
    }

    public final void onDestroy() {
        Handler handler = this.vibratorHandler;
        if (handler != null && this.mVibratorRunnable != null) {
            Intrinsics.checkNotNull(handler);
            Runnable runnable = this.mVibratorRunnable;
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
            this.vibratorHandler = null;
            this.mVibratorRunnable = null;
        }
        Vibrator vibrator = this.mVibrator;
        if (vibrator != null) {
            Intrinsics.checkNotNull(vibrator);
            if (vibrator.hasVibrator()) {
                Vibrator vibrator2 = this.mVibrator;
                Intrinsics.checkNotNull(vibrator2);
                vibrator2.cancel();
                this.mVibrator = null;
            }
        }
    }

    public final void vibratorPhone(int repeat) {
        if (this.mVibrator == null) {
            Object systemService = this.mContext.getApplicationContext().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            this.mVibrator = (Vibrator) systemService;
        }
        Vibrator vibrator = this.mVibrator;
        if (vibrator != null) {
            Intrinsics.checkNotNull(vibrator);
            if (vibrator.hasVibrator()) {
                Vibrator vibrator2 = this.mVibrator;
                Intrinsics.checkNotNull(vibrator2);
                vibrator2.cancel();
            }
            Vibrator vibrator3 = this.mVibrator;
            if (vibrator3 != null) {
                vibrator3.vibrate(VibrationEffect.createOneShot(30L, 100));
            }
            this.mVibratorRunnable = new Runnable() { // from class: s01
                @Override // java.lang.Runnable
                public final void run() {
                    VibratorManage.vibratorPhone$lambda$0(VibratorManage.this);
                }
            };
            Handler handler = this.vibratorHandler;
            if (handler == null) {
                Vibrator vibrator4 = this.mVibrator;
                Intrinsics.checkNotNull(vibrator4);
                vibrator4.cancel();
            } else {
                Intrinsics.checkNotNull(handler);
                Runnable runnable = this.mVibratorRunnable;
                Intrinsics.checkNotNull(runnable);
                handler.postDelayed(runnable, repeat * 500);
            }
        }
    }
}
