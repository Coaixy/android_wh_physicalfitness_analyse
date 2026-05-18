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
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionApplyViewModel;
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

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\"\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0002J>\u0010 \u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\u00142\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00100(H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityReductionApplyBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionApplyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "", "initView", "onActivityResult", "requestCode", "", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "refreshData", "satisfyCondition", "", "isToast", "setActionBtnStyle", "upImg", "adapterRealData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "storeImg", "", "upIndex", "complete", "Lkotlin/Function1;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionApplyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,307:1\n13309#2,2:308\n13309#2:333\n13310#2:345\n65#3,16:310\n93#3,3:326\n325#4,4:329\n329#4,11:334\n340#4,2:346\n1549#5:348\n1620#5,3:349\n1549#5:352\n1620#5,3:353\n2624#5,3:358\n37#6,2:356\n*S KotlinDebug\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity\n*L\n51#1:308,2\n83#1:333\n83#1:345\n74#1:310,16\n74#1:326,3\n83#1:329,4\n83#1:334,11\n83#1:346,2\n97#1:348\n97#1:349,3\n115#1:352\n115#1:353,3\n163#1:358,3\n121#1:356,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyActivity extends BaseActivity<ActivityReductionApplyBinding> implements StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private ReductionAdapter adapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ReductionApplyViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ReductionApplyViewModel invoke();
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReductionApplyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n325#2,4:308\n329#2,11:313\n340#2,2:325\n13309#3:312\n13310#3:324\n*S KotlinDebug\n*F\n+ 1 ReductionApplyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyActivity$Companion\n*L\n41#1:308,4\n41#1:313,11\n41#1:325,2\n41#1:312\n41#1:324\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ReductionApplyViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void refreshData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean satisfyCondition(boolean isToast);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setActionBtnStyle();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void upImg(List<ImageUploadItem> adapterRealData, String storeImg, int upIndex, Function1<? super String, Unit> complete);

    public static /* synthetic */ void upImg$default(ReductionApplyActivity reductionApplyActivity, List list, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        reductionApplyActivity.upImg(list, str, i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void upImg$lambda$9(ReductionApplyActivity reductionApplyActivity, ImageUploadItem imageUploadItem);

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
