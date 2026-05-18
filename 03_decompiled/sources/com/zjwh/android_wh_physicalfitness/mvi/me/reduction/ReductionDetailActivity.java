package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.content.Context;
import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionDetailViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0014J\b\u0010\u0011\u001a\u00020\u000bH\u0014J&\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityReductionDetailBinding;", "()V", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionDetailViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "alreadyDrawStatus", "", "binding", "backTime", "", "btnActionWithDraw", a.c, "initView", "progressStatus", "teacherName", "status", "", "", "refreshLayout", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n13374#2,2:248\n13376#2:252\n13374#2,3:253\n13374#2,3:256\n172#3,2:250\n172#3,2:259\n*S KotlinDebug\n*F\n+ 1 ReductionDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity\n*L\n195#1:248,2\n195#1:252\n206#1:253,3\n221#1:256,3\n197#1:250,2\n236#1:259,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionDetailActivity extends BaseActivity<ActivityReductionDetailBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentKeyId = "intentKeyId";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ReductionDetailViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionDetailActivity$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ReductionDetailViewModel invoke();
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity$Companion;", "", "()V", ReductionDetailActivity.intentKeyId, "", "start", "", "context", "Landroid/content/Context;", "id", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReductionDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,247:1\n325#2,4:248\n329#2,11:253\n340#2,2:265\n13309#3:252\n13310#3:264\n*S KotlinDebug\n*F\n+ 1 ReductionDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionDetailActivity$Companion\n*L\n26#1:248,4\n26#1:253,11\n26#1:265,2\n26#1:252\n26#1:264\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, long id);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void alreadyDrawStatus(ActivityReductionDetailBinding binding, String backTime);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void btnActionWithDraw(ActivityReductionDetailBinding binding);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void btnActionWithDraw$lambda$0(ReductionDetailActivity reductionDetailActivity, ActivityReductionDetailBinding activityReductionDetailBinding, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native ReductionDetailViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void progressStatus(ActivityReductionDetailBinding binding, String teacherName, List<Boolean> status);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void refreshLayout(ActivityReductionDetailBinding binding);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }
}
