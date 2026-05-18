package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding;
import com.zjwh.android_wh_physicalfitness.entity.MachineListBean;
import com.zjwh.android_wh_physicalfitness.entity.MachineListEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentAiRecorderListBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SportMachineAdapter;", "getAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/SportMachineAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiMachineViewModel;", "viewModel$delegate", "getRecordList", "", "initListener", "initView", "lazyData", "loadData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiMachineFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiMachineFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n106#2,15:94\n325#3,4:109\n329#3,11:114\n340#3,2:126\n13309#4:113\n13310#4:125\n*S KotlinDebug\n*F\n+ 1 AiMachineFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/AiMachineFragment\n*L\n30#1:94,15\n59#1:109,4\n59#1:114,11\n59#1:126,2\n59#1:113\n59#1:125\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineFragment extends BaseFragment<FragmentAiRecorderListBinding> {

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public AiMachineFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function02 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(AiMachineViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(Lazy.this);
                return m12viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function03 = Function0.this;
                if (function03 != null && (creationExtras = (CreationExtras) function03.invoke()) != null) {
                    return creationExtras;
                }
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.adapter = LazyKt.lazy(new Function0<SportMachineAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$adapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SportMachineAdapter invoke() {
                return new SportMachineAdapter();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportMachineAdapter getAdapter() {
        return (SportMachineAdapter) this.adapter.getValue();
    }

    private final void getRecordList() {
        FlowKt.launchIn(getViewModel().getRecordList(new HttpCallback<MachineListBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$getRecordList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                FragmentAiRecorderListBinding binding;
                FragmentAiRecorderListBinding binding2;
                binding = AiMachineFragment.this.getBinding();
                binding.smartRefresh.finishRefresh();
                binding2 = AiMachineFragment.this.getBinding();
                binding2.smartRefresh.finishLoadMore();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
            
                if (r2.smartRefresh.setNoMoreData(!r6.getHasNextPage()) == null) goto L12;
             */
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onSuccess(@org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.MachineListBean r6) {
                /*
                    r5 = this;
                    r0 = 1
                    r1 = 0
                    if (r6 == 0) goto L3a
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r2 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    java.util.List r3 = r6.getRecordInfoListModels()
                    if (r3 == 0) goto L29
                    com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel r4 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getViewModel(r2)
                    int r4 = r4.getPageNum()
                    if (r4 != r0) goto L20
                    com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter r4 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getAdapter(r2)
                    java.util.Collection r3 = (java.util.Collection) r3
                    r4.setList(r3)
                    goto L29
                L20:
                    com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter r4 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getAdapter(r2)
                    java.util.Collection r3 = (java.util.Collection) r3
                    r4.addData(r3)
                L29:
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r2 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r2)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = r2.smartRefresh
                    boolean r6 = r6.getHasNextPage()
                    r6 = r6 ^ r0
                    com.scwang.smart.refresh.layout.api.RefreshLayout r6 = r2.setNoMoreData(r6)
                    if (r6 != 0) goto L45
                L3a:
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r6)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.smartRefresh
                    r6.setNoMoreData(r1)
                L45:
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r6)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.smartRefresh
                    r6.finishRefresh()
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r6)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = r6.smartRefresh
                    r6.finishLoadMore()
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r6 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r6)
                    android.widget.ImageView r6 = r6.vEmptyIcon
                    java.lang.String r2 = "vEmptyIcon"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r2 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentAiRecorderListBinding r2 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getBinding(r2)
                    android.widget.TextView r2 = r2.vEmptyDes
                    java.lang.String r3 = "vEmptyDes"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                    r3 = 2
                    android.view.View[] r3 = new android.view.View[r3]
                    r3[r1] = r6
                    r3[r0] = r2
                    java.util.ArrayList r6 = kotlin.collections.CollectionsKt.arrayListOf(r3)
                    com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.this
                    java.util.Iterator r6 = r6.iterator()
                L86:
                    boolean r2 = r6.hasNext()
                    if (r2 == 0) goto Lba
                    java.lang.Object r2 = r6.next()
                    android.view.View r2 = (android.view.View) r2
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
                    r4 = 8
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
                    com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter r4 = com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment.access$getAdapter(r0)
                    java.util.List r4 = r4.getData()
                    boolean r4 = r4.isEmpty()
                    java.lang.Object r3 = com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.go(r3, r4)
                    java.lang.Number r3 = (java.lang.Number) r3
                    int r3 = r3.intValue()
                    r2.setVisibility(r3)
                    goto L86
                Lba:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.AiMachineFragment$getRecordList$1.onSuccess(com.zjwh.android_wh_physicalfitness.entity.MachineListBean):void");
            }
        }), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiMachineViewModel getViewModel() {
        return (AiMachineViewModel) this.viewModel.getValue();
    }

    private final void initListener() {
        getRecordList();
        getBinding().smartRefresh.setOnRefreshListener(new OnRefreshListener() { // from class: o0OO0o
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                AiMachineFragment.initListener$lambda$0(AiMachineFragment.this, refreshLayout);
            }
        });
        getBinding().smartRefresh.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: o0OO0oO0
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                AiMachineFragment.initListener$lambda$1(AiMachineFragment.this, refreshLayout);
            }
        });
        getAdapter().setOnItemClickListener(new OnItemClickListener() { // from class: o0OO
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AiMachineFragment.initListener$lambda$2(AiMachineFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$0(AiMachineFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.getViewModel().setPageNum(0);
        this$0.getRecordList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$1(AiMachineFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.getRecordList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(AiMachineFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        MachineListEntity machineListEntity = this$0.getAdapter().getData().get(i);
        if (machineListEntity.getAbnormal() == 1 || machineListEntity.getStatus() == 1) {
            return;
        }
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        Pair[] pairArr = {TuplesKt.to("sportId", Long.valueOf(machineListEntity.getId()))};
        Intent intent = new Intent(requireContext, (Class<?>) AiMachineDetailActivity.class);
        Pair pair = pairArr[0];
        Object second = pair.getSecond();
        if (second instanceof String) {
            String str = (String) pair.getFirst();
            Object second2 = pair.getSecond();
            Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type kotlin.String");
            intent.putExtra(str, (String) second2);
        } else if (second instanceof Integer) {
            String str2 = (String) pair.getFirst();
            Object second3 = pair.getSecond();
            Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type kotlin.Int");
            intent.putExtra(str2, ((Integer) second3).intValue());
        } else if (second instanceof Long) {
            String str3 = (String) pair.getFirst();
            Object second4 = pair.getSecond();
            Intrinsics.checkNotNull(second4, "null cannot be cast to non-null type kotlin.Long");
            intent.putExtra(str3, ((Long) second4).longValue());
        } else if (second instanceof Float) {
            String str4 = (String) pair.getFirst();
            Object second5 = pair.getSecond();
            Intrinsics.checkNotNull(second5, "null cannot be cast to non-null type kotlin.Float");
            intent.putExtra(str4, ((Float) second5).floatValue());
        } else if (second instanceof Double) {
            String str5 = (String) pair.getFirst();
            Object second6 = pair.getSecond();
            Intrinsics.checkNotNull(second6, "null cannot be cast to non-null type kotlin.Double");
            intent.putExtra(str5, ((Double) second6).doubleValue());
        } else if (second instanceof Serializable) {
            String str6 = (String) pair.getFirst();
            Object second7 = pair.getSecond();
            Intrinsics.checkNotNull(second7, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra(str6, (Serializable) second7);
        }
        requireContext.startActivity(intent);
    }

    private final void lazyData() {
        getBinding().rvSportRecord.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().rvSportRecord.setAdapter(getAdapter());
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        lazyData();
        initListener();
    }
}
