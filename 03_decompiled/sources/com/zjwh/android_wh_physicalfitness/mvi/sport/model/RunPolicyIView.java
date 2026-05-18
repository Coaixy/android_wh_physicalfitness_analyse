package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J^\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyIView;", "", "onPolicyFailed", "", "message", "", "operateType", "", "onPolicyFinish", "onPolicySuccess", "timestamp", "", "isBluetoothVerify", "", "geoFencesBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", bm.bw, "freezeRunTime", "runFaceCheckConfigDTO", "Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface RunPolicyIView {
    void onPolicyFailed(@NotNull String message, int operateType);

    void onPolicyFinish();

    void onPolicySuccess(long timestamp, boolean isBluetoothVerify, @Nullable GeoFenceBean geoFencesBean, @Nullable List<RunAreaModels> runAreaModels, int policy, int operateType, @Nullable String message, long freezeRunTime, @Nullable RunFaceCheckConfigDTO runFaceCheckConfigDTO);
}
