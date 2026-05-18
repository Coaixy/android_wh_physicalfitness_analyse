package com.zjwh.android_wh_physicalfitness.entity.ai;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.socialize.common.SocializeConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "VideoRecord")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003JE\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\nHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/VideoRecordEntity;", "", "recordId", "", ba.r, "localPath", "remotePath", "timeStamp", "", "uId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "isUploadSuccess", "", "()Z", "setUploadSuccess", "(Z)V", "getLocalPath", "()Ljava/lang/String;", "setLocalPath", "(Ljava/lang/String;)V", "getRecordId", "getRemotePath", "setRemotePath", "getTimeStamp", "()J", "getUId", "()I", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class VideoRecordEntity {
    private boolean isUploadSuccess;

    @ColumnInfo(name = "local_path")
    @NotNull
    private String localPath;

    @ColumnInfo(name = "record_id")
    @NotNull
    private final String recordId;

    @ColumnInfo(name = "remote_path")
    @NotNull
    private String remotePath;

    @ColumnInfo(name = "time_stamp")
    private final long timeStamp;

    @PrimaryKey(autoGenerate = true)
    private final int uId;

    @ColumnInfo(name = SocializeConstants.TENCENT_UID)
    @NotNull
    private final String userId;

    public VideoRecordEntity(@NotNull String recordId, @NotNull String userId, @NotNull String localPath, @NotNull String remotePath, long j, int i) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(remotePath, "remotePath");
        this.recordId = recordId;
        this.userId = userId;
        this.localPath = localPath;
        this.remotePath = remotePath;
        this.timeStamp = j;
        this.uId = i;
    }

    public static /* synthetic */ VideoRecordEntity copy$default(VideoRecordEntity videoRecordEntity, String str, String str2, String str3, String str4, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = videoRecordEntity.recordId;
        }
        if ((i2 & 2) != 0) {
            str2 = videoRecordEntity.userId;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = videoRecordEntity.localPath;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = videoRecordEntity.remotePath;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            j = videoRecordEntity.timeStamp;
        }
        long j2 = j;
        if ((i2 & 32) != 0) {
            i = videoRecordEntity.uId;
        }
        return videoRecordEntity.copy(str, str5, str6, str7, j2, i);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLocalPath() {
        return this.localPath;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRemotePath() {
        return this.remotePath;
    }

    /* renamed from: component5, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* renamed from: component6, reason: from getter */
    public final int getUId() {
        return this.uId;
    }

    @NotNull
    public final VideoRecordEntity copy(@NotNull String recordId, @NotNull String userId, @NotNull String localPath, @NotNull String remotePath, long timeStamp, int uId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(remotePath, "remotePath");
        return new VideoRecordEntity(recordId, userId, localPath, remotePath, timeStamp, uId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoRecordEntity)) {
            return false;
        }
        VideoRecordEntity videoRecordEntity = (VideoRecordEntity) other;
        return Intrinsics.areEqual(this.recordId, videoRecordEntity.recordId) && Intrinsics.areEqual(this.userId, videoRecordEntity.userId) && Intrinsics.areEqual(this.localPath, videoRecordEntity.localPath) && Intrinsics.areEqual(this.remotePath, videoRecordEntity.remotePath) && this.timeStamp == videoRecordEntity.timeStamp && this.uId == videoRecordEntity.uId;
    }

    @NotNull
    public final String getLocalPath() {
        return this.localPath;
    }

    @NotNull
    public final String getRecordId() {
        return this.recordId;
    }

    @NotNull
    public final String getRemotePath() {
        return this.remotePath;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getUId() {
        return this.uId;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((this.recordId.hashCode() * 31) + this.userId.hashCode()) * 31) + this.localPath.hashCode()) * 31) + this.remotePath.hashCode()) * 31) + Long.hashCode(this.timeStamp)) * 31) + Integer.hashCode(this.uId);
    }

    /* renamed from: isUploadSuccess, reason: from getter */
    public final boolean getIsUploadSuccess() {
        return this.isUploadSuccess;
    }

    public final void setLocalPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localPath = str;
    }

    public final void setRemotePath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.remotePath = str;
    }

    public final void setUploadSuccess(boolean z) {
        this.isUploadSuccess = z;
    }

    @NotNull
    public String toString() {
        return "VideoRecordEntity(recordId=" + this.recordId + ", userId=" + this.userId + ", localPath=" + this.localPath + ", remotePath=" + this.remotePath + ", timeStamp=" + this.timeStamp + ", uId=" + this.uId + ")";
    }

    public /* synthetic */ VideoRecordEntity(String str, String str2, String str3, String str4, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, (i2 & 32) != 0 ? 0 : i);
    }
}
