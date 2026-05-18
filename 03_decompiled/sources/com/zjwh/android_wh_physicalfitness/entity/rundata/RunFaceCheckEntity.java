package com.zjwh.android_wh_physicalfitness.entity.rundata;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.socialize.common.SocializeConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "runFaceCheck")
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b9\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0002\u0010\u0014J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u008f\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0007HÆ\u0001J\u0013\u0010E\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007J\t\u0010H\u001a\u00020\u0003HÖ\u0001J\t\u0010I\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u001e\u0010\u0011\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010.R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R\u001e\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010$\"\u0004\b4\u0010&R\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001e\"\u0004\b6\u0010 ¨\u0006J"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunFaceCheckEntity;", "Ljava/io/Serializable;", "runRecordId", "", "flag", "", "imageUrl", "", "timestamp", "distance", "", "message", "checkStatus", "", ba.r, "type", "failureReason", "serverCheckStatus", "verifyType", Constant.MAP_KEY_UUID, "(IJLjava/lang/String;JFLjava/lang/String;ZIIIZILjava/lang/String;)V", "getCheckStatus", "()Z", "setCheckStatus", "(Z)V", "getDistance", "()F", "setDistance", "(F)V", "getFailureReason", "()I", "setFailureReason", "(I)V", "getFlag", "()J", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getRunRecordId", "getServerCheckStatus", "setServerCheckStatus", "getTimestamp", "setTimestamp", "(J)V", "getType", "setType", "getUserId", "setUserId", "getUuid", "setUuid", "getVerifyType", "setVerifyType", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunFaceCheckEntity implements Serializable {

    @ColumnInfo(name = "checkStatus")
    private boolean checkStatus;

    @ColumnInfo(name = "distance")
    private float distance;

    @ColumnInfo(name = "failure_reason")
    private int failureReason;

    @ColumnInfo(name = "flag")
    private final long flag;

    @ColumnInfo(name = "imageUrl")
    @Nullable
    private String imageUrl;

    @ColumnInfo(name = "message")
    @Nullable
    private String message;

    @PrimaryKey(autoGenerate = true)
    private final int runRecordId;

    @ColumnInfo(name = "server_check_status")
    private boolean serverCheckStatus;

    @ColumnInfo(name = "timestamp")
    private long timestamp;

    @ColumnInfo(name = "type")
    private int type;

    @ColumnInfo(name = SocializeConstants.TENCENT_UID)
    private int userId;

    @ColumnInfo(name = Constant.MAP_KEY_UUID)
    @NotNull
    private String uuid;

    @ColumnInfo(name = "verifyType")
    private int verifyType;

    public RunFaceCheckEntity(int i, long j, @Nullable String str, long j2, float f, @Nullable String str2, boolean z, int i2, int i3, int i4, boolean z2, int i5, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.runRecordId = i;
        this.flag = j;
        this.imageUrl = str;
        this.timestamp = j2;
        this.distance = f;
        this.message = str2;
        this.checkStatus = z;
        this.userId = i2;
        this.type = i3;
        this.failureReason = i4;
        this.serverCheckStatus = z2;
        this.verifyType = i5;
        this.uuid = uuid;
    }

    /* renamed from: component1, reason: from getter */
    public final int getRunRecordId() {
        return this.runRecordId;
    }

    /* renamed from: component10, reason: from getter */
    public final int getFailureReason() {
        return this.failureReason;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getServerCheckStatus() {
        return this.serverCheckStatus;
    }

    /* renamed from: component12, reason: from getter */
    public final int getVerifyType() {
        return this.verifyType;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* renamed from: component2, reason: from getter */
    public final long getFlag() {
        return this.flag;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component5, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCheckStatus() {
        return this.checkStatus;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* renamed from: component9, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final RunFaceCheckEntity copy(int runRecordId, long flag, @Nullable String imageUrl, long timestamp, float distance, @Nullable String message, boolean checkStatus, int userId, int type, int failureReason, boolean serverCheckStatus, int verifyType, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new RunFaceCheckEntity(runRecordId, flag, imageUrl, timestamp, distance, message, checkStatus, userId, type, failureReason, serverCheckStatus, verifyType, uuid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunFaceCheckEntity)) {
            return false;
        }
        RunFaceCheckEntity runFaceCheckEntity = (RunFaceCheckEntity) other;
        return this.runRecordId == runFaceCheckEntity.runRecordId && this.flag == runFaceCheckEntity.flag && Intrinsics.areEqual(this.imageUrl, runFaceCheckEntity.imageUrl) && this.timestamp == runFaceCheckEntity.timestamp && Float.compare(this.distance, runFaceCheckEntity.distance) == 0 && Intrinsics.areEqual(this.message, runFaceCheckEntity.message) && this.checkStatus == runFaceCheckEntity.checkStatus && this.userId == runFaceCheckEntity.userId && this.type == runFaceCheckEntity.type && this.failureReason == runFaceCheckEntity.failureReason && this.serverCheckStatus == runFaceCheckEntity.serverCheckStatus && this.verifyType == runFaceCheckEntity.verifyType && Intrinsics.areEqual(this.uuid, runFaceCheckEntity.uuid);
    }

    public final boolean getCheckStatus() {
        return this.checkStatus;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final int getFailureReason() {
        return this.failureReason;
    }

    public final long getFlag() {
        return this.flag;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final int getRunRecordId() {
        return this.runRecordId;
    }

    public final boolean getServerCheckStatus() {
        return this.serverCheckStatus;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getVerifyType() {
        return this.verifyType;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.runRecordId) * 31) + Long.hashCode(this.flag)) * 31;
        String str = this.imageUrl;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31) + Float.hashCode(this.distance)) * 31;
        String str2 = this.message;
        return ((((((((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.checkStatus)) * 31) + Integer.hashCode(this.userId)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.failureReason)) * 31) + Boolean.hashCode(this.serverCheckStatus)) * 31) + Integer.hashCode(this.verifyType)) * 31) + this.uuid.hashCode();
    }

    public final void setCheckStatus(boolean z) {
        this.checkStatus = z;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final void setFailureReason(int i) {
        this.failureReason = i;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    public final void setServerCheckStatus(boolean z) {
        this.serverCheckStatus = z;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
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

    public final void setVerifyType(int i) {
        this.verifyType = i;
    }

    @NotNull
    public String toString() {
        return "RunFaceCheckEntity(runRecordId=" + this.runRecordId + ", flag=" + this.flag + ", imageUrl=" + this.imageUrl + ", timestamp=" + this.timestamp + ", distance=" + this.distance + ", message=" + this.message + ", checkStatus=" + this.checkStatus + ", userId=" + this.userId + ", type=" + this.type + ", failureReason=" + this.failureReason + ", serverCheckStatus=" + this.serverCheckStatus + ", verifyType=" + this.verifyType + ", uuid=" + this.uuid + ")";
    }

    @Nullable
    /* renamed from: getFailureReason, reason: collision with other method in class */
    public final String m853getFailureReason() {
        switch (this.failureReason) {
            case 1:
                return "结果：不通过\n(网络异常)";
            case 2:
                return "结果：不通过\n(接口连接超时)";
            case 3:
                return "结果：不通过\n(后台返回错误)";
            case 4:
                return "结果：不通过\n(倒计时结束)";
            case 5:
                return "结果：不通过\n(图片压缩失败)";
            case 6:
                return "结果：不通过\n(人脸验证失败)";
            case 7:
                return "结果：不通过\n(人脸生成失败)";
            case 8:
                return "结果：不通过\n(相机打开失败)";
            case 9:
                return "结果：不通过\n(参数校验不成功)";
            case 10:
                return "结果：不通过\n(跑步开始前支付宝认证查询超时)";
            default:
                return null;
        }
    }

    public /* synthetic */ RunFaceCheckEntity(int i, long j, String str, long j2, float f, String str2, boolean z, int i2, int i3, int i4, boolean z2, int i5, String str3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, j, (i6 & 4) != 0 ? "" : str, (i6 & 8) != 0 ? 0L : j2, (i6 & 16) != 0 ? 0.0f : f, (i6 & 32) != 0 ? "" : str2, (i6 & 64) != 0 ? false : z, i2, i3, (i6 & 512) != 0 ? 0 : i4, (i6 & 1024) != 0 ? false : z2, i5, (i6 & 4096) != 0 ? "" : str3);
    }
}
