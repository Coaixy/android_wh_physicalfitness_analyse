package com.zjwh.android_wh_physicalfitness.mvi.tice;

import com.zjwh.android_wh_physicalfitness.adapter.DianaErrorReportAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityDianaErrorReportBinding;
import com.zjwh.android_wh_physicalfitness.entity.tice.DianaErrorReportResModel;
import com.zjwh.android_wh_physicalfitness.entity.tice.TrainRecordInfoListModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/tice/DianaErrorReportActivity$getDianaErrorReport$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/DianaErrorReportResModel;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDianaErrorReportActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DianaErrorReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/DianaErrorReportActivity$getDianaErrorReport$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1549#2:136\n1620#2,3:137\n*S KotlinDebug\n*F\n+ 1 DianaErrorReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/DianaErrorReportActivity$getDianaErrorReport$1\n*L\n84#1:136\n84#1:137,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DianaErrorReportActivity$getDianaErrorReport$1 implements HttpCallback<DianaErrorReportResModel> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ DianaErrorReportActivity this$0;

    public DianaErrorReportActivity$getDianaErrorReport$1(boolean z, DianaErrorReportActivity dianaErrorReportActivity) {
        this.$isRefresh = z;
        this.this$0 = dianaErrorReportActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityDianaErrorReportBinding binding;
        ActivityDianaErrorReportBinding binding2;
        HttpCallback.DefaultImpls.onFinished(this);
        if (this.$isRefresh) {
            binding2 = this.this$0.getBinding();
            binding2.refreshLayout.finishRefresh();
        } else {
            binding = this.this$0.getBinding();
            binding.refreshLayout.finishLoadMore();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable DianaErrorReportResModel result) {
        ActivityDianaErrorReportBinding binding;
        ActivityDianaErrorReportBinding binding2;
        ActivityDianaErrorReportBinding binding3;
        DianaErrorReportViewModel dianaErrorReportViewModel;
        DianaErrorReportViewModel dianaErrorReportViewModel2;
        DianaErrorReportAdapter dianaErrorReportAdapter;
        DianaErrorReportViewModel dianaErrorReportViewModel3;
        DianaErrorReportAdapter dianaErrorReportAdapter2;
        ActivityDianaErrorReportBinding binding4;
        ActivityDianaErrorReportBinding binding5;
        if (this.$isRefresh) {
            binding5 = this.this$0.getBinding();
            binding5.refreshLayout.finishRefresh();
        } else {
            binding = this.this$0.getBinding();
            binding.refreshLayout.finishLoadMore();
        }
        if (result != null) {
            DianaErrorReportActivity dianaErrorReportActivity = this.this$0;
            boolean z = this.$isRefresh;
            List<TrainRecordInfoListModel> recordInfoListModels = result.getRecordInfoListModels();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(recordInfoListModels, 10));
            for (TrainRecordInfoListModel trainRecordInfoListModel : recordInfoListModels) {
                trainRecordInfoListModel.setPhysicalName(result.getPhysicalName());
                arrayList.add(trainRecordInfoListModel);
            }
            if (!(!arrayList.isEmpty())) {
                if (z) {
                    binding3 = dianaErrorReportActivity.getBinding();
                    binding3.refreshLayout.finishRefreshWithNoMoreData();
                    return;
                } else {
                    binding2 = dianaErrorReportActivity.getBinding();
                    binding2.refreshLayout.finishLoadMoreWithNoMoreData();
                    return;
                }
            }
            int total = result.getTotal();
            dianaErrorReportViewModel = dianaErrorReportActivity.viewModel;
            int mCurrentPage = dianaErrorReportViewModel.getMCurrentPage();
            dianaErrorReportViewModel2 = dianaErrorReportActivity.viewModel;
            if (total <= mCurrentPage * dianaErrorReportViewModel2.getMPageSize()) {
                binding4 = dianaErrorReportActivity.getBinding();
                binding4.refreshLayout.finishLoadMoreWithNoMoreData();
            }
            if (z) {
                dianaErrorReportAdapter2 = dianaErrorReportActivity.mAdapter;
                dianaErrorReportAdapter2.setList(arrayList);
            } else {
                dianaErrorReportAdapter = dianaErrorReportActivity.mAdapter;
                dianaErrorReportAdapter.addData((Collection) arrayList);
                dianaErrorReportViewModel3 = dianaErrorReportActivity.viewModel;
                dianaErrorReportViewModel3.incrementPage();
            }
        }
    }
}
