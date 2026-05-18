package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.RandomConfigBean;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mView", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyIView;", "getPolicy", "", "runMode", "", "operateType", "isStartSport", "", "setRunPolicyIView", "view", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPolicyViewModel extends ViewModel {
    public static final int OPERATE_TYPE_RUN = 0;
    public static final int OPERATE_TYPE_SEMESTER = 1;

    @Nullable
    private RunPolicyIView mView;

    public static /* synthetic */ void getPolicy$default(RunPolicyViewModel runPolicyViewModel, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        runPolicyViewModel.getPolicy(i, i2, z);
    }

    public final void getPolicy(final int runMode, final int operateType, final boolean isStartSport) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("runMode", runMode);
        RunRuleModel exerciseRunRuleModel = runMode == 5 ? CacheDataUtils.getExerciseRunRuleModel() : CacheDataUtils.getRunRuleModel();
        jSONObject.put("ruleUpdateTime", exerciseRunRuleModel != null ? exerciseRunRuleModel.getUpdateTime() : 0L);
        final GeoFenceBean geoFence = CacheDataUtils.getGeoFence();
        jSONObject.put("geoFenceUpdateTime", geoFence != null ? geoFence.getUpdateTime() : 0L);
        Object param = SPUtils.getParam(SpKey.SP_KEY_RUN_UNID, -1);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) param).intValue();
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null && intValue == -1) {
            intValue = userInfo.getUnid();
        }
        if (runMode == 5) {
            intValue = userInfo.getUnid();
        }
        jSONObject.put("selectUnid", intValue);
        jSONObject.put("operateType", operateType);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getRunPolicy(runMode, jSONObject2, new HttpCallback<RandomConfigBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel$getPolicy$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                RunPolicyIView runPolicyIView;
                runPolicyIView = this.mView;
                if (runPolicyIView != null) {
                    if (message == null) {
                        message = "数据获取异常，请重试！";
                    }
                    runPolicyIView.onPolicyFailed(message, operateType);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                RunPolicyIView runPolicyIView;
                runPolicyIView = this.mView;
                if (runPolicyIView != null) {
                    runPolicyIView.onPolicyFinish();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RandomConfigBean result) {
                RunPolicyIView runPolicyIView;
                RunPolicyIView runPolicyIView2;
                int i = runMode;
                GeoFenceBean geoFenceBean = geoFence;
                boolean z = isStartSport;
                RunPolicyViewModel runPolicyViewModel = this;
                int i2 = operateType;
                if (result == null) {
                    runPolicyIView = runPolicyViewModel.mView;
                    if (runPolicyIView != null) {
                        runPolicyIView.onPolicyFailed("数据获取异常，请重试！", i2);
                        return;
                    }
                    return;
                }
                RunRuleModel runRuleModel = result.getRunRuleModel();
                GeoFenceBean geoFence2 = result.getGeoFence();
                if (runRuleModel == null) {
                    runRuleModel = CacheDataUtils.getRunRuleModel();
                } else if (i == 5) {
                    CacheDataUtils.setExerciseRunRuleModel(runRuleModel);
                } else {
                    CacheDataUtils.setRunRuleModel(runRuleModel);
                }
                AppExtendKt.log("获得地理围栏" + geoFence2);
                AppExtendKt.log("缓存地理围栏" + CacheDataUtils.getGeoFence());
                if (geoFence2 != null) {
                    SPUtils.removeParam(GeoFenceBean.SP_GEO_FENCE);
                    CacheDataUtils.setGeoFencesBean(geoFence2);
                } else {
                    if ((geoFenceBean != null ? geoFenceBean.getUpdateTime() : 0L) <= 0 && !z) {
                        SPUtils.removeParam(GeoFenceBean.SP_GEO_FENCE);
                        CacheDataUtils.setGeoFencesBean(null);
                    }
                }
                AppExtendKt.log(z + " 获得地理围栏" + geoFence2);
                AppExtendKt.log("缓存地理围栏" + CacheDataUtils.getGeoFence());
                List<RunAreaModels> runAreaModels = result.getRunAreaModels();
                CacheDataUtils.setRunAreaModelsList(runAreaModels);
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                dataStoreUtils.putSyncData(SpKey.RUN_FACE_CHECK_CONFIG, "");
                dataStoreUtils.putSyncData(SpKey.RUN_FACE_CHECK_CONFIG, result.getRunFaceCheckConfigDTO() != null ? GsonUtil.getInstance().toJson(result.getRunFaceCheckConfigDTO()) : "");
                runPolicyIView2 = runPolicyViewModel.mView;
                if (runPolicyIView2 != null) {
                    runPolicyIView2.onPolicySuccess(result.getTimestamp(), runRuleModel != null && runRuleModel.isBluetoothVerify(), geoFence2, runAreaModels, result.getPolicy(), i2, result.getMessage(), result.getFreezeRunTime(), result.getRunFaceCheckConfigDTO());
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setRunPolicyIView(@NotNull RunPolicyIView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }
}
