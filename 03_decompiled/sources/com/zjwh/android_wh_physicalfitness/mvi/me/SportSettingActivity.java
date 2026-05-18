package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.RequiresApi;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportSettingBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingContract;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0003J\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivitySportSettingBinding;", "()V", "isOpen", "", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingContract$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingContract$IPresenter;)V", "ButtonState", "", "ignoreBatteryOptimization", a.c, "initView", "isIgnoredBattery", "onResume", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSettingActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,165:1\n13309#2,2:166\n13374#2,3:168\n*S KotlinDebug\n*F\n+ 1 SportSettingActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingActivity\n*L\n53#1:166,2\n128#1:168,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportSettingActivity extends BaseActivity<ActivitySportSettingBinding> {
    private boolean isOpen;

    @Nullable
    private SportSettingContract.IPresenter mPresenter;

    private final native void ButtonState();

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(23)
    @SuppressLint({"BatteryLife"})
    public final native void ignoreBatteryOptimization();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(SportSettingActivity sportSettingActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$2(SportSettingActivity sportSettingActivity, View view);

    private final native boolean isIgnoredBattery();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void onResume$lambda$4(SportSettingActivity sportSettingActivity, String str);

    @Nullable
    public final SportSettingContract.IPresenter getMPresenter() {
        return this.mPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    public final void setMPresenter(@Nullable SportSettingContract.IPresenter iPresenter) {
        this.mPresenter = iPresenter;
    }
}
