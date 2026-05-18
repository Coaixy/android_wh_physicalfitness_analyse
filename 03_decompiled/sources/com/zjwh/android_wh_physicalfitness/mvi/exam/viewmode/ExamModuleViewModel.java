package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamModuleViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "data", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;", "getData", "()Landroidx/lifecycle/MutableLiveData;", "examId", "", "getExamId", "()Ljava/lang/String;", "setExamId", "(Ljava/lang/String;)V", "examModule", "getExamModule", "()Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;", "setExamModule", "(Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;)V", "syncFormalTime", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "getSyncFormalTime", "syncSimulateTime", "getSyncSimulateTime", "requestData", "", "syncTimestamp", bm.e, "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamModuleViewModel$ExamModule;", br.f.s, "ExamModule", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamModuleViewModel extends ViewModel {

    @Nullable
    private ExamModuleBean examModule;

    @NotNull
    private final MutableLiveData<ExamModuleBean> data = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<HttpCallback<Long>> syncSimulateTime = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<HttpCallback<Long>> syncFormalTime = new MutableLiveData<>();

    @NotNull
    private String examId = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamModuleViewModel$ExamModule;", "", "(Ljava/lang/String;I)V", "Simulate", "Formal", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ExamModule {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExamModule[] $VALUES;
        public static final ExamModule Simulate = new ExamModule("Simulate", 0);
        public static final ExamModule Formal = new ExamModule("Formal", 1);

        private static final /* synthetic */ ExamModule[] $values() {
            return new ExamModule[]{Simulate, Formal};
        }

        static {
            ExamModule[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ExamModule(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ExamModule> getEntries() {
            return $ENTRIES;
        }

        public static ExamModule valueOf(String str) {
            return (ExamModule) Enum.valueOf(ExamModule.class, str);
        }

        public static ExamModule[] values() {
            return (ExamModule[]) $VALUES.clone();
        }
    }

    @NotNull
    public final MutableLiveData<ExamModuleBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getExamId() {
        return this.examId;
    }

    @Nullable
    public final ExamModuleBean getExamModule() {
        return this.examModule;
    }

    @NotNull
    public final MutableLiveData<HttpCallback<Long>> getSyncFormalTime() {
        return this.syncFormalTime;
    }

    @NotNull
    public final MutableLiveData<HttpCallback<Long>> getSyncSimulateTime() {
        return this.syncSimulateTime;
    }

    public final void requestData() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getExamPlanConfigTime(this.examId, new HttpCallback<ExamModuleBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamModuleViewModel$requestData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ExamModuleBean result) {
                if (result != null) {
                    ExamModuleViewModel.this.setExamModule(result);
                }
                ExamModuleViewModel.this.getData().setValue(ExamModuleViewModel.this.getExamModule());
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setExamId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.examId = str;
    }

    public final void setExamModule(@Nullable ExamModuleBean examModuleBean) {
        this.examModule = examModuleBean;
    }

    public final void syncTimestamp(@NotNull ExamModule module, @NotNull HttpCallback<Long> listener) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(listener, "listener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(listener), ViewModelKt.getViewModelScope(this));
    }
}
