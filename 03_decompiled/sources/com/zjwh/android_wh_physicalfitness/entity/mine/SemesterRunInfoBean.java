package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\u0006\u0010\t\u001a\u00020'J\u0006\u0010\u000f\u001a\u00020'J\u0006\u0010\u0012\u001a\u00020'J\u0006\u0010\u001b\u001a\u00020'R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001e\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\r¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/SemesterRunInfoBean;", "", "()V", "configRunAndMorning", "", "getConfigRunAndMorning", "()I", "setConfigRunAndMorning", "(I)V", "morningProportion", "getMorningProportion", "()Ljava/lang/Integer;", "setMorningProportion", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "morningRunScore", "getMorningRunScore", "setMorningRunScore", "proportion", "getProportion", "setProportion", "runCount", "", "getRunCount", "()D", "setRunCount", "(D)V", "runScore", "getRunScore", "setRunScore", "semesterRunLength", "getSemesterRunLength", "setSemesterRunLength", "totalRunScore", "getTotalRunScore", "setTotalRunScore", "dialogClick", "", "isShow", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SemesterRunInfoBean {
    private int configRunAndMorning;
    private double runCount;
    private double semesterRunLength;

    @Nullable
    private Integer totalRunScore;

    @Nullable
    private Integer morningRunScore = 0;

    @Nullable
    private Integer runScore = 0;

    @Nullable
    private Integer morningProportion = 0;

    @Nullable
    private Integer proportion = 0;

    public final boolean dialogClick() {
        return this.configRunAndMorning == 1;
    }

    public final int getConfigRunAndMorning() {
        return this.configRunAndMorning;
    }

    @Nullable
    public final Integer getMorningProportion() {
        return this.morningProportion;
    }

    @Nullable
    public final Integer getMorningRunScore() {
        return this.morningRunScore;
    }

    @Nullable
    public final Integer getProportion() {
        return this.proportion;
    }

    public final double getRunCount() {
        return this.runCount;
    }

    @Nullable
    public final Integer getRunScore() {
        return this.runScore;
    }

    public final double getSemesterRunLength() {
        return this.semesterRunLength;
    }

    @Nullable
    public final Integer getTotalRunScore() {
        return this.totalRunScore;
    }

    public final boolean isShow() {
        return this.totalRunScore != null;
    }

    @NotNull
    public final String morningProportion() {
        Integer num = this.morningProportion;
        return "晨跑占" + (num != null ? num.intValue() / 10 : 0) + "%";
    }

    @NotNull
    public final String morningRunScore() {
        return (this.morningRunScore != null ? Float.valueOf(r0.intValue() / 10) : 0) + "分";
    }

    @NotNull
    public final String proportion() {
        Integer num = this.proportion;
        return "课外锻炼跑占" + (num != null ? num.intValue() / 10 : 0) + "%";
    }

    @NotNull
    public final String runScore() {
        return (this.runScore != null ? Float.valueOf(r0.intValue() / 10) : 0) + "分";
    }

    public final void setConfigRunAndMorning(int i) {
        this.configRunAndMorning = i;
    }

    public final void setMorningProportion(@Nullable Integer num) {
        this.morningProportion = num;
    }

    public final void setMorningRunScore(@Nullable Integer num) {
        this.morningRunScore = num;
    }

    public final void setProportion(@Nullable Integer num) {
        this.proportion = num;
    }

    public final void setRunCount(double d) {
        this.runCount = d;
    }

    public final void setRunScore(@Nullable Integer num) {
        this.runScore = num;
    }

    public final void setSemesterRunLength(double d) {
        this.semesterRunLength = d;
    }

    public final void setTotalRunScore(@Nullable Integer num) {
        this.totalRunScore = num;
    }
}
