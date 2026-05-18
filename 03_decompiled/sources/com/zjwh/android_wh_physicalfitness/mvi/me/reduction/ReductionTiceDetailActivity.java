package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.content.Context;
import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailTiceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionTiceDetailViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionTiceDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityReductionDetailTiceBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "getAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionTiceDetailViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionTiceDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "alreadyDrawStatus", "", "binding", "backTime", "", "btnActionWithDraw", a.c, "initView", "refreshLayout", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionTiceDetailActivity extends BaseActivity<ActivityReductionDetailTiceBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentKeyId = "intentKeyId";

    @NotNull
    private static final String intentKeyName = "intentKeyName";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ReductionTiceDetailViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionTiceDetailActivity$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ReductionTiceDetailViewModel invoke();
    });

    @NotNull
    private final ReductionAdapter adapter = new ReductionAdapter(null, true, null, null, 13, null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionTiceDetailActivity$Companion;", "", "()V", ReductionTiceDetailActivity.intentKeyId, "", ReductionTiceDetailActivity.intentKeyName, "start", "", "context", "Landroid/content/Context;", "id", "", "name", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReductionTiceDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionTiceDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionTiceDetailActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,177:1\n325#2,4:178\n329#2,11:183\n340#2,2:195\n13309#3:182\n13310#3:194\n*S KotlinDebug\n*F\n+ 1 ReductionTiceDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionTiceDetailActivity$Companion\n*L\n25#1:178,4\n25#1:183,11\n25#1:195,2\n25#1:182\n25#1:194\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, long id, @NotNull String name);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void alreadyDrawStatus(ActivityReductionDetailTiceBinding binding, long backTime);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void btnActionWithDraw(ActivityReductionDetailTiceBinding binding);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void btnActionWithDraw$lambda$0(ReductionTiceDetailActivity reductionTiceDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native ReductionTiceDetailViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void refreshLayout();

    @NotNull
    public final ReductionAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
