package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRunItemBean;", "", br.f.F, "", "exerciseBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "sportBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/SportRunItemBean;", "(ILcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;Lcom/zjwh/android_wh_physicalfitness/entity/sport/SportRunItemBean;)V", "getExerciseBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "setExerciseBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;)V", "getSportBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/sport/SportRunItemBean;", "setSportBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/sport/SportRunItemBean;)V", "getViewType", "()I", "setViewType", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExerciseRunItemBean {
    public static final int VIEW_TYPE_EXERCISE = 3;
    public static final int VIEW_TYPE_MORE = 99;
    public static final int VIEW_TYPE_TITLE = 1;
    public static final int VIEW_TYPE_TOPIC = 2;

    @Nullable
    private ExerciseRecordBean exerciseBean;

    @Nullable
    private SportRunItemBean sportBean;
    private int viewType;

    public ExerciseRunItemBean(int i, @Nullable ExerciseRecordBean exerciseRecordBean, @Nullable SportRunItemBean sportRunItemBean) {
        this.viewType = i;
        this.exerciseBean = exerciseRecordBean;
        this.sportBean = sportRunItemBean;
    }

    public static /* synthetic */ ExerciseRunItemBean copy$default(ExerciseRunItemBean exerciseRunItemBean, int i, ExerciseRecordBean exerciseRecordBean, SportRunItemBean sportRunItemBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = exerciseRunItemBean.viewType;
        }
        if ((i2 & 2) != 0) {
            exerciseRecordBean = exerciseRunItemBean.exerciseBean;
        }
        if ((i2 & 4) != 0) {
            sportRunItemBean = exerciseRunItemBean.sportBean;
        }
        return exerciseRunItemBean.copy(i, exerciseRecordBean, sportRunItemBean);
    }

    /* renamed from: component1, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final ExerciseRecordBean getExerciseBean() {
        return this.exerciseBean;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final SportRunItemBean getSportBean() {
        return this.sportBean;
    }

    @NotNull
    public final ExerciseRunItemBean copy(int viewType, @Nullable ExerciseRecordBean exerciseBean, @Nullable SportRunItemBean sportBean) {
        return new ExerciseRunItemBean(viewType, exerciseBean, sportBean);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExerciseRunItemBean)) {
            return false;
        }
        ExerciseRunItemBean exerciseRunItemBean = (ExerciseRunItemBean) other;
        return this.viewType == exerciseRunItemBean.viewType && Intrinsics.areEqual(this.exerciseBean, exerciseRunItemBean.exerciseBean) && Intrinsics.areEqual(this.sportBean, exerciseRunItemBean.sportBean);
    }

    @Nullable
    public final ExerciseRecordBean getExerciseBean() {
        return this.exerciseBean;
    }

    @Nullable
    public final SportRunItemBean getSportBean() {
        return this.sportBean;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.viewType) * 31;
        ExerciseRecordBean exerciseRecordBean = this.exerciseBean;
        int hashCode2 = (hashCode + (exerciseRecordBean == null ? 0 : exerciseRecordBean.hashCode())) * 31;
        SportRunItemBean sportRunItemBean = this.sportBean;
        return hashCode2 + (sportRunItemBean != null ? sportRunItemBean.hashCode() : 0);
    }

    public final void setExerciseBean(@Nullable ExerciseRecordBean exerciseRecordBean) {
        this.exerciseBean = exerciseRecordBean;
    }

    public final void setSportBean(@Nullable SportRunItemBean sportRunItemBean) {
        this.sportBean = sportRunItemBean;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    @NotNull
    public String toString() {
        return "ExerciseRunItemBean(viewType=" + this.viewType + ", exerciseBean=" + this.exerciseBean + ", sportBean=" + this.sportBean + ")";
    }
}
