package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BodyDetect;", "", "image", "", "image_type", "face_field", "max_face_num", "", "face_type", "liveness_control", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getFace_type", "()Ljava/lang/String;", "getImage", "setImage", "(Ljava/lang/String;)V", "getImage_type", "setImage_type", "getLiveness_control", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BodyDetect {

    @NotNull
    private final String face_field;

    @NotNull
    private final String face_type;

    @Nullable
    private String image;

    @Nullable
    private String image_type;

    @NotNull
    private final String liveness_control;
    private final int max_face_num;

    public BodyDetect() {
        this(null, null, null, 0, null, null, 63, null);
    }

    /* renamed from: component3, reason: from getter */
    private final String getFace_field() {
        return this.face_field;
    }

    /* renamed from: component4, reason: from getter */
    private final int getMax_face_num() {
        return this.max_face_num;
    }

    public static /* synthetic */ BodyDetect copy$default(BodyDetect bodyDetect, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bodyDetect.image;
        }
        if ((i2 & 2) != 0) {
            str2 = bodyDetect.image_type;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = bodyDetect.face_field;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            i = bodyDetect.max_face_num;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = bodyDetect.face_type;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            str5 = bodyDetect.liveness_control;
        }
        return bodyDetect.copy(str, str6, str7, i3, str8, str5);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getImage_type() {
        return this.image_type;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getFace_type() {
        return this.face_type;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getLiveness_control() {
        return this.liveness_control;
    }

    @NotNull
    public final BodyDetect copy(@Nullable String image, @Nullable String image_type, @NotNull String face_field, int max_face_num, @NotNull String face_type, @NotNull String liveness_control) {
        Intrinsics.checkNotNullParameter(face_field, "face_field");
        Intrinsics.checkNotNullParameter(face_type, "face_type");
        Intrinsics.checkNotNullParameter(liveness_control, "liveness_control");
        return new BodyDetect(image, image_type, face_field, max_face_num, face_type, liveness_control);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BodyDetect)) {
            return false;
        }
        BodyDetect bodyDetect = (BodyDetect) other;
        return Intrinsics.areEqual(this.image, bodyDetect.image) && Intrinsics.areEqual(this.image_type, bodyDetect.image_type) && Intrinsics.areEqual(this.face_field, bodyDetect.face_field) && this.max_face_num == bodyDetect.max_face_num && Intrinsics.areEqual(this.face_type, bodyDetect.face_type) && Intrinsics.areEqual(this.liveness_control, bodyDetect.liveness_control);
    }

    @NotNull
    public final String getFace_type() {
        return this.face_type;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getImage_type() {
        return this.image_type;
    }

    @NotNull
    public final String getLiveness_control() {
        return this.liveness_control;
    }

    public int hashCode() {
        String str = this.image;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image_type;
        return ((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.face_field.hashCode()) * 31) + Integer.hashCode(this.max_face_num)) * 31) + this.face_type.hashCode()) * 31) + this.liveness_control.hashCode();
    }

    public final void setImage(@Nullable String str) {
        this.image = str;
    }

    public final void setImage_type(@Nullable String str) {
        this.image_type = str;
    }

    @NotNull
    public String toString() {
        return "BodyDetect(image=" + this.image + ", image_type=" + this.image_type + ", face_field=" + this.face_field + ", max_face_num=" + this.max_face_num + ", face_type=" + this.face_type + ", liveness_control=" + this.liveness_control + ")";
    }

    public BodyDetect(@Nullable String str, @Nullable String str2, @NotNull String face_field, int i, @NotNull String face_type, @NotNull String liveness_control) {
        Intrinsics.checkNotNullParameter(face_field, "face_field");
        Intrinsics.checkNotNullParameter(face_type, "face_type");
        Intrinsics.checkNotNullParameter(liveness_control, "liveness_control");
        this.image = str;
        this.image_type = str2;
        this.face_field = face_field;
        this.max_face_num = i;
        this.face_type = face_type;
        this.liveness_control = liveness_control;
    }

    public /* synthetic */ BodyDetect(String str, String str2, String str3, int i, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) == 0 ? str2 : null, (i2 & 4) != 0 ? "quality,eye_status,mask,spoofing" : str3, (i2 & 8) != 0 ? 5 : i, (i2 & 16) != 0 ? "LIVE" : str4, (i2 & 32) != 0 ? "NONE" : str5);
    }
}
