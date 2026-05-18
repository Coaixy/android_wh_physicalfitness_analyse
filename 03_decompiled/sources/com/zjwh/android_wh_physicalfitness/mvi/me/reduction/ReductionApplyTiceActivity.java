package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.PhysicalTestProjectAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyTiceBinding;
import com.zjwh.android_wh_physicalfitness.entity.tice.UserGradeDetailsBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyTiceViewModel;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\"\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0002J>\u0010&\u001a\u00020\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00182\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00140.H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u00060"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityReductionApplyTiceBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "physicalId", "", "projectAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/PhysicalTestProjectAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyTiceViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyTiceViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "", "initView", "onActivityResult", "requestCode", "", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "satisfyCondition", "", "isToast", "setActionBtnStyle", "setupPhysicalTestProjects", "score", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/UserGradeDetailsBean;", "upImg", "adapterRealData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "storeImg", "", "upIndex", "complete", "Lkotlin/Function1;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionApplyTiceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 7 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,354:1\n13309#2,2:355\n13309#2:361\n13310#2:373\n325#3,4:357\n329#3,11:362\n340#3,2:374\n65#4,16:376\n93#4,3:392\n1549#5:395\n1620#5,3:396\n1549#5:399\n1620#5,3:400\n2624#5,3:407\n37#6,2:403\n470#7:405\n470#7:406\n*S KotlinDebug\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity\n*L\n63#1:355,2\n72#1:361\n72#1:373\n72#1:357,4\n72#1:362,11\n72#1:374,2\n138#1:376,16\n138#1:392,3\n200#1:395\n200#1:396,3\n218#1:399\n218#1:400,3\n264#1:407,3\n224#1:403,2\n248#1:405\n250#1:406\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceActivity extends BaseActivity<ActivityReductionApplyTiceBinding> implements StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private ReductionAdapter adapter;
    private long physicalId;
    private PhysicalTestProjectAdapter projectAdapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ReductionApplyTiceViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ReductionApplyTiceViewModel invoke();
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReductionApplyTiceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,354:1\n325#2,4:355\n329#2,11:360\n340#2,2:372\n13309#3:359\n13310#3:371\n*S KotlinDebug\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$Companion\n*L\n53#1:355,4\n53#1:360,11\n53#1:372,2\n53#1:359\n53#1:371\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ReductionApplyTiceViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean satisfyCondition(boolean isToast);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setActionBtnStyle();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setupPhysicalTestProjects(UserGradeDetailsBean score);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void upImg(List<ImageUploadItem> adapterRealData, String storeImg, int upIndex, Function1<? super String, Unit> complete);

    public static /* synthetic */ void upImg$default(ReductionApplyTiceActivity reductionApplyTiceActivity, List list, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        reductionApplyTiceActivity.upImg(list, str, i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void upImg$lambda$9(ReductionApplyTiceActivity reductionApplyTiceActivity, ImageUploadItem imageUploadItem);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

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
