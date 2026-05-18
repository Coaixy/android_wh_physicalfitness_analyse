package com.zjwh.android_wh_physicalfitness.entity;

import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Jw\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u00102\u001a\u000203H\u0002J\u0006\u0010\u001d\u001a\u00020\u0015J\t\u00104\u001a\u00020\u0003HÖ\u0001J\u0006\u00105\u001a\u00020\u0015J\t\u00106\u001a\u00020\u0015HÖ\u0001J\u000e\u00107\u001a\n 8*\u0004\u0018\u00010\u00150\u0015J\u0006\u00109\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011¨\u0006:"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/DianaReportEntity;", "", "collegeGrade", "", "createTime", "", "extraScore", "level", "recordId", "score", "source", "type", "value1", "value2", "version", "(IJIIIIIIIII)V", "getCollegeGrade", "()I", "getCreateTime", "()J", "customScoreDate", "", "getCustomScoreDate", "()Ljava/lang/String;", "setCustomScoreDate", "(Ljava/lang/String;)V", "getExtraScore", "getLevel", "getRecordId", "getScore", "getSource", "getType", "getValue1", "getValue2", "getVersion", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getBMI", "", "hashCode", "levelString", "toString", "todayFormat", "kotlin.jvm.PlatformType", "typeName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class DianaReportEntity {
    private final int collegeGrade;
    private final long createTime;

    @NotNull
    private String customScoreDate = "";
    private final int extraScore;
    private final int level;
    private final int recordId;
    private final int score;
    private final int source;
    private final int type;
    private final int value1;
    private final int value2;
    private final int version;

    public DianaReportEntity(int i, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.collegeGrade = i;
        this.createTime = j;
        this.extraScore = i2;
        this.level = i3;
        this.recordId = i4;
        this.score = i5;
        this.source = i6;
        this.type = i7;
        this.value1 = i8;
        this.value2 = i9;
        this.version = i10;
    }

    private final float getBMI() {
        float f = this.value1;
        float f2 = this.value2 / 100;
        return f / (f2 * f2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCollegeGrade() {
        return this.collegeGrade;
    }

    /* renamed from: component10, reason: from getter */
    public final int getValue2() {
        return this.value2;
    }

    /* renamed from: component11, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* renamed from: component3, reason: from getter */
    public final int getExtraScore() {
        return this.extraScore;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRecordId() {
        return this.recordId;
    }

    /* renamed from: component6, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSource() {
        return this.source;
    }

    /* renamed from: component8, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component9, reason: from getter */
    public final int getValue1() {
        return this.value1;
    }

    @NotNull
    public final DianaReportEntity copy(int collegeGrade, long createTime, int extraScore, int level, int recordId, int score, int source, int type, int value1, int value2, int version) {
        return new DianaReportEntity(collegeGrade, createTime, extraScore, level, recordId, score, source, type, value1, value2, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DianaReportEntity)) {
            return false;
        }
        DianaReportEntity dianaReportEntity = (DianaReportEntity) other;
        return this.collegeGrade == dianaReportEntity.collegeGrade && this.createTime == dianaReportEntity.createTime && this.extraScore == dianaReportEntity.extraScore && this.level == dianaReportEntity.level && this.recordId == dianaReportEntity.recordId && this.score == dianaReportEntity.score && this.source == dianaReportEntity.source && this.type == dianaReportEntity.type && this.value1 == dianaReportEntity.value1 && this.value2 == dianaReportEntity.value2 && this.version == dianaReportEntity.version;
    }

    public final int getCollegeGrade() {
        return this.collegeGrade;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getCustomScoreDate() {
        return this.customScoreDate;
    }

    public final int getExtraScore() {
        return this.extraScore;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getRecordId() {
        return this.recordId;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getType() {
        return this.type;
    }

    public final int getValue1() {
        return this.value1;
    }

    public final int getValue2() {
        return this.value2;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.collegeGrade) * 31) + Long.hashCode(this.createTime)) * 31) + Integer.hashCode(this.extraScore)) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.recordId)) * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.source)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.value1)) * 31) + Integer.hashCode(this.value2)) * 31) + Integer.hashCode(this.version);
    }

    @NotNull
    public final String levelString() {
        int i = this.level;
        return i != -9999 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "--" : "(不及格)" : "(及格)" : "(良好)" : "(优秀)" : "(未测试)";
    }

    public final void setCustomScoreDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customScoreDate = str;
    }

    @NotNull
    public String toString() {
        return "DianaReportEntity(collegeGrade=" + this.collegeGrade + ", createTime=" + this.createTime + ", extraScore=" + this.extraScore + ", level=" + this.level + ", recordId=" + this.recordId + ", score=" + this.score + ", source=" + this.source + ", type=" + this.type + ", value1=" + this.value1 + ", value2=" + this.value2 + ", version=" + this.version + ")";
    }

    public final String todayFormat() {
        return DateUtil.INSTANCE.getYYMMSSStyle1().format(Long.valueOf(this.createTime));
    }

    @NotNull
    public final String typeName() {
        switch (this.type) {
            case -1:
            default:
                return "未给出";
            case 0:
                return "综合得分";
            case 1:
                return "身高体重";
            case 2:
                return "肺活量";
            case 3:
                return "50米跑";
            case 4:
                return "立定跳远";
            case 5:
                return "坐位体前屈";
            case 6:
                return "一分钟仰卧起坐";
            case 7:
                return "引体向上";
            case 8:
                return "1000米跑";
            case 9:
                return "800米跑";
        }
    }

    @NotNull
    /* renamed from: getScore, reason: collision with other method in class */
    public final String m852getScore() {
        switch (this.type) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                int i = this.value1;
                if (i >= 0) {
                    break;
                } else {
                    break;
                }
            case 6:
                break;
            case 7:
                break;
            case 8:
            case 9:
                double d = 1000;
                double d2 = 60;
                break;
        }
        return String.valueOf(this.value1);
    }
}
