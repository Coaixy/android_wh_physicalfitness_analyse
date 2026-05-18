package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamReadySimulateHistoryBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aJ\u0014\u0010\u001d\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamReadyViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "examId", "", "getExamId", "()I", "setExamId", "(I)V", "formalDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "getFormalDetail", "()Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "setFormalDetail", "(Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;)V", "simulateDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "getSimulateDetail", "()Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "setSimulateDetail", "(Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;)V", "isFormalExam", "", "requestExamSimulateHistoryList", "", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamReadySimulateHistoryBean;", "syncTimestamp", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamReadyViewModel extends ViewModel {
    private int examId;

    @Nullable
    private ExamModuleBean.RealExam formalDetail;

    @Nullable
    private ExamModuleBean.MockExam simulateDetail;

    public final int getExamId() {
        return this.examId;
    }

    @Nullable
    public final ExamModuleBean.RealExam getFormalDetail() {
        return this.formalDetail;
    }

    @Nullable
    public final ExamModuleBean.MockExam getSimulateDetail() {
        return this.simulateDetail;
    }

    public final boolean isFormalExam() {
        return this.formalDetail != null;
    }

    public final void requestExamSimulateHistoryList(@NotNull HttpCallback<List<ExamReadySimulateHistoryBean>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getExamMockRecordList(this.examId, listener), ViewModelKt.getViewModelScope(this));
    }

    public final void setExamId(int i) {
        this.examId = i;
    }

    public final void setFormalDetail(@Nullable ExamModuleBean.RealExam realExam) {
        this.formalDetail = realExam;
    }

    public final void setSimulateDetail(@Nullable ExamModuleBean.MockExam mockExam) {
        this.simulateDetail = mockExam;
    }

    public final void syncTimestamp(@NotNull HttpCallback<Long> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(listener), ViewModelKt.getViewModelScope(this));
    }
}
