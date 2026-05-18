package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionCommitRecordListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordListBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\bH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0014J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionCommitRecordListActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityReductionCommitRecordListBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionCommitRecordListAdapter;", "refreshAction", "Lkotlin/Function0;", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionCommitRecordListViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/ReductionCommitRecordListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", a.c, "initView", "isRvEmpty", "onResume", "refreshData", "refreshStatus", "setRefreshListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionCommitRecordListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionCommitRecordListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionCommitRecordListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1855#2,2:108\n*S KotlinDebug\n*F\n+ 1 ReductionCommitRecordListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionCommitRecordListActivity\n*L\n106#1:108,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordListActivity extends BaseActivity<ActivityReductionCommitRecordListBinding> {
    private Function0<Unit> refreshAction;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ReductionCommitRecordListViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordListActivity$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ReductionCommitRecordListViewModel invoke();
    });

    @NotNull
    private final ReductionCommitRecordListAdapter adapter = new ReductionCommitRecordListAdapter(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: Access modifiers changed from: private */
    public final native ReductionCommitRecordListViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(ReductionCommitRecordListActivity reductionCommitRecordListActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void isRvEmpty();

    private final native void refreshData();

    private final native void refreshStatus();

    private final native void setRefreshListener();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setRefreshListener$lambda$1(Ref.IntRef intRef, ReductionCommitRecordListActivity reductionCommitRecordListActivity, Function1 function1, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setRefreshListener$lambda$2(ReductionCommitRecordListActivity reductionCommitRecordListActivity, Ref.IntRef intRef, Function1 function1, RefreshLayout refreshLayout);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
