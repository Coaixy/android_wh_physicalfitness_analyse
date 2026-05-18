package com.zjwh.android_wh_physicalfitness.entity.sport;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.google.gson.annotations.SerializedName;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b?\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 Y2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001YB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B¡\u0001\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b¢\u0006\u0002\u0010\u0019J\u0011\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0000H\u0096\u0002J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010D\u001a\u00020\u0007HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010F\u001a\u00020\u0007HÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u000bHÆ\u0003J\t\u0010L\u001a\u00020\tHÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\t\u0010N\u001a\u00020\u0007HÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J¥\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u000bHÆ\u0001J\b\u0010Q\u001a\u00020\u000bH\u0016J\u0013\u0010R\u001a\u00020\t2\b\u0010@\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\u000bHÖ\u0001J\t\u0010U\u001a\u00020\u0013HÖ\u0001J\u0018\u0010V\u001a\u00020W2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u000bH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001b\"\u0004\b*\u0010\u001dR \u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010!R\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010#\"\u0004\b0\u0010%R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010'\"\u0004\b4\u0010)R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R\u001e\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u0010!¨\u0006Z"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "Landroid/os/Parcelable;", "", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "indoorId", "", "complete", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "", "totalStep", "totalTime", "isAfterUpload", MyKey.Sel_MinRunTime, "startTime", "minSteps", Constant.MAP_KEY_UUID, "", "location", "punchedTime", "imageUrl", "timestamp", "imgStatus", "(JZIIIZIJILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JI)V", "getComplete", "()Z", "setComplete", "(Z)V", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getImgStatus", "()I", "setImgStatus", "(I)V", "getIndoorId", "()J", "setIndoorId", "(J)V", "setAfterUpload", "getLocation", "setLocation", "getMinRunTime", "setMinRunTime", "getMinSteps", "setMinSteps", "getPunchedTime", "setPunchedTime", "getStartTime", "setStartTime", "getState", "setState", "getTimestamp", "setTimestamp", "getTotalStep", "setTotalStep", "getTotalTime", "setTotalTime", "getUuid", "setUuid", "compareTo", "other", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "hashCode", "toString", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExerciseRecordBean implements Parcelable, Comparable<ExerciseRecordBean> {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private boolean complete;

    @Nullable
    private String imageUrl;
    private int imgStatus;
    private long indoorId;
    private boolean isAfterUpload;

    @SerializedName(alternate = {a.G0}, value = "location")
    @Nullable
    private String location;
    private int minRunTime;
    private int minSteps;
    private long punchedTime;
    private long startTime;
    private int state;
    private long timestamp;

    @SerializedName(alternate = {"steps"}, value = "totalStep")
    private int totalStep;
    private int totalTime;

    @Nullable
    private String uuid;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<ExerciseRecordBean> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ExerciseRecordBean createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExerciseRecordBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ExerciseRecordBean[] newArray(int size) {
            return new ExerciseRecordBean[size];
        }
    }

    public ExerciseRecordBean() {
        this(0L, false, 0, 0, 0, false, 0, 0L, 0, null, null, 0L, null, 0L, 0, 32767, null);
    }

    /* renamed from: component1, reason: from getter */
    public final long getIndoorId() {
        return this.indoorId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* renamed from: component12, reason: from getter */
    public final long getPunchedTime() {
        return this.punchedTime;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component14, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component15, reason: from getter */
    public final int getImgStatus() {
        return this.imgStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getComplete() {
        return this.complete;
    }

    /* renamed from: component3, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalStep() {
        return this.totalStep;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalTime() {
        return this.totalTime;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsAfterUpload() {
        return this.isAfterUpload;
    }

    /* renamed from: component7, reason: from getter */
    public final int getMinRunTime() {
        return this.minRunTime;
    }

    /* renamed from: component8, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component9, reason: from getter */
    public final int getMinSteps() {
        return this.minSteps;
    }

    @NotNull
    public final ExerciseRecordBean copy(long indoorId, boolean complete, int state, int totalStep, int totalTime, boolean isAfterUpload, int minRunTime, long startTime, int minSteps, @Nullable String uuid, @Nullable String location, long punchedTime, @Nullable String imageUrl, long timestamp, int imgStatus) {
        return new ExerciseRecordBean(indoorId, complete, state, totalStep, totalTime, isAfterUpload, minRunTime, startTime, minSteps, uuid, location, punchedTime, imageUrl, timestamp, imgStatus);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExerciseRecordBean)) {
            return false;
        }
        ExerciseRecordBean exerciseRecordBean = (ExerciseRecordBean) other;
        return this.indoorId == exerciseRecordBean.indoorId && this.complete == exerciseRecordBean.complete && this.state == exerciseRecordBean.state && this.totalStep == exerciseRecordBean.totalStep && this.totalTime == exerciseRecordBean.totalTime && this.isAfterUpload == exerciseRecordBean.isAfterUpload && this.minRunTime == exerciseRecordBean.minRunTime && this.startTime == exerciseRecordBean.startTime && this.minSteps == exerciseRecordBean.minSteps && Intrinsics.areEqual(this.uuid, exerciseRecordBean.uuid) && Intrinsics.areEqual(this.location, exerciseRecordBean.location) && this.punchedTime == exerciseRecordBean.punchedTime && Intrinsics.areEqual(this.imageUrl, exerciseRecordBean.imageUrl) && this.timestamp == exerciseRecordBean.timestamp && this.imgStatus == exerciseRecordBean.imgStatus;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getImgStatus() {
        return this.imgStatus;
    }

    public final long getIndoorId() {
        return this.indoorId;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    public final int getMinRunTime() {
        return this.minRunTime;
    }

    public final int getMinSteps() {
        return this.minSteps;
    }

    public final long getPunchedTime() {
        return this.punchedTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getState() {
        return this.state;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getTotalStep() {
        return this.totalStep;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((Long.hashCode(this.indoorId) * 31) + Boolean.hashCode(this.complete)) * 31) + Integer.hashCode(this.state)) * 31) + Integer.hashCode(this.totalStep)) * 31) + Integer.hashCode(this.totalTime)) * 31) + Boolean.hashCode(this.isAfterUpload)) * 31) + Integer.hashCode(this.minRunTime)) * 31) + Long.hashCode(this.startTime)) * 31) + Integer.hashCode(this.minSteps)) * 31;
        String str = this.uuid;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.location;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.punchedTime)) * 31;
        String str3 = this.imageUrl;
        return ((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.imgStatus);
    }

    public final boolean isAfterUpload() {
        return this.isAfterUpload;
    }

    public final void setAfterUpload(boolean z) {
        this.isAfterUpload = z;
    }

    public final void setComplete(boolean z) {
        this.complete = z;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setImgStatus(int i) {
        this.imgStatus = i;
    }

    public final void setIndoorId(long j) {
        this.indoorId = j;
    }

    public final void setLocation(@Nullable String str) {
        this.location = str;
    }

    public final void setMinRunTime(int i) {
        this.minRunTime = i;
    }

    public final void setMinSteps(int i) {
        this.minSteps = i;
    }

    public final void setPunchedTime(long j) {
        this.punchedTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setTotalStep(int i) {
        this.totalStep = i;
    }

    public final void setTotalTime(int i) {
        this.totalTime = i;
    }

    public final void setUuid(@Nullable String str) {
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "ExerciseRecordBean(indoorId=" + this.indoorId + ", complete=" + this.complete + ", state=" + this.state + ", totalStep=" + this.totalStep + ", totalTime=" + this.totalTime + ", isAfterUpload=" + this.isAfterUpload + ", minRunTime=" + this.minRunTime + ", startTime=" + this.startTime + ", minSteps=" + this.minSteps + ", uuid=" + this.uuid + ", location=" + this.location + ", punchedTime=" + this.punchedTime + ", imageUrl=" + this.imageUrl + ", timestamp=" + this.timestamp + ", imgStatus=" + this.imgStatus + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.indoorId);
        parcel.writeByte(this.complete ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.state);
        parcel.writeInt(this.totalStep);
        parcel.writeInt(this.totalTime);
        parcel.writeByte(this.isAfterUpload ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.minRunTime);
        parcel.writeLong(this.startTime);
        parcel.writeInt(this.minSteps);
        parcel.writeString(this.uuid);
        parcel.writeString(this.location);
        parcel.writeLong(this.punchedTime);
        parcel.writeString(this.imageUrl);
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.imgStatus);
    }

    public ExerciseRecordBean(long j, boolean z, int i, int i2, int i3, boolean z2, int i4, long j2, int i5, @Nullable String str, @Nullable String str2, long j3, @Nullable String str3, long j4, int i6) {
        this.indoorId = j;
        this.complete = z;
        this.state = i;
        this.totalStep = i2;
        this.totalTime = i3;
        this.isAfterUpload = z2;
        this.minRunTime = i4;
        this.startTime = j2;
        this.minSteps = i5;
        this.uuid = str;
        this.location = str2;
        this.punchedTime = j3;
        this.imageUrl = str3;
        this.timestamp = j4;
        this.imgStatus = i6;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ExerciseRecordBean other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j = this.startTime;
        long j2 = other.startTime;
        if (j > j2) {
            return -1;
        }
        return j < j2 ? 1 : 0;
    }

    public /* synthetic */ ExerciseRecordBean(long j, boolean z, int i, int i2, int i3, boolean z2, int i4, long j2, int i5, String str, String str2, long j3, String str3, long j4, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j, (i7 & 2) != 0 ? false : z, (i7 & 4) != 0 ? 0 : i, (i7 & 8) != 0 ? 0 : i2, (i7 & 16) != 0 ? 0 : i3, (i7 & 32) != 0 ? false : z2, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? 0L : j2, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? "" : str, (i7 & 1024) != 0 ? "" : str2, (i7 & 2048) != 0 ? 0L : j3, (i7 & 4096) == 0 ? str3 : "", (i7 & 8192) != 0 ? 0L : j4, (i7 & 16384) == 0 ? i6 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExerciseRecordBean(@NotNull Parcel parcel) {
        this(parcel.readLong(), parcel.readByte() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readByte() != 0, parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
