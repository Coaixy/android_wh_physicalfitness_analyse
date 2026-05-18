package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExercisePunchBean;", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "", "punchedTime", "", "imageUrl", "", "luckyDrawCondition", "prizeList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "(IJLjava/lang/String;ILjava/util/ArrayList;)V", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getLuckyDrawCondition", "()I", "setLuckyDrawCondition", "(I)V", "getPrizeList", "()Ljava/util/ArrayList;", "getPunchedTime", "()J", "setPunchedTime", "(J)V", "getState", "setState", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExercisePunchBean {

    @NotNull
    private String imageUrl;
    private int luckyDrawCondition;

    @NotNull
    private final ArrayList<PrizeListBean> prizeList;
    private long punchedTime;
    private int state;

    public ExercisePunchBean(int i, long j, @NotNull String imageUrl, int i2, @NotNull ArrayList<PrizeListBean> prizeList) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(prizeList, "prizeList");
        this.state = i;
        this.punchedTime = j;
        this.imageUrl = imageUrl;
        this.luckyDrawCondition = i2;
        this.prizeList = prizeList;
    }

    public static /* synthetic */ ExercisePunchBean copy$default(ExercisePunchBean exercisePunchBean, int i, long j, String str, int i2, ArrayList arrayList, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = exercisePunchBean.state;
        }
        if ((i3 & 2) != 0) {
            j = exercisePunchBean.punchedTime;
        }
        long j2 = j;
        if ((i3 & 4) != 0) {
            str = exercisePunchBean.imageUrl;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            i2 = exercisePunchBean.luckyDrawCondition;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            arrayList = exercisePunchBean.prizeList;
        }
        return exercisePunchBean.copy(i, j2, str2, i4, arrayList);
    }

    /* renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component2, reason: from getter */
    public final long getPunchedTime() {
        return this.punchedTime;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLuckyDrawCondition() {
        return this.luckyDrawCondition;
    }

    @NotNull
    public final ArrayList<PrizeListBean> component5() {
        return this.prizeList;
    }

    @NotNull
    public final ExercisePunchBean copy(int state, long punchedTime, @NotNull String imageUrl, int luckyDrawCondition, @NotNull ArrayList<PrizeListBean> prizeList) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(prizeList, "prizeList");
        return new ExercisePunchBean(state, punchedTime, imageUrl, luckyDrawCondition, prizeList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExercisePunchBean)) {
            return false;
        }
        ExercisePunchBean exercisePunchBean = (ExercisePunchBean) other;
        return this.state == exercisePunchBean.state && this.punchedTime == exercisePunchBean.punchedTime && Intrinsics.areEqual(this.imageUrl, exercisePunchBean.imageUrl) && this.luckyDrawCondition == exercisePunchBean.luckyDrawCondition && Intrinsics.areEqual(this.prizeList, exercisePunchBean.prizeList);
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getLuckyDrawCondition() {
        return this.luckyDrawCondition;
    }

    @NotNull
    public final ArrayList<PrizeListBean> getPrizeList() {
        return this.prizeList;
    }

    public final long getPunchedTime() {
        return this.punchedTime;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.state) * 31) + Long.hashCode(this.punchedTime)) * 31) + this.imageUrl.hashCode()) * 31) + Integer.hashCode(this.luckyDrawCondition)) * 31) + this.prizeList.hashCode();
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setLuckyDrawCondition(int i) {
        this.luckyDrawCondition = i;
    }

    public final void setPunchedTime(long j) {
        this.punchedTime = j;
    }

    public final void setState(int i) {
        this.state = i;
    }

    @NotNull
    public String toString() {
        return "ExercisePunchBean(state=" + this.state + ", punchedTime=" + this.punchedTime + ", imageUrl=" + this.imageUrl + ", luckyDrawCondition=" + this.luckyDrawCondition + ", prizeList=" + this.prizeList + ")";
    }
}
