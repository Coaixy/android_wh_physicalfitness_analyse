package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityFeedbackBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackContract;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityFeedbackBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackContract$IView;", "()V", "presenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackContract$IPresenter;", a.c, "", "initView", "onDestroy", "showMessage", "message", "", "showSuccessView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,132:1\n256#2,2:133\n256#2,2:135\n*S KotlinDebug\n*F\n+ 1 FeedbackActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackActivity\n*L\n75#1:133,2\n76#1:135,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FeedbackActivity extends BaseActivity<ActivityFeedbackBinding> implements FeedbackContract.IView {
    private FeedbackContract.IPresenter presenter;

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$0(FeedbackActivity feedbackActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showSuccessView$lambda$1(FeedbackActivity feedbackActivity, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackContract.IView
    public native void showMessage(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackContract.IView
    public native void showSuccessView();
}
