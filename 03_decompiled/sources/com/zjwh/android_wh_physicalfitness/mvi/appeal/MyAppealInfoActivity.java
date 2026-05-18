package com.zjwh.android_wh_physicalfitness.mvi.appeal;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMyAppealInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.AppealInfoBean;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001'B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001d\u001a\u00020\u001eJ\n\u0010\u001f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0014J\u0012\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\b\u0010$\u001a\u00020\u001eH\u0014J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020#H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0013\u0010\nR\u001b\u0010\u0015\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0016\u0010\nR\u001b\u0010\u0018\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0019\u0010\nR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/appeal/MyAppealInfoActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMyAppealInfoBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/AppealInfoBean;", "mEtAppealInfo", "Landroid/widget/TextView;", "getMEtAppealInfo", "()Landroid/widget/TextView;", "mEtAppealInfo$delegate", "Lkotlin/Lazy;", "mLoadingEmptyLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "getMLoadingEmptyLayout", "()Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "mLoadingEmptyLayout$delegate", "mTvAppealPerson", "getMTvAppealPerson", "mTvAppealPerson$delegate", "mTvAppealResult", "getMTvAppealResult", "mTvAppealResult$delegate", "mTvAppealTime", "getMTvAppealTime", "mTvAppealTime$delegate", "rrid", "", "getData", "", "getStatusLayout", a.c, "initExtra", "bundle", "Landroid/os/Bundle;", "initView", "onSaveInstanceState", "outState", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyAppealInfoActivity extends BaseActivity<ActivityMyAppealInfoBinding> implements StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_RRID = "extra_rrid";

    @Nullable
    private AppealInfoBean bean;
    private int rrid;

    /* renamed from: mTvAppealResult$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvAppealResult = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$mTvAppealResult$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            ActivityMyAppealInfoBinding binding;
            binding = MyAppealInfoActivity.this.getBinding();
            TextView tvAppealResult = binding.tvAppealResult;
            Intrinsics.checkNotNullExpressionValue(tvAppealResult, "tvAppealResult");
            return tvAppealResult;
        }
    });

    /* renamed from: mTvAppealPerson$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvAppealPerson = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$mTvAppealPerson$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            ActivityMyAppealInfoBinding binding;
            binding = MyAppealInfoActivity.this.getBinding();
            TextView tvAppealPerson = binding.tvAppealPerson;
            Intrinsics.checkNotNullExpressionValue(tvAppealPerson, "tvAppealPerson");
            return tvAppealPerson;
        }
    });

    /* renamed from: mTvAppealTime$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvAppealTime = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$mTvAppealTime$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            ActivityMyAppealInfoBinding binding;
            binding = MyAppealInfoActivity.this.getBinding();
            TextView tvAppealTime = binding.tvAppealTime;
            Intrinsics.checkNotNullExpressionValue(tvAppealTime, "tvAppealTime");
            return tvAppealTime;
        }
    });

    /* renamed from: mEtAppealInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mEtAppealInfo = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$mEtAppealInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            ActivityMyAppealInfoBinding binding;
            binding = MyAppealInfoActivity.this.getBinding();
            TextView etAppealInfo = binding.etAppealInfo;
            Intrinsics.checkNotNullExpressionValue(etAppealInfo, "etAppealInfo");
            return etAppealInfo;
        }
    });

    /* renamed from: mLoadingEmptyLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mLoadingEmptyLayout = LazyKt.lazy(new Function0<StatusLayout>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$mLoadingEmptyLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final StatusLayout invoke() {
            ActivityMyAppealInfoBinding binding;
            binding = MyAppealInfoActivity.this.getBinding();
            StatusLayout loadingEmptyLayout = binding.loadingEmptyLayout;
            Intrinsics.checkNotNullExpressionValue(loadingEmptyLayout, "loadingEmptyLayout");
            return loadingEmptyLayout;
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/appeal/MyAppealInfoActivity$Companion;", "", "()V", "EXTRA_RRID", "", "start", "", "activity", "Landroid/app/Activity;", "rrid", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity, int rrid);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native TextView getMEtAppealInfo();

    private final native StatusLayout getMLoadingEmptyLayout();

    /* JADX INFO: Access modifiers changed from: private */
    public final native TextView getMTvAppealPerson();

    /* JADX INFO: Access modifiers changed from: private */
    public final native TextView getMTvAppealResult();

    /* JADX INFO: Access modifiers changed from: private */
    public final native TextView getMTvAppealTime();

    private final native void initExtra(Bundle bundle);

    @JvmStatic
    public static final native void start(@NotNull Activity activity, int i);

    public final native void getData();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);
}
