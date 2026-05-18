package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.AiTaskListActivityAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentAiTypeListBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiTaskItem;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiTaskParent;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiListTypeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.ai.SportClockActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\tH\u0002J\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiListTypeFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentAiTypeListBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/AiTaskListActivityAdapter;", "taskType", "", "initExtra", "", "initView", "loadData", "refreshStra", "setAdapterData", "isRefresh", "", "newData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskItem;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiListTypeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiListTypeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiListTypeFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,115:1\n13309#2,2:116\n*S KotlinDebug\n*F\n+ 1 AiListTypeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/AiListTypeFragment\n*L\n111#1:116,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiListTypeFragment extends BaseFragment<FragmentAiTypeListBinding> {

    @NotNull
    private static final String AI_TASK_TYPE = "ai_task_type";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int taskType = 1;

    @NotNull
    private final AiTaskListActivityAdapter adapter = new AiTaskListActivityAdapter(null, 1, null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiListTypeFragment$Companion;", "", "()V", "AI_TASK_TYPE", "", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/ai/AiListTypeFragment;", "taskType", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AiListTypeFragment newInstance(int taskType) {
            Bundle bundle = new Bundle();
            bundle.putInt(AiListTypeFragment.AI_TASK_TYPE, taskType);
            AiListTypeFragment aiListTypeFragment = new AiListTypeFragment();
            aiListTypeFragment.setArguments(bundle);
            return aiListTypeFragment;
        }

        private Companion() {
        }
    }

    private final void initExtra() {
        if (getArguments() == null) {
            ToastUtil.INSTANCE.showToast(getString(R.string.get_extra_fail));
        } else {
            this.taskType = requireArguments().getInt(AI_TASK_TYPE, 1);
            refreshStra();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(AiListTypeFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        SportClockActivity.Companion companion = SportClockActivity.INSTANCE;
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        companion.start(requireContext, this$0.adapter.getData().get(i).getId());
    }

    private final void refreshStra() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        final Function1<Boolean, Job> function1 = new Function1<Boolean, Job>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiListTypeFragment$refreshStra$request$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Job invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            @NotNull
            public final Job invoke(final boolean z) {
                int i;
                CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                int i2 = Ref.IntRef.this.element;
                i = this.taskType;
                final Ref.IntRef intRef2 = Ref.IntRef.this;
                final AiListTypeFragment aiListTypeFragment = this;
                return FlowKt.launchIn(commonApiManager.getAiTaskList(i2, i, new HttpCallback<AiTaskParent>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiListTypeFragment$refreshStra$request$1.1
                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onError(int code, @Nullable String message, @Nullable String data) {
                        FragmentAiTypeListBinding binding;
                        FragmentAiTypeListBinding binding2;
                        binding = aiListTypeFragment.getBinding();
                        binding.sl.finishRefresh();
                        binding2 = aiListTypeFragment.getBinding();
                        binding2.sl.finishLoadMore();
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onFinished() {
                        HttpCallback.DefaultImpls.onFinished(this);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onSuccess(@Nullable AiTaskParent result) {
                        FragmentAiTypeListBinding binding;
                        FragmentAiTypeListBinding binding2;
                        Ref.IntRef.this.element++;
                        binding = aiListTypeFragment.getBinding();
                        binding.sl.finishRefresh();
                        binding2 = aiListTypeFragment.getBinding();
                        binding2.sl.finishLoadMore();
                        if (result != null) {
                            aiListTypeFragment.setAdapterData(z, result.getList());
                        }
                    }
                }), LifecycleOwnerKt.getLifecycleScope(this));
            }
        };
        getBinding().sl.setOnRefreshListener(new OnRefreshListener() { // from class: o0OO00o0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                AiListTypeFragment.refreshStra$lambda$1(Ref.IntRef.this, function1, refreshLayout);
            }
        });
        getBinding().sl.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: o0OO0
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                AiListTypeFragment.refreshStra$lambda$2(Function1.this, refreshLayout);
            }
        });
        function1.invoke(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshStra$lambda$1(Ref.IntRef page, Function1 request, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(it, "it");
        page.element = 1;
        request.invoke(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshStra$lambda$2(Function1 request, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(it, "it");
        request.invoke(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdapterData(boolean isRefresh, List<AiTaskItem> newData) {
        if (isRefresh) {
            this.adapter.setNewInstance(newData);
        } else {
            this.adapter.addData((Collection) newData);
        }
        getBinding().recyclerView.setVisibility(((Number) AppExtendKt.go(TuplesKt.to(0, 8), !this.adapter.getData().isEmpty())).intValue());
        ImageView emptyView1 = getBinding().emptyView1;
        Intrinsics.checkNotNullExpressionValue(emptyView1, "emptyView1");
        TextView emptyView2 = getBinding().emptyView2;
        Intrinsics.checkNotNullExpressionValue(emptyView2, "emptyView2");
        View[] viewArr = {emptyView1, emptyView2};
        for (int i = 0; i < 2; i++) {
            viewArr[i].setVisibility(((Number) AppExtendKt.go(TuplesKt.to(0, 8), this.adapter.getData().isEmpty())).intValue());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        initExtra();
        getBinding().recyclerView.setAdapter(this.adapter);
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: o0OO00OO
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AiListTypeFragment.initView$lambda$0(AiListTypeFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }
}
