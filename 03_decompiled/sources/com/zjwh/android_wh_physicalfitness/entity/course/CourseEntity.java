package com.zjwh.android_wh_physicalfitness.entity.course;

import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0090\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0005HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "", MyRunningGoalStore.TYPE_PACE_CALORIE, "", "courseType", "", "id", "introduce", "", "name", "pictureUrl", "videoUrl", "targetPeople", "targetBodyParts", "coverUrl", "exerciseDurationSec", "(Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getCalorie", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCourseType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCoverUrl", "()Ljava/lang/String;", "getExerciseDurationSec", "getId", "()I", "getIntroduce", "getName", "getPictureUrl", "getTargetBodyParts", "getTargetPeople", "getVideoUrl", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CourseEntity {

    @Nullable
    private final Long calorie;

    @Nullable
    private final Integer courseType;

    @Nullable
    private final String coverUrl;

    @Nullable
    private final Integer exerciseDurationSec;
    private final int id;

    @Nullable
    private final String introduce;

    @Nullable
    private final String name;

    @Nullable
    private final String pictureUrl;

    @Nullable
    private final String targetBodyParts;

    @Nullable
    private final Integer targetPeople;

    @Nullable
    private final String videoUrl;

    public CourseEntity(@Nullable Long l, @Nullable Integer num, int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable Integer num3) {
        this.calorie = l;
        this.courseType = num;
        this.id = i;
        this.introduce = str;
        this.name = str2;
        this.pictureUrl = str3;
        this.videoUrl = str4;
        this.targetPeople = num2;
        this.targetBodyParts = str5;
        this.coverUrl = str6;
        this.exerciseDurationSec = num3;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getCalorie() {
        return this.calorie;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getExerciseDurationSec() {
        return this.exerciseDurationSec;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getCourseType() {
        return this.courseType;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getIntroduce() {
        return this.introduce;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getTargetPeople() {
        return this.targetPeople;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getTargetBodyParts() {
        return this.targetBodyParts;
    }

    @NotNull
    public final CourseEntity copy(@Nullable Long calorie, @Nullable Integer courseType, int id, @Nullable String introduce, @Nullable String name, @Nullable String pictureUrl, @Nullable String videoUrl, @Nullable Integer targetPeople, @Nullable String targetBodyParts, @Nullable String coverUrl, @Nullable Integer exerciseDurationSec) {
        return new CourseEntity(calorie, courseType, id, introduce, name, pictureUrl, videoUrl, targetPeople, targetBodyParts, coverUrl, exerciseDurationSec);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseEntity)) {
            return false;
        }
        CourseEntity courseEntity = (CourseEntity) other;
        return Intrinsics.areEqual(this.calorie, courseEntity.calorie) && Intrinsics.areEqual(this.courseType, courseEntity.courseType) && this.id == courseEntity.id && Intrinsics.areEqual(this.introduce, courseEntity.introduce) && Intrinsics.areEqual(this.name, courseEntity.name) && Intrinsics.areEqual(this.pictureUrl, courseEntity.pictureUrl) && Intrinsics.areEqual(this.videoUrl, courseEntity.videoUrl) && Intrinsics.areEqual(this.targetPeople, courseEntity.targetPeople) && Intrinsics.areEqual(this.targetBodyParts, courseEntity.targetBodyParts) && Intrinsics.areEqual(this.coverUrl, courseEntity.coverUrl) && Intrinsics.areEqual(this.exerciseDurationSec, courseEntity.exerciseDurationSec);
    }

    @Nullable
    public final Long getCalorie() {
        return this.calorie;
    }

    @Nullable
    public final Integer getCourseType() {
        return this.courseType;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final Integer getExerciseDurationSec() {
        return this.exerciseDurationSec;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getIntroduce() {
        return this.introduce;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    @Nullable
    public final String getTargetBodyParts() {
        return this.targetBodyParts;
    }

    @Nullable
    public final Integer getTargetPeople() {
        return this.targetPeople;
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        Long l = this.calorie;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.courseType;
        int hashCode2 = (((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.id)) * 31;
        String str = this.introduce;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pictureUrl;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoUrl;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.targetPeople;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.targetBodyParts;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.coverUrl;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.exerciseDurationSec;
        return hashCode9 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CourseEntity(calorie=" + this.calorie + ", courseType=" + this.courseType + ", id=" + this.id + ", introduce=" + this.introduce + ", name=" + this.name + ", pictureUrl=" + this.pictureUrl + ", videoUrl=" + this.videoUrl + ", targetPeople=" + this.targetPeople + ", targetBodyParts=" + this.targetBodyParts + ", coverUrl=" + this.coverUrl + ", exerciseDurationSec=" + this.exerciseDurationSec + ")";
    }

    public /* synthetic */ CourseEntity(Long l, Integer num, int i, String str, String str2, String str3, String str4, Integer num2, String str5, String str6, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? null : num, i, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? 0 : num2, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? null : str6, (i2 & 1024) != 0 ? 0 : num3);
    }
}
