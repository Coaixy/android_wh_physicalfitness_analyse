package com.zjwh.android_wh_physicalfitness.mvi.ai.viewmode;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.ai.AISportEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011J\"\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/viewmode/AiReportServerViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "responseData", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;", "getResponseData", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;", "setResponseData", "(Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;)V", "convertData", "", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", Launcher.Method.DELETE_CALLBACK, "id", "", "successListener", "Lkotlin/Function0;", "requestRecordInfo", "Lkotlin/Function1;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiReportServerViewModel extends ViewModel {
    public AISportEntity responseData;

    public final void convertData(@NotNull AiSportRecordEntity data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setResponseData(new AISportEntity(data.getConsume(), data.getVideoPath(), String.valueOf(data.getAboutVideoUpId()), data.model(), data.getSportName(), data.getScore(), data.getTimeStamp(), String.valueOf(data.getSpeed()), data.getSportId(), data.getTimeConsume(), data.getType(), true, -1, ""));
    }

    public final void delete(long id, @NotNull final Function0<Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.deleteAISportScore(id, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.viewmode.AiReportServerViewModel$delete$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("删除失败" + message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                successListener.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final AISportEntity getResponseData() {
        AISportEntity aISportEntity = this.responseData;
        if (aISportEntity != null) {
            return aISportEntity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("responseData");
        return null;
    }

    public final void requestRecordInfo(long id, @NotNull final Function1<? super AISportEntity, Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAiUpLoadSportServiceData(id, new HttpCallback<AISportEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.viewmode.AiReportServerViewModel$requestRecordInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("信息获取失败");
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AISportEntity result) {
                if (result != null) {
                    AiReportServerViewModel aiReportServerViewModel = AiReportServerViewModel.this;
                    Function1<AISportEntity, Unit> function1 = successListener;
                    aiReportServerViewModel.setResponseData(result);
                    function1.invoke(aiReportServerViewModel.getResponseData());
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setResponseData(@NotNull AISportEntity aISportEntity) {
        Intrinsics.checkNotNullParameter(aISportEntity, "<set-?>");
        this.responseData = aISportEntity;
    }
}
