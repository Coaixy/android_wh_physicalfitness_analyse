package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.huawei.openalliance.ad.constant.ba;
import com.vivo.push.PushClientConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/ChooseCourseEvt;", "", ba.D, "", PushClientConstants.TAG_CLASS_NAME, "", "mid", "teacherName", "(ILjava/lang/String;ILjava/lang/String;)V", "getCid", "()I", "setCid", "(I)V", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "getMid", "setMid", "getTeacherName", "setTeacherName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ChooseCourseEvt {
    private int cid;

    @Nullable
    private String className;
    private int mid;

    @Nullable
    private String teacherName;

    public ChooseCourseEvt(int i, @Nullable String str, int i2, @Nullable String str2) {
        this.cid = i;
        this.className = str;
        this.mid = i2;
        this.teacherName = str2;
    }

    public static /* synthetic */ ChooseCourseEvt copy$default(ChooseCourseEvt chooseCourseEvt, int i, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = chooseCourseEvt.cid;
        }
        if ((i3 & 2) != 0) {
            str = chooseCourseEvt.className;
        }
        if ((i3 & 4) != 0) {
            i2 = chooseCourseEvt.mid;
        }
        if ((i3 & 8) != 0) {
            str2 = chooseCourseEvt.teacherName;
        }
        return chooseCourseEvt.copy(i, str, i2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCid() {
        return this.cid;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMid() {
        return this.mid;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getTeacherName() {
        return this.teacherName;
    }

    @NotNull
    public final ChooseCourseEvt copy(int cid, @Nullable String className, int mid, @Nullable String teacherName) {
        return new ChooseCourseEvt(cid, className, mid, teacherName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChooseCourseEvt)) {
            return false;
        }
        ChooseCourseEvt chooseCourseEvt = (ChooseCourseEvt) other;
        return this.cid == chooseCourseEvt.cid && Intrinsics.areEqual(this.className, chooseCourseEvt.className) && this.mid == chooseCourseEvt.mid && Intrinsics.areEqual(this.teacherName, chooseCourseEvt.teacherName);
    }

    public final int getCid() {
        return this.cid;
    }

    @Nullable
    public final String getClassName() {
        return this.className;
    }

    public final int getMid() {
        return this.mid;
    }

    @Nullable
    public final String getTeacherName() {
        return this.teacherName;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.cid) * 31;
        String str = this.className;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.mid)) * 31;
        String str2 = this.teacherName;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCid(int i) {
        this.cid = i;
    }

    public final void setClassName(@Nullable String str) {
        this.className = str;
    }

    public final void setMid(int i) {
        this.mid = i;
    }

    public final void setTeacherName(@Nullable String str) {
        this.teacherName = str;
    }

    @NotNull
    public String toString() {
        return "ChooseCourseEvt(cid=" + this.cid + ", className=" + this.className + ", mid=" + this.mid + ", teacherName=" + this.teacherName + ")";
    }

    public /* synthetic */ ChooseCourseEvt(int i, String str, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, (i3 & 4) != 0 ? 0 : i2, str2);
    }
}
