package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamListBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/exam/ExamListActivity$getExamListData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamListActivity$getExamListData$1 implements HttpCallback<ExamListBean> {
    final /* synthetic */ ExamListActivity this$0;

    public ExamListActivity$getExamListData$1(ExamListActivity examListActivity) {
        this.this$0 = examListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ExamListAdapter adapter;
        ExamListAdapter adapter2;
        adapter = this.this$0.getAdapter();
        adapter2 = this.this$0.getAdapter();
        adapter.notifyItemRangeChanged(0, adapter2.getItemCount());
        if (message == null) {
            message = "";
        }
        ToastUtil.showSuccessToast(message, false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityExamListBinding binding;
        binding = this.this$0.getBinding();
        binding.smartRefresh.finishRefresh();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ExamListBean result) {
        ExamListAdapter adapter;
        if (result != null) {
            adapter = this.this$0.getAdapter();
            adapter.setData(result);
        }
    }
}
