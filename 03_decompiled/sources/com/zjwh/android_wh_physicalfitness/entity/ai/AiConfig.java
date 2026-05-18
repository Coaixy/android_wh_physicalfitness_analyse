package com.zjwh.android_wh_physicalfitness.entity.ai;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiConfig;", "", "taskId", "", "reductionConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiReductionConfig;", "(ILcom/zjwh/android_wh_physicalfitness/entity/ai/AiReductionConfig;)V", "getReductionConfig", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiReductionConfig;", "getTaskId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AiConfig {

    @Nullable
    private final AiReductionConfig reductionConfig;
    private final int taskId;

    public AiConfig(int i, @Nullable AiReductionConfig aiReductionConfig) {
        this.taskId = i;
        this.reductionConfig = aiReductionConfig;
    }

    public static /* synthetic */ AiConfig copy$default(AiConfig aiConfig, int i, AiReductionConfig aiReductionConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aiConfig.taskId;
        }
        if ((i2 & 2) != 0) {
            aiReductionConfig = aiConfig.reductionConfig;
        }
        return aiConfig.copy(i, aiReductionConfig);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AiReductionConfig getReductionConfig() {
        return this.reductionConfig;
    }

    @NotNull
    public final AiConfig copy(int taskId, @Nullable AiReductionConfig reductionConfig) {
        return new AiConfig(taskId, reductionConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiConfig)) {
            return false;
        }
        AiConfig aiConfig = (AiConfig) other;
        return this.taskId == aiConfig.taskId && Intrinsics.areEqual(this.reductionConfig, aiConfig.reductionConfig);
    }

    @Nullable
    public final AiReductionConfig getReductionConfig() {
        return this.reductionConfig;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.taskId) * 31;
        AiReductionConfig aiReductionConfig = this.reductionConfig;
        return hashCode + (aiReductionConfig == null ? 0 : aiReductionConfig.hashCode());
    }

    @NotNull
    public String toString() {
        return "AiConfig(taskId=" + this.taskId + ", reductionConfig=" + this.reductionConfig + ")";
    }

    public /* synthetic */ AiConfig(int i, AiReductionConfig aiReductionConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : aiReductionConfig);
    }
}
