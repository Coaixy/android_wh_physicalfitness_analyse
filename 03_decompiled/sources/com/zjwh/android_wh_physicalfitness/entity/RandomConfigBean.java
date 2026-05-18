package com.zjwh.android_wh_physicalfitness.entity;

import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003Ji\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J\t\u00107\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010)¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/RandomConfigBean;", "", "timestamp", "", bm.bw, "", "runRuleModel", "Lcom/zjwh/android_wh_physicalfitness/entity/RunRuleModel;", "geoFence", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "message", "", "runAreaModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "freezeRunTime", "runFaceCheckConfigDTO", "Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "(JILcom/zjwh/android_wh_physicalfitness/entity/RunRuleModel;Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;Ljava/lang/String;Ljava/util/List;JLcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;)V", "getFreezeRunTime", "()J", "getGeoFence", "()Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "setGeoFence", "(Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;)V", "getMessage", "()Ljava/lang/String;", "getPolicy", "()I", "setPolicy", "(I)V", "getRunAreaModels", "()Ljava/util/List;", "getRunFaceCheckConfigDTO", "()Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "getRunRuleModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/RunRuleModel;", "setRunRuleModel", "(Lcom/zjwh/android_wh_physicalfitness/entity/RunRuleModel;)V", "getTimestamp", "setTimestamp", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RandomConfigBean {
    private final long freezeRunTime;

    @Nullable
    private GeoFenceBean geoFence;

    @Nullable
    private final String message;
    private int policy;

    @Nullable
    private final List<RunAreaModels> runAreaModels;

    @Nullable
    private final RunFaceCheckConfigDTO runFaceCheckConfigDTO;

    @Nullable
    private RunRuleModel runRuleModel;
    private long timestamp;

    public RandomConfigBean(long j, int i, @Nullable RunRuleModel runRuleModel, @Nullable GeoFenceBean geoFenceBean, @Nullable String str, @Nullable List<RunAreaModels> list, long j2, @Nullable RunFaceCheckConfigDTO runFaceCheckConfigDTO) {
        this.timestamp = j;
        this.policy = i;
        this.runRuleModel = runRuleModel;
        this.geoFence = geoFenceBean;
        this.message = str;
        this.runAreaModels = list;
        this.freezeRunTime = j2;
        this.runFaceCheckConfigDTO = runFaceCheckConfigDTO;
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPolicy() {
        return this.policy;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final RunRuleModel getRunRuleModel() {
        return this.runRuleModel;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final GeoFenceBean getGeoFence() {
        return this.geoFence;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final List<RunAreaModels> component6() {
        return this.runAreaModels;
    }

    /* renamed from: component7, reason: from getter */
    public final long getFreezeRunTime() {
        return this.freezeRunTime;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final RunFaceCheckConfigDTO getRunFaceCheckConfigDTO() {
        return this.runFaceCheckConfigDTO;
    }

    @NotNull
    public final RandomConfigBean copy(long timestamp, int policy, @Nullable RunRuleModel runRuleModel, @Nullable GeoFenceBean geoFence, @Nullable String message, @Nullable List<RunAreaModels> runAreaModels, long freezeRunTime, @Nullable RunFaceCheckConfigDTO runFaceCheckConfigDTO) {
        return new RandomConfigBean(timestamp, policy, runRuleModel, geoFence, message, runAreaModels, freezeRunTime, runFaceCheckConfigDTO);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RandomConfigBean)) {
            return false;
        }
        RandomConfigBean randomConfigBean = (RandomConfigBean) other;
        return this.timestamp == randomConfigBean.timestamp && this.policy == randomConfigBean.policy && Intrinsics.areEqual(this.runRuleModel, randomConfigBean.runRuleModel) && Intrinsics.areEqual(this.geoFence, randomConfigBean.geoFence) && Intrinsics.areEqual(this.message, randomConfigBean.message) && Intrinsics.areEqual(this.runAreaModels, randomConfigBean.runAreaModels) && this.freezeRunTime == randomConfigBean.freezeRunTime && Intrinsics.areEqual(this.runFaceCheckConfigDTO, randomConfigBean.runFaceCheckConfigDTO);
    }

    public final long getFreezeRunTime() {
        return this.freezeRunTime;
    }

    @Nullable
    public final GeoFenceBean getGeoFence() {
        return this.geoFence;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final int getPolicy() {
        return this.policy;
    }

    @Nullable
    public final List<RunAreaModels> getRunAreaModels() {
        return this.runAreaModels;
    }

    @Nullable
    public final RunFaceCheckConfigDTO getRunFaceCheckConfigDTO() {
        return this.runFaceCheckConfigDTO;
    }

    @Nullable
    public final RunRuleModel getRunRuleModel() {
        return this.runRuleModel;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode = ((Long.hashCode(this.timestamp) * 31) + Integer.hashCode(this.policy)) * 31;
        RunRuleModel runRuleModel = this.runRuleModel;
        int hashCode2 = (hashCode + (runRuleModel == null ? 0 : runRuleModel.hashCode())) * 31;
        GeoFenceBean geoFenceBean = this.geoFence;
        int hashCode3 = (hashCode2 + (geoFenceBean == null ? 0 : geoFenceBean.hashCode())) * 31;
        String str = this.message;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<RunAreaModels> list = this.runAreaModels;
        int hashCode5 = (((hashCode4 + (list == null ? 0 : list.hashCode())) * 31) + Long.hashCode(this.freezeRunTime)) * 31;
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = this.runFaceCheckConfigDTO;
        return hashCode5 + (runFaceCheckConfigDTO != null ? runFaceCheckConfigDTO.hashCode() : 0);
    }

    public final void setGeoFence(@Nullable GeoFenceBean geoFenceBean) {
        this.geoFence = geoFenceBean;
    }

    public final void setPolicy(int i) {
        this.policy = i;
    }

    public final void setRunRuleModel(@Nullable RunRuleModel runRuleModel) {
        this.runRuleModel = runRuleModel;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    @NotNull
    public String toString() {
        return "RandomConfigBean(timestamp=" + this.timestamp + ", policy=" + this.policy + ", runRuleModel=" + this.runRuleModel + ", geoFence=" + this.geoFence + ", message=" + this.message + ", runAreaModels=" + this.runAreaModels + ", freezeRunTime=" + this.freezeRunTime + ", runFaceCheckConfigDTO=" + this.runFaceCheckConfigDTO + ")";
    }

    public /* synthetic */ RandomConfigBean(long j, int i, RunRuleModel runRuleModel, GeoFenceBean geoFenceBean, String str, List list, long j2, RunFaceCheckConfigDTO runFaceCheckConfigDTO, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : runRuleModel, (i2 & 8) != 0 ? null : geoFenceBean, (i2 & 16) != 0 ? null : str, list, j2, (i2 & 128) != 0 ? null : runFaceCheckConfigDTO);
    }
}
