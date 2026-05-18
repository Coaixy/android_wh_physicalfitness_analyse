package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0002\u0010\u000eJ\u0011\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0000H\u0096\u0002J\t\u00106\u001a\u00020\u0004HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0004HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\u0004HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J[\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010?\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\tHÖ\u0001J\u0006\u0010B\u001a\u00020\u001cJ\u000e\u0010C\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020\u0004J\t\u0010E\u001a\u00020\u0006HÖ\u0001J\u000e\u0010F\u001a\n G*\u0004\u0018\u00010\u00060\u0006R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\"\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010*R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011¨\u0006H"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "Ljava/io/Serializable;", "", "score", "", "name", "", "id", "type", "", "scoreDate", "mediaUrl", "record", "status", "(JLjava/lang/String;JIJLjava/lang/String;II)V", "customFrequency", "getCustomFrequency", "()I", "setCustomFrequency", "(I)V", "customScoreDate", "getCustomScoreDate", "()Ljava/lang/String;", "setCustomScoreDate", "(Ljava/lang/String;)V", "getId", "()J", "isFromSql", "", "()Z", "setFromSql", "(Z)V", "isSending", "setSending", "isUploadComplete", "setUploadComplete", "getMediaUrl", "getName", "getRecord", "setRecord", "getScore", "setScore", "(J)V", "getScoreDate", "sqlDataModel", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "getSqlDataModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "setSqlDataModel", "(Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;)V", "getStatus", "getType", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "hashCode", "isShow", "isThisDay", "guideTimeStamp", "toString", "todayFormat", "kotlin.jvm.PlatformType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordListEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RecordInfo implements Serializable, Comparable<RecordInfo> {
    private int customFrequency;

    @NotNull
    private String customScoreDate;
    private final long id;
    private boolean isFromSql;
    private boolean isSending;
    private boolean isUploadComplete;

    @Nullable
    private final String mediaUrl;

    @NotNull
    private final String name;
    private int record;
    private long score;
    private final long scoreDate;

    @Nullable
    private AiSportRecordEntity sqlDataModel;
    private final int status;
    private final int type;

    public RecordInfo(long j, @NotNull String name, long j2, int i, long j3, @Nullable String str, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.score = j;
        this.name = name;
        this.id = j2;
        this.type = i;
        this.scoreDate = j3;
        this.mediaUrl = str;
        this.record = i2;
        this.status = i3;
        this.customScoreDate = "";
        this.customFrequency = 1;
    }

    /* renamed from: component1, reason: from getter */
    public final long getScore() {
        return this.score;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final long getScoreDate() {
        return this.scoreDate;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getRecord() {
        return this.record;
    }

    /* renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final RecordInfo copy(long score, @NotNull String name, long id, int type, long scoreDate, @Nullable String mediaUrl, int record, int status) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RecordInfo(score, name, id, type, scoreDate, mediaUrl, record, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordInfo)) {
            return false;
        }
        RecordInfo recordInfo = (RecordInfo) other;
        return this.score == recordInfo.score && Intrinsics.areEqual(this.name, recordInfo.name) && this.id == recordInfo.id && this.type == recordInfo.type && this.scoreDate == recordInfo.scoreDate && Intrinsics.areEqual(this.mediaUrl, recordInfo.mediaUrl) && this.record == recordInfo.record && this.status == recordInfo.status;
    }

    public final int getCustomFrequency() {
        return this.customFrequency;
    }

    @NotNull
    public final String getCustomScoreDate() {
        return this.customScoreDate;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getRecord() {
        return this.record;
    }

    public final long getScore() {
        return this.score;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    @Nullable
    public final AiSportRecordEntity getSqlDataModel() {
        return this.sqlDataModel;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((((((((Long.hashCode(this.score) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.id)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.scoreDate)) * 31;
        String str = this.mediaUrl;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.record)) * 31) + Integer.hashCode(this.status);
    }

    /* renamed from: isFromSql, reason: from getter */
    public final boolean getIsFromSql() {
        return this.isFromSql;
    }

    /* renamed from: isSending, reason: from getter */
    public final boolean getIsSending() {
        return this.isSending;
    }

    public final boolean isShow() {
        return this.status == 1;
    }

    public final boolean isThisDay(long guideTimeStamp) {
        return DateUtil.INSTANCE.isSameDay(guideTimeStamp, this.scoreDate);
    }

    /* renamed from: isUploadComplete, reason: from getter */
    public final boolean getIsUploadComplete() {
        return this.isUploadComplete;
    }

    public final void setCustomFrequency(int i) {
        this.customFrequency = i;
    }

    public final void setCustomScoreDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customScoreDate = str;
    }

    public final void setFromSql(boolean z) {
        this.isFromSql = z;
    }

    public final void setRecord(int i) {
        this.record = i;
    }

    public final void setScore(long j) {
        this.score = j;
    }

    public final void setSending(boolean z) {
        this.isSending = z;
    }

    public final void setSqlDataModel(@Nullable AiSportRecordEntity aiSportRecordEntity) {
        this.sqlDataModel = aiSportRecordEntity;
    }

    public final void setUploadComplete(boolean z) {
        this.isUploadComplete = z;
    }

    @NotNull
    public String toString() {
        return "RecordInfo(score=" + this.score + ", name=" + this.name + ", id=" + this.id + ", type=" + this.type + ", scoreDate=" + this.scoreDate + ", mediaUrl=" + this.mediaUrl + ", record=" + this.record + ", status=" + this.status + ")";
    }

    public final String todayFormat() {
        return DateUtil.INSTANCE.getYYMMSSStyle1().format(Long.valueOf(this.scoreDate));
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull RecordInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComparisonsKt.compareValues(Long.valueOf(this.scoreDate), Long.valueOf(other.scoreDate));
    }

    public /* synthetic */ RecordInfo(long j, String str, long j2, int i, long j3, String str2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, j2, i, j3, (i4 & 32) != 0 ? null : str2, i2, i3);
    }
}
