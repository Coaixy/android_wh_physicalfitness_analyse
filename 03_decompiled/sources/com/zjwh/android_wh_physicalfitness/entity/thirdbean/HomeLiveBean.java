package com.zjwh.android_wh_physicalfitness.entity.thirdbean;

import com.heytap.mcssdk.constant.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000f¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/thirdbean/HomeLiveBean;", "", "id", "", "video_title", "", "cover", b.s, "is_living", "teacher", "teacher_head", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getCover", "()Ljava/lang/String;", "setCover", "(Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "set_living", "getStartDate", "setStartDate", "getTeacher", "setTeacher", "getTeacher_head", "setTeacher_head", "getVideo_title", "setVideo_title", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeLiveBean {

    @NotNull
    private String cover;
    private int id;
    private int is_living;
    private int startDate;

    @NotNull
    private String teacher;

    @NotNull
    private String teacher_head;

    @NotNull
    private String video_title;

    public HomeLiveBean(int i, @NotNull String video_title, @NotNull String cover, int i2, int i3, @NotNull String teacher, @NotNull String teacher_head) {
        Intrinsics.checkNotNullParameter(video_title, "video_title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(teacher, "teacher");
        Intrinsics.checkNotNullParameter(teacher_head, "teacher_head");
        this.id = i;
        this.video_title = video_title;
        this.cover = cover;
        this.startDate = i2;
        this.is_living = i3;
        this.teacher = teacher;
        this.teacher_head = teacher_head;
    }

    public static /* synthetic */ HomeLiveBean copy$default(HomeLiveBean homeLiveBean, int i, String str, String str2, int i2, int i3, String str3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = homeLiveBean.id;
        }
        if ((i4 & 2) != 0) {
            str = homeLiveBean.video_title;
        }
        String str5 = str;
        if ((i4 & 4) != 0) {
            str2 = homeLiveBean.cover;
        }
        String str6 = str2;
        if ((i4 & 8) != 0) {
            i2 = homeLiveBean.startDate;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = homeLiveBean.is_living;
        }
        int i6 = i3;
        if ((i4 & 32) != 0) {
            str3 = homeLiveBean.teacher;
        }
        String str7 = str3;
        if ((i4 & 64) != 0) {
            str4 = homeLiveBean.teacher_head;
        }
        return homeLiveBean.copy(i, str5, str6, i5, i6, str7, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVideo_title() {
        return this.video_title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStartDate() {
        return this.startDate;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIs_living() {
        return this.is_living;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTeacher() {
        return this.teacher;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTeacher_head() {
        return this.teacher_head;
    }

    @NotNull
    public final HomeLiveBean copy(int id, @NotNull String video_title, @NotNull String cover, int startDate, int is_living, @NotNull String teacher, @NotNull String teacher_head) {
        Intrinsics.checkNotNullParameter(video_title, "video_title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(teacher, "teacher");
        Intrinsics.checkNotNullParameter(teacher_head, "teacher_head");
        return new HomeLiveBean(id, video_title, cover, startDate, is_living, teacher, teacher_head);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeLiveBean)) {
            return false;
        }
        HomeLiveBean homeLiveBean = (HomeLiveBean) other;
        return this.id == homeLiveBean.id && Intrinsics.areEqual(this.video_title, homeLiveBean.video_title) && Intrinsics.areEqual(this.cover, homeLiveBean.cover) && this.startDate == homeLiveBean.startDate && this.is_living == homeLiveBean.is_living && Intrinsics.areEqual(this.teacher, homeLiveBean.teacher) && Intrinsics.areEqual(this.teacher_head, homeLiveBean.teacher_head);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getTeacher() {
        return this.teacher;
    }

    @NotNull
    public final String getTeacher_head() {
        return this.teacher_head;
    }

    @NotNull
    public final String getVideo_title() {
        return this.video_title;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.video_title.hashCode()) * 31) + this.cover.hashCode()) * 31) + Integer.hashCode(this.startDate)) * 31) + Integer.hashCode(this.is_living)) * 31) + this.teacher.hashCode()) * 31) + this.teacher_head.hashCode();
    }

    public final int is_living() {
        return this.is_living;
    }

    public final void setCover(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setStartDate(int i) {
        this.startDate = i;
    }

    public final void setTeacher(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teacher = str;
    }

    public final void setTeacher_head(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teacher_head = str;
    }

    public final void setVideo_title(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.video_title = str;
    }

    public final void set_living(int i) {
        this.is_living = i;
    }

    @NotNull
    public String toString() {
        return "HomeLiveBean(id=" + this.id + ", video_title=" + this.video_title + ", cover=" + this.cover + ", startDate=" + this.startDate + ", is_living=" + this.is_living + ", teacher=" + this.teacher + ", teacher_head=" + this.teacher_head + ")";
    }
}
