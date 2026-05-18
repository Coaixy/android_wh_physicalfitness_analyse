package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.entity.SportHomeNoticeBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeVerticalScrollEntity;", "", "type", "", "aiStatus", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "noticeBean", "Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;", "(ILcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;)V", "getAiStatus", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "getNoticeBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;", "getType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeVerticalScrollEntity {

    @NotNull
    private final HomeAiStatus aiStatus;

    @NotNull
    private final SportHomeNoticeBean noticeBean;
    private final int type;

    public HomeVerticalScrollEntity(int i, @NotNull HomeAiStatus aiStatus, @NotNull SportHomeNoticeBean noticeBean) {
        Intrinsics.checkNotNullParameter(aiStatus, "aiStatus");
        Intrinsics.checkNotNullParameter(noticeBean, "noticeBean");
        this.type = i;
        this.aiStatus = aiStatus;
        this.noticeBean = noticeBean;
    }

    public static /* synthetic */ HomeVerticalScrollEntity copy$default(HomeVerticalScrollEntity homeVerticalScrollEntity, int i, HomeAiStatus homeAiStatus, SportHomeNoticeBean sportHomeNoticeBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = homeVerticalScrollEntity.type;
        }
        if ((i2 & 2) != 0) {
            homeAiStatus = homeVerticalScrollEntity.aiStatus;
        }
        if ((i2 & 4) != 0) {
            sportHomeNoticeBean = homeVerticalScrollEntity.noticeBean;
        }
        return homeVerticalScrollEntity.copy(i, homeAiStatus, sportHomeNoticeBean);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final HomeAiStatus getAiStatus() {
        return this.aiStatus;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SportHomeNoticeBean getNoticeBean() {
        return this.noticeBean;
    }

    @NotNull
    public final HomeVerticalScrollEntity copy(int type, @NotNull HomeAiStatus aiStatus, @NotNull SportHomeNoticeBean noticeBean) {
        Intrinsics.checkNotNullParameter(aiStatus, "aiStatus");
        Intrinsics.checkNotNullParameter(noticeBean, "noticeBean");
        return new HomeVerticalScrollEntity(type, aiStatus, noticeBean);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeVerticalScrollEntity)) {
            return false;
        }
        HomeVerticalScrollEntity homeVerticalScrollEntity = (HomeVerticalScrollEntity) other;
        return this.type == homeVerticalScrollEntity.type && Intrinsics.areEqual(this.aiStatus, homeVerticalScrollEntity.aiStatus) && Intrinsics.areEqual(this.noticeBean, homeVerticalScrollEntity.noticeBean);
    }

    @NotNull
    public final HomeAiStatus getAiStatus() {
        return this.aiStatus;
    }

    @NotNull
    public final SportHomeNoticeBean getNoticeBean() {
        return this.noticeBean;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.type) * 31) + this.aiStatus.hashCode()) * 31) + this.noticeBean.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeVerticalScrollEntity(type=" + this.type + ", aiStatus=" + this.aiStatus + ", noticeBean=" + this.noticeBean + ")";
    }
}
