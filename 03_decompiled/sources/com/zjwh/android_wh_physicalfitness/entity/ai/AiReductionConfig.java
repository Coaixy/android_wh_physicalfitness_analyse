package com.zjwh.android_wh_physicalfitness.entity.ai;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0016\u001a\u00020\u0013J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiReductionConfig;", "", "type", "", "modelType", "boyReductionNum", "girlReductionNum", "(IIII)V", "getBoyReductionNum", "()I", "getGirlReductionNum", "getModelType", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "isKM", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AiReductionConfig {
    private final int boyReductionNum;
    private final int girlReductionNum;
    private final int modelType;
    private final int type;

    public AiReductionConfig(int i, int i2, int i3, int i4) {
        this.type = i;
        this.modelType = i2;
        this.boyReductionNum = i3;
        this.girlReductionNum = i4;
    }

    public static /* synthetic */ AiReductionConfig copy$default(AiReductionConfig aiReductionConfig, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = aiReductionConfig.type;
        }
        if ((i5 & 2) != 0) {
            i2 = aiReductionConfig.modelType;
        }
        if ((i5 & 4) != 0) {
            i3 = aiReductionConfig.boyReductionNum;
        }
        if ((i5 & 8) != 0) {
            i4 = aiReductionConfig.girlReductionNum;
        }
        return aiReductionConfig.copy(i, i2, i3, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final int getModelType() {
        return this.modelType;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBoyReductionNum() {
        return this.boyReductionNum;
    }

    /* renamed from: component4, reason: from getter */
    public final int getGirlReductionNum() {
        return this.girlReductionNum;
    }

    @NotNull
    public final AiReductionConfig copy(int type, int modelType, int boyReductionNum, int girlReductionNum) {
        return new AiReductionConfig(type, modelType, boyReductionNum, girlReductionNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiReductionConfig)) {
            return false;
        }
        AiReductionConfig aiReductionConfig = (AiReductionConfig) other;
        return this.type == aiReductionConfig.type && this.modelType == aiReductionConfig.modelType && this.boyReductionNum == aiReductionConfig.boyReductionNum && this.girlReductionNum == aiReductionConfig.girlReductionNum;
    }

    public final int getBoyReductionNum() {
        return this.boyReductionNum;
    }

    public final int getGirlReductionNum() {
        return this.girlReductionNum;
    }

    public final int getModelType() {
        return this.modelType;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.modelType)) * 31) + Integer.hashCode(this.boyReductionNum)) * 31) + Integer.hashCode(this.girlReductionNum);
    }

    public final boolean isKM() {
        int i = this.modelType;
        return i == 1 || i == 4;
    }

    @NotNull
    public String toString() {
        return "AiReductionConfig(type=" + this.type + ", modelType=" + this.modelType + ", boyReductionNum=" + this.boyReductionNum + ", girlReductionNum=" + this.girlReductionNum + ")";
    }
}
