package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.hihonor.adsdk.base.g.j.e.a;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SportUtils;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0002\u0010\u0014J\u0006\u0010&\u001a\u00020\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0011HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u0097\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u00108\u001a\u00020\nJ\u0018\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020>H\u0002J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\u0006\u0010@\u001a\u00020\u0011J \u0010A\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0006\u0010B\u001a\u00020\u0003J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\u0006\u0010D\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u0006E"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;", "", "consume", "", "exerciseMediaUrl", "id", "model", "", "name", "score", "", "scoreDate", "speed", "sportId", "timeConsume", "type", "isFromSqlite", "", "status", "reason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JJLjava/lang/String;IJIZILjava/lang/String;)V", "getConsume", "()Ljava/lang/String;", "getExerciseMediaUrl", "getId", "()Z", "getModel", "()I", "getName", "getReason", "getScore", "()J", "getScoreDate", "getSpeed", "getSportId", "getStatus", "getTimeConsume", "getType", MyRunningGoalStore.TYPE_PACE_CALORIE, "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "frequency", "getCalories", a.Q0, WebViewActivity.SPORT_TYPE, "getFloatNoMoreThanTwoDigits", "number", "", "hashCode", "isOnlyTimeSport", "obtainCalorie", "timeProportion", "toString", "videoIsExistence", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AISportEntity {

    @NotNull
    private final String consume;

    @Nullable
    private final String exerciseMediaUrl;

    @NotNull
    private final String id;
    private final boolean isFromSqlite;
    private final int model;

    @NotNull
    private final String name;

    @NotNull
    private final String reason;
    private final long score;
    private final long scoreDate;

    @NotNull
    private final String speed;
    private final int sportId;
    private final int status;
    private final long timeConsume;
    private final int type;

    public AISportEntity(@NotNull String consume, @Nullable String str, @NotNull String id, int i, @NotNull String name, long j, long j2, @NotNull String speed, int i2, long j3, int i3, boolean z, int i4, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(consume, "consume");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.consume = consume;
        this.exerciseMediaUrl = str;
        this.id = id;
        this.model = i;
        this.name = name;
        this.score = j;
        this.scoreDate = j2;
        this.speed = speed;
        this.sportId = i2;
        this.timeConsume = j3;
        this.type = i3;
        this.isFromSqlite = z;
        this.status = i4;
        this.reason = reason;
    }

    private final String getCalories(int count, int sportType) {
        if (SportUtils.INSTANCE.getAI_SPORT_MAP().get(Integer.valueOf(sportType)) == AiSportEnum.SitAndReach) {
            return "0";
        }
        return String.valueOf(new BigDecimal(String.valueOf(count * (sportType != 2 ? sportType != 19 ? 0.2857143f : 0.15f : 0.2f))).setScale(1, RoundingMode.HALF_UP).floatValue());
    }

    private final String getFloatNoMoreThanTwoDigits(float number) {
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(Float.valueOf(number));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String obtainCalorie(boolean isOnlyTimeSport, long score, int sportType) {
        return isOnlyTimeSport ? getCalories((int) (score / 1000), sportType) : getCalories((int) score, sportType);
    }

    @NotNull
    public final String calorie() {
        return obtainCalorie(isOnlyTimeSport(), this.score, this.type);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConsume() {
        return this.consume;
    }

    /* renamed from: component10, reason: from getter */
    public final long getTimeConsume() {
        return this.timeConsume;
    }

    /* renamed from: component11, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsFromSqlite() {
        return this.isFromSqlite;
    }

    /* renamed from: component13, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getExerciseMediaUrl() {
        return this.exerciseMediaUrl;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final int getModel() {
        return this.model;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component6, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    /* renamed from: component7, reason: from getter */
    public final long getScoreDate() {
        return this.scoreDate;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getSpeed() {
        return this.speed;
    }

    /* renamed from: component9, reason: from getter */
    public final int getSportId() {
        return this.sportId;
    }

    @NotNull
    public final AISportEntity copy(@NotNull String consume, @Nullable String exerciseMediaUrl, @NotNull String id, int model, @NotNull String name, long score, long scoreDate, @NotNull String speed, int sportId, long timeConsume, int type, boolean isFromSqlite, int status, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(consume, "consume");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new AISportEntity(consume, exerciseMediaUrl, id, model, name, score, scoreDate, speed, sportId, timeConsume, type, isFromSqlite, status, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISportEntity)) {
            return false;
        }
        AISportEntity aISportEntity = (AISportEntity) other;
        return Intrinsics.areEqual(this.consume, aISportEntity.consume) && Intrinsics.areEqual(this.exerciseMediaUrl, aISportEntity.exerciseMediaUrl) && Intrinsics.areEqual(this.id, aISportEntity.id) && this.model == aISportEntity.model && Intrinsics.areEqual(this.name, aISportEntity.name) && this.score == aISportEntity.score && this.scoreDate == aISportEntity.scoreDate && Intrinsics.areEqual(this.speed, aISportEntity.speed) && this.sportId == aISportEntity.sportId && this.timeConsume == aISportEntity.timeConsume && this.type == aISportEntity.type && this.isFromSqlite == aISportEntity.isFromSqlite && this.status == aISportEntity.status && Intrinsics.areEqual(this.reason, aISportEntity.reason);
    }

    public final long frequency() {
        long j = this.timeConsume;
        return j > 0 ? (long) ((this.score / (j / 1000.0f)) * 60) : this.score;
    }

    @NotNull
    public final String getConsume() {
        return this.consume;
    }

    @Nullable
    public final String getExerciseMediaUrl() {
        return this.exerciseMediaUrl;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getModel() {
        return this.model;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public final long getScore() {
        return this.score;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    @NotNull
    public final String getSpeed() {
        return this.speed;
    }

    public final int getSportId() {
        return this.sportId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTimeConsume() {
        return this.timeConsume;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.consume.hashCode() * 31;
        String str = this.exerciseMediaUrl;
        return ((((((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.id.hashCode()) * 31) + Integer.hashCode(this.model)) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.score)) * 31) + Long.hashCode(this.scoreDate)) * 31) + this.speed.hashCode()) * 31) + Integer.hashCode(this.sportId)) * 31) + Long.hashCode(this.timeConsume)) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.isFromSqlite)) * 31) + Integer.hashCode(this.status)) * 31) + this.reason.hashCode();
    }

    public final boolean isFromSqlite() {
        return this.isFromSqlite;
    }

    public final boolean isOnlyTimeSport() {
        return this.model == 1;
    }

    @NotNull
    public final String timeProportion() {
        return getFloatNoMoreThanTwoDigits((this.score / this.timeConsume) * 100);
    }

    @NotNull
    public String toString() {
        return "AISportEntity(consume=" + this.consume + ", exerciseMediaUrl=" + this.exerciseMediaUrl + ", id=" + this.id + ", model=" + this.model + ", name=" + this.name + ", score=" + this.score + ", scoreDate=" + this.scoreDate + ", speed=" + this.speed + ", sportId=" + this.sportId + ", timeConsume=" + this.timeConsume + ", type=" + this.type + ", isFromSqlite=" + this.isFromSqlite + ", status=" + this.status + ", reason=" + this.reason + ")";
    }

    public final boolean videoIsExistence() {
        if (!this.isFromSqlite) {
            String str = this.exerciseMediaUrl;
            return (str == null || str.length() == 0) ? false : true;
        }
        String str2 = this.exerciseMediaUrl;
        if (str2 == null) {
            str2 = "";
        }
        return new File(str2).exists();
    }

    public /* synthetic */ AISportEntity(String str, String str2, String str3, int i, String str4, long j, long j2, String str5, int i2, long j3, int i3, boolean z, int i4, String str6, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i5 & 2) != 0 ? null : str2, str3, i, str4, j, j2, str5, i2, j3, i3, (i5 & 2048) != 0 ? false : z, i4, str6);
    }
}
