package com.zjwh.android_wh_physicalfitness.entity.ai;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.ba;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.umeng.socialize.common.SocializeConstants;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SportUtils;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "AiSportRecord")
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b7\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0002\u0010\u0016J\u0006\u00105\u001a\u00020\u0005J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0011HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J©\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u0010G\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\u0006\u0010J\u001a\u00020\bJ\u0018\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0003H\u0002J\t\u0010N\u001a\u00020\u0003HÖ\u0001J\u0010\u0010O\u001a\u00020\u00112\b\b\u0002\u0010P\u001a\u00020\u0005J\u0006\u0010Q\u001a\u00020\u0003J \u0010R\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u0003H\u0002J\u0006\u0010S\u001a\u00020\bJ\t\u0010T\u001a\u00020\u0005HÖ\u0001J\u0006\u0010U\u001a\u00020\u0005R\u001e\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010 \"\u0004\b!\u0010\"R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u001e\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010&\"\u0004\b)\u0010*R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018R\u0016\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0018R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010*R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010&\"\u0004\b1\u0010*R\u001e\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001c¨\u0006V"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "Ljava/io/Serializable;", "sportId", "", "sportName", "", "type", "score", "", "timeConsume", "speed", "consume", ba.r, "timeStamp", "aboutVideoUpId", "videoPath", "isCompressionFileSuccess", "", "compression", Constant.MAP_KEY_UUID, "taskId", "uId", "(ILjava/lang/String;IJJJLjava/lang/String;IJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;II)V", "getAboutVideoUpId", "()J", "setAboutVideoUpId", "(J)V", "getCompression", "()Ljava/lang/String;", "setCompression", "(Ljava/lang/String;)V", "getConsume", "()Z", "setCompressionFileSuccess", "(Z)V", "getScore", "getSpeed", "getSportId", "()I", "getSportName", "getTaskId", "setTaskId", "(I)V", "getTimeConsume", "getTimeStamp", "getType", "setType", "getUId", "getUserId", "setUserId", "getUuid", "setUuid", "getVideoPath", MyRunningGoalStore.TYPE_PACE_CALORIE, "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "frequency", "getCalories", a.Q0, WebViewActivity.SPORT_TYPE, "hashCode", "isOnlyTimeSport", "name", "model", "obtainCalorie", "scoreConvert", "toString", "videoPathConvert", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AiSportRecordEntity implements Serializable {

    @ColumnInfo(name = "about_video_up_id")
    private long aboutVideoUpId;

    @ColumnInfo(name = "compression_path")
    @NotNull
    private String compression;

    @ColumnInfo(name = "consume")
    @NotNull
    private final String consume;

    @ColumnInfo(name = "isCompressionFileSuccess")
    private boolean isCompressionFileSuccess;

    @ColumnInfo(name = "score")
    private final long score;

    @ColumnInfo(name = "speed")
    private final long speed;

    @ColumnInfo(name = "sport_id")
    private final int sportId;

    @ColumnInfo(name = "sport_name")
    @NotNull
    private final String sportName;

    @ColumnInfo(name = "taskId")
    private int taskId;

    @ColumnInfo(name = "time_consume")
    private final long timeConsume;

    @ColumnInfo(name = "time_stamp")
    private final long timeStamp;

    @ColumnInfo(name = "type")
    private int type;

    @PrimaryKey(autoGenerate = true)
    private final int uId;

    @ColumnInfo(name = SocializeConstants.TENCENT_UID)
    private int userId;

    @ColumnInfo(name = Constant.MAP_KEY_UUID)
    @NotNull
    private String uuid;

    @ColumnInfo(name = "video_path")
    @NotNull
    private final String videoPath;

    public AiSportRecordEntity(int i, @NotNull String sportName, int i2, long j, long j2, long j3, @NotNull String consume, int i3, long j4, long j5, @NotNull String videoPath, boolean z, @NotNull String compression, @NotNull String uuid, int i4, int i5) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(consume, "consume");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(compression, "compression");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.sportId = i;
        this.sportName = sportName;
        this.type = i2;
        this.score = j;
        this.timeConsume = j2;
        this.speed = j3;
        this.consume = consume;
        this.userId = i3;
        this.timeStamp = j4;
        this.aboutVideoUpId = j5;
        this.videoPath = videoPath;
        this.isCompressionFileSuccess = z;
        this.compression = compression;
        this.uuid = uuid;
        this.taskId = i4;
        this.uId = i5;
    }

    private final String getCalories(int count, int sportType) {
        if (SportUtils.INSTANCE.getAI_SPORT_MAP().get(Integer.valueOf(sportType)) == AiSportEnum.SitAndReach) {
            return "0";
        }
        return String.valueOf(new BigDecimal(String.valueOf(count * (sportType != 2 ? sportType != 19 ? 0.2857143f : 0.15f : 0.2f))).setScale(1, RoundingMode.HALF_UP).floatValue());
    }

    public static /* synthetic */ boolean isOnlyTimeSport$default(AiSportRecordEntity aiSportRecordEntity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aiSportRecordEntity.sportName;
        }
        return aiSportRecordEntity.isOnlyTimeSport(str);
    }

    private final String obtainCalorie(boolean isOnlyTimeSport, long score, int sportType) {
        return isOnlyTimeSport ? getCalories((int) (score / 1000), sportType) : getCalories((int) score, sportType);
    }

    @NotNull
    public final String calorie() {
        return obtainCalorie(isOnlyTimeSport$default(this, null, 1, null), this.score, this.type);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSportId() {
        return this.sportId;
    }

    /* renamed from: component10, reason: from getter */
    public final long getAboutVideoUpId() {
        return this.aboutVideoUpId;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getVideoPath() {
        return this.videoPath;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsCompressionFileSuccess() {
        return this.isCompressionFileSuccess;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getCompression() {
        return this.compression;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* renamed from: component15, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    /* renamed from: component16, reason: from getter */
    public final int getUId() {
        return this.uId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    /* renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    /* renamed from: component5, reason: from getter */
    public final long getTimeConsume() {
        return this.timeConsume;
    }

    /* renamed from: component6, reason: from getter */
    public final long getSpeed() {
        return this.speed;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getConsume() {
        return this.consume;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* renamed from: component9, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    public final AiSportRecordEntity copy(int sportId, @NotNull String sportName, int type, long score, long timeConsume, long speed, @NotNull String consume, int userId, long timeStamp, long aboutVideoUpId, @NotNull String videoPath, boolean isCompressionFileSuccess, @NotNull String compression, @NotNull String uuid, int taskId, int uId) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(consume, "consume");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(compression, "compression");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new AiSportRecordEntity(sportId, sportName, type, score, timeConsume, speed, consume, userId, timeStamp, aboutVideoUpId, videoPath, isCompressionFileSuccess, compression, uuid, taskId, uId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiSportRecordEntity)) {
            return false;
        }
        AiSportRecordEntity aiSportRecordEntity = (AiSportRecordEntity) other;
        return this.sportId == aiSportRecordEntity.sportId && Intrinsics.areEqual(this.sportName, aiSportRecordEntity.sportName) && this.type == aiSportRecordEntity.type && this.score == aiSportRecordEntity.score && this.timeConsume == aiSportRecordEntity.timeConsume && this.speed == aiSportRecordEntity.speed && Intrinsics.areEqual(this.consume, aiSportRecordEntity.consume) && this.userId == aiSportRecordEntity.userId && this.timeStamp == aiSportRecordEntity.timeStamp && this.aboutVideoUpId == aiSportRecordEntity.aboutVideoUpId && Intrinsics.areEqual(this.videoPath, aiSportRecordEntity.videoPath) && this.isCompressionFileSuccess == aiSportRecordEntity.isCompressionFileSuccess && Intrinsics.areEqual(this.compression, aiSportRecordEntity.compression) && Intrinsics.areEqual(this.uuid, aiSportRecordEntity.uuid) && this.taskId == aiSportRecordEntity.taskId && this.uId == aiSportRecordEntity.uId;
    }

    public final long frequency() {
        return (long) ((this.score / (this.timeConsume / 1000.0f)) * 60);
    }

    public final long getAboutVideoUpId() {
        return this.aboutVideoUpId;
    }

    @NotNull
    public final String getCompression() {
        return this.compression;
    }

    @NotNull
    public final String getConsume() {
        return this.consume;
    }

    public final long getScore() {
        return this.score;
    }

    public final long getSpeed() {
        return this.speed;
    }

    public final int getSportId() {
        return this.sportId;
    }

    @NotNull
    public final String getSportName() {
        return this.sportName;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final long getTimeConsume() {
        return this.timeConsume;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUId() {
        return this.uId;
    }

    public final int getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final String getVideoPath() {
        return this.videoPath;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((Integer.hashCode(this.sportId) * 31) + this.sportName.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.score)) * 31) + Long.hashCode(this.timeConsume)) * 31) + Long.hashCode(this.speed)) * 31) + this.consume.hashCode()) * 31) + Integer.hashCode(this.userId)) * 31) + Long.hashCode(this.timeStamp)) * 31) + Long.hashCode(this.aboutVideoUpId)) * 31) + this.videoPath.hashCode()) * 31) + Boolean.hashCode(this.isCompressionFileSuccess)) * 31) + this.compression.hashCode()) * 31) + this.uuid.hashCode()) * 31) + Integer.hashCode(this.taskId)) * 31) + Integer.hashCode(this.uId);
    }

    public final boolean isCompressionFileSuccess() {
        return this.isCompressionFileSuccess;
    }

    public final boolean isOnlyTimeSport(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.contains$default((CharSequence) name, (CharSequence) "平板支撑", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "坐位体前屈", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "平板支撐", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "坐位體前屈", false, 2, (Object) null);
    }

    public final int model() {
        return isOnlyTimeSport(this.sportName) ? 1 : 0;
    }

    public final long scoreConvert() {
        int i = this.type;
        if (i == 1) {
            return this.score;
        }
        if (i == 2) {
            return this.timeConsume;
        }
        if (i == 3) {
            return this.score;
        }
        if (i != 4) {
            return 0L;
        }
        return isOnlyTimeSport(this.sportName) ? this.score : this.score;
    }

    public final void setAboutVideoUpId(long j) {
        this.aboutVideoUpId = j;
    }

    public final void setCompression(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.compression = str;
    }

    public final void setCompressionFileSuccess(boolean z) {
        this.isCompressionFileSuccess = z;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final void setUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "AiSportRecordEntity(sportId=" + this.sportId + ", sportName=" + this.sportName + ", type=" + this.type + ", score=" + this.score + ", timeConsume=" + this.timeConsume + ", speed=" + this.speed + ", consume=" + this.consume + ", userId=" + this.userId + ", timeStamp=" + this.timeStamp + ", aboutVideoUpId=" + this.aboutVideoUpId + ", videoPath=" + this.videoPath + ", isCompressionFileSuccess=" + this.isCompressionFileSuccess + ", compression=" + this.compression + ", uuid=" + this.uuid + ", taskId=" + this.taskId + ", uId=" + this.uId + ")";
    }

    @NotNull
    public final String videoPathConvert() {
        if (this.videoPath.length() > 4) {
            String substring = this.videoPath.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (Intrinsics.areEqual(substring, "http")) {
                return StringsKt.replace$default(StringsKt.replace$default(this.videoPath, "gxapp-vedio.oss-cn-qingdao.aliyuncs.com", "gxapp-vedio.iydsj.com", false, 4, (Object) null), "gxapp-vedio.obs.cn-east-3.myhuaweicloud.com", "gxapp-vedio.iydsj.com", false, 4, (Object) null);
            }
        }
        return this.videoPath;
    }

    public /* synthetic */ AiSportRecordEntity(int i, String str, int i2, long j, long j2, long j3, String str2, int i3, long j4, long j5, String str3, boolean z, String str4, String str5, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, j, j2, j3, str2, i3, (i6 & 256) != 0 ? System.currentTimeMillis() : j4, (i6 & 512) != 0 ? -1L : j5, (i6 & 1024) != 0 ? "" : str3, (i6 & 2048) != 0 ? false : z, str4, (i6 & 8192) != 0 ? "" : str5, i4, (i6 & 32768) != 0 ? 0 : i5);
    }
}
