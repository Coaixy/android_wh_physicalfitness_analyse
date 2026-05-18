package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamListBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.UploadAnswerBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u001a\u0010\u000e\u001a\u00020\f2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010J\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamListViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "examExpired", "Landroidx/lifecycle/MutableLiveData;", "", "getExamExpired", "()Landroidx/lifecycle/MutableLiveData;", "uploadAnswerStatus", "", "getUploadAnswerStatus", "cleanCache", "", "examId", "requestExamList", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean;", "uploadExamAnswer", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamListViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<String> uploadAnswerStatus = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Integer> examExpired = new MutableLiveData<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanCache(int examId) {
        SPUtils.removeParam(UserManager.getInstance().getUId() + "examUploadAnswer" + examId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestExamList$default(ExamListViewModel examListViewModel, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        examListViewModel.requestExamList(httpCallback);
    }

    @NotNull
    public final MutableLiveData<Integer> getExamExpired() {
        return this.examExpired;
    }

    @NotNull
    public final MutableLiveData<String> getUploadAnswerStatus() {
        return this.uploadAnswerStatus;
    }

    public final void requestExamList(@Nullable HttpCallback<ExamListBean> listener) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getExamPlanConfigList(listener), ViewModelKt.getViewModelScope(this));
    }

    public final void uploadExamAnswer(final int position, final int examId) {
        String obj = SPUtils.getParam(UserManager.getInstance().getUId() + "examUploadAnswer" + examId, "").toString();
        if (TextUtils.isEmpty(obj)) {
            return;
        }
        UploadAnswerBean uploadAnswerBean = (UploadAnswerBean) GsonUtil.getInstance().fromJson(obj, UploadAnswerBean.class);
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUpLoadExamAnswer(AppExtendKt.covertRequestBody((Map<?, ?>) MapsKt.hashMapOf(TuplesKt.to("examId", Integer.valueOf(uploadAnswerBean.getExamId())), TuplesKt.to("score", Integer.valueOf(uploadAnswerBean.getScore())), TuplesKt.to("examType", Integer.valueOf(uploadAnswerBean.getExamType())), TuplesKt.to("data", uploadAnswerBean.getData()))), new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamListViewModel$uploadExamAnswer$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (code != 22001) {
                    ToastUtil.showSuccessToast(message, false);
                } else {
                    ExamListViewModel.this.cleanCache(examId);
                    ExamListViewModel.this.getExamExpired().setValue(Integer.valueOf(position));
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                ExamListViewModel.this.getUploadAnswerStatus().setValue(result);
                ExamListViewModel.this.cleanCache(examId);
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
