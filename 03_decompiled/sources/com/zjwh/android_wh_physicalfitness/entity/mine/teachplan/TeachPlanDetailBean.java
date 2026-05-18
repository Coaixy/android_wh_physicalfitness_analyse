package com.zjwh.android_wh_physicalfitness.entity.mine.teachplan;

import com.huawei.openalliance.ad.constant.ba;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Jm\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\fHÖ\u0001R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0016\"\u0004\b!\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanDetailBean;", "", "id", "", ba.D, "mid", "classIndex", "isDeleted", "createdTime", "", "modifiedTime", "programText", "", "attachments", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanDetailListBean;", "(IIIIIJJLjava/lang/String;Ljava/util/List;)V", "getAttachments", "()Ljava/util/List;", "setAttachments", "(Ljava/util/List;)V", "getCid", "()I", "setCid", "(I)V", "getClassIndex", "setClassIndex", "getCreatedTime", "()J", "setCreatedTime", "(J)V", "getId", "setId", "setDeleted", "getMid", "setMid", "getModifiedTime", "setModifiedTime", "getProgramText", "()Ljava/lang/String;", "setProgramText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TeachPlanDetailBean {

    @Nullable
    private List<TeachPlanDetailListBean> attachments;
    private int cid;
    private int classIndex;
    private long createdTime;
    private int id;
    private int isDeleted;
    private int mid;
    private long modifiedTime;

    @Nullable
    private String programText;

    public TeachPlanDetailBean() {
        this(0, 0, 0, 0, 0, 0L, 0L, null, null, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCid() {
        return this.cid;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMid() {
        return this.mid;
    }

    /* renamed from: component4, reason: from getter */
    public final int getClassIndex() {
        return this.classIndex;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIsDeleted() {
        return this.isDeleted;
    }

    /* renamed from: component6, reason: from getter */
    public final long getCreatedTime() {
        return this.createdTime;
    }

    /* renamed from: component7, reason: from getter */
    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getProgramText() {
        return this.programText;
    }

    @Nullable
    public final List<TeachPlanDetailListBean> component9() {
        return this.attachments;
    }

    @NotNull
    public final TeachPlanDetailBean copy(int id, int cid, int mid, int classIndex, int isDeleted, long createdTime, long modifiedTime, @Nullable String programText, @Nullable List<TeachPlanDetailListBean> attachments) {
        return new TeachPlanDetailBean(id, cid, mid, classIndex, isDeleted, createdTime, modifiedTime, programText, attachments);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachPlanDetailBean)) {
            return false;
        }
        TeachPlanDetailBean teachPlanDetailBean = (TeachPlanDetailBean) other;
        return this.id == teachPlanDetailBean.id && this.cid == teachPlanDetailBean.cid && this.mid == teachPlanDetailBean.mid && this.classIndex == teachPlanDetailBean.classIndex && this.isDeleted == teachPlanDetailBean.isDeleted && this.createdTime == teachPlanDetailBean.createdTime && this.modifiedTime == teachPlanDetailBean.modifiedTime && Intrinsics.areEqual(this.programText, teachPlanDetailBean.programText) && Intrinsics.areEqual(this.attachments, teachPlanDetailBean.attachments);
    }

    @Nullable
    public final List<TeachPlanDetailListBean> getAttachments() {
        return this.attachments;
    }

    public final int getCid() {
        return this.cid;
    }

    public final int getClassIndex() {
        return this.classIndex;
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final int getId() {
        return this.id;
    }

    public final int getMid() {
        return this.mid;
    }

    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    @Nullable
    public final String getProgramText() {
        return this.programText;
    }

    public int hashCode() {
        int hashCode = ((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.cid)) * 31) + Integer.hashCode(this.mid)) * 31) + Integer.hashCode(this.classIndex)) * 31) + Integer.hashCode(this.isDeleted)) * 31) + Long.hashCode(this.createdTime)) * 31) + Long.hashCode(this.modifiedTime)) * 31;
        String str = this.programText;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TeachPlanDetailListBean> list = this.attachments;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final int isDeleted() {
        return this.isDeleted;
    }

    public final void setAttachments(@Nullable List<TeachPlanDetailListBean> list) {
        this.attachments = list;
    }

    public final void setCid(int i) {
        this.cid = i;
    }

    public final void setClassIndex(int i) {
        this.classIndex = i;
    }

    public final void setCreatedTime(long j) {
        this.createdTime = j;
    }

    public final void setDeleted(int i) {
        this.isDeleted = i;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setMid(int i) {
        this.mid = i;
    }

    public final void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public final void setProgramText(@Nullable String str) {
        this.programText = str;
    }

    @NotNull
    public String toString() {
        return "TeachPlanDetailBean(id=" + this.id + ", cid=" + this.cid + ", mid=" + this.mid + ", classIndex=" + this.classIndex + ", isDeleted=" + this.isDeleted + ", createdTime=" + this.createdTime + ", modifiedTime=" + this.modifiedTime + ", programText=" + this.programText + ", attachments=" + this.attachments + ")";
    }

    public TeachPlanDetailBean(int i, int i2, int i3, int i4, int i5, long j, long j2, @Nullable String str, @Nullable List<TeachPlanDetailListBean> list) {
        this.id = i;
        this.cid = i2;
        this.mid = i3;
        this.classIndex = i4;
        this.isDeleted = i5;
        this.createdTime = j;
        this.modifiedTime = j2;
        this.programText = str;
        this.attachments = list;
    }

    public /* synthetic */ TeachPlanDetailBean(int i, int i2, int i3, int i4, int i5, long j, long j2, String str, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) == 0 ? i5 : 0, (i6 & 32) != 0 ? 0L : j, (i6 & 64) == 0 ? j2 : 0L, (i6 & 128) != 0 ? "" : str, (i6 & 256) != 0 ? null : list);
    }
}
