package com.life.humanaction.staisport.entity;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0084\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\t\u0010>\u001a\u00020?HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0016R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010%\"\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001d¨\u0006@"}, d2 = {"Lcom/life/humanaction/staisport/entity/CameraParams;", "", WebViewActivity.SPORT_TYPE, "", "bitmap", "Landroid/graphics/Bitmap;", "detectorType", "cameraFacing", "rotation", "cameraViewWidth", "cameraViewHeight", "drawViewWidth", "drawViewHeight", "isLandSpace", "", "sportType2", "(Ljava/lang/Integer;Landroid/graphics/Bitmap;Ljava/lang/Integer;Ljava/lang/Integer;IIIIIZI)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getCameraFacing", "()Ljava/lang/Integer;", "setCameraFacing", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCameraViewHeight", "()I", "setCameraViewHeight", "(I)V", "getCameraViewWidth", "setCameraViewWidth", "getDetectorType", "getDrawViewHeight", "setDrawViewHeight", "getDrawViewWidth", "setDrawViewWidth", "()Z", "setLandSpace", "(Z)V", "getRotation", "setRotation", "getSportType", "setSportType", "getSportType2", "setSportType2", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Landroid/graphics/Bitmap;Ljava/lang/Integer;Ljava/lang/Integer;IIIIIZI)Lcom/life/humanaction/staisport/entity/CameraParams;", "equals", "other", "hashCode", "toString", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final /* data */ class CameraParams {

    @Nullable
    private Bitmap bitmap;

    @Nullable
    private Integer cameraFacing;
    private int cameraViewHeight;
    private int cameraViewWidth;

    @Nullable
    private final Integer detectorType;
    private int drawViewHeight;
    private int drawViewWidth;
    private boolean isLandSpace;
    private int rotation;

    @Nullable
    private Integer sportType;
    private int sportType2;

    public CameraParams() {
        this(null, null, null, null, 0, 0, 0, 0, 0, false, 0, 2047, null);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getSportType() {
        return this.sportType;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsLandSpace() {
        return this.isLandSpace;
    }

    /* renamed from: component11, reason: from getter */
    public final int getSportType2() {
        return this.sportType2;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getDetectorType() {
        return this.detectorType;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getCameraFacing() {
        return this.cameraFacing;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCameraViewWidth() {
        return this.cameraViewWidth;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCameraViewHeight() {
        return this.cameraViewHeight;
    }

    /* renamed from: component8, reason: from getter */
    public final int getDrawViewWidth() {
        return this.drawViewWidth;
    }

    /* renamed from: component9, reason: from getter */
    public final int getDrawViewHeight() {
        return this.drawViewHeight;
    }

    @NotNull
    public final CameraParams copy(@Nullable Integer sportType, @Nullable Bitmap bitmap, @Nullable Integer detectorType, @Nullable Integer cameraFacing, int rotation, int cameraViewWidth, int cameraViewHeight, int drawViewWidth, int drawViewHeight, boolean isLandSpace, int sportType2) {
        return new CameraParams(sportType, bitmap, detectorType, cameraFacing, rotation, cameraViewWidth, cameraViewHeight, drawViewWidth, drawViewHeight, isLandSpace, sportType2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraParams)) {
            return false;
        }
        CameraParams cameraParams = (CameraParams) other;
        return Intrinsics.areEqual(this.sportType, cameraParams.sportType) && Intrinsics.areEqual(this.bitmap, cameraParams.bitmap) && Intrinsics.areEqual(this.detectorType, cameraParams.detectorType) && Intrinsics.areEqual(this.cameraFacing, cameraParams.cameraFacing) && this.rotation == cameraParams.rotation && this.cameraViewWidth == cameraParams.cameraViewWidth && this.cameraViewHeight == cameraParams.cameraViewHeight && this.drawViewWidth == cameraParams.drawViewWidth && this.drawViewHeight == cameraParams.drawViewHeight && this.isLandSpace == cameraParams.isLandSpace && this.sportType2 == cameraParams.sportType2;
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    public final Integer getCameraFacing() {
        return this.cameraFacing;
    }

    public final int getCameraViewHeight() {
        return this.cameraViewHeight;
    }

    public final int getCameraViewWidth() {
        return this.cameraViewWidth;
    }

    @Nullable
    public final Integer getDetectorType() {
        return this.detectorType;
    }

    public final int getDrawViewHeight() {
        return this.drawViewHeight;
    }

    public final int getDrawViewWidth() {
        return this.drawViewWidth;
    }

    public final int getRotation() {
        return this.rotation;
    }

    @Nullable
    public final Integer getSportType() {
        return this.sportType;
    }

    public final int getSportType2() {
        return this.sportType2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Integer num = this.sportType;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Bitmap bitmap = this.bitmap;
        int hashCode2 = (hashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Integer num2 = this.detectorType;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.cameraFacing;
        int hashCode4 = (((((((((((hashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.cameraViewWidth)) * 31) + Integer.hashCode(this.cameraViewHeight)) * 31) + Integer.hashCode(this.drawViewWidth)) * 31) + Integer.hashCode(this.drawViewHeight)) * 31;
        boolean z = this.isLandSpace;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode4 + i) * 31) + Integer.hashCode(this.sportType2);
    }

    public final boolean isLandSpace() {
        return this.isLandSpace;
    }

    public final void setBitmap(@Nullable Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setCameraFacing(@Nullable Integer num) {
        this.cameraFacing = num;
    }

    public final void setCameraViewHeight(int i) {
        this.cameraViewHeight = i;
    }

    public final void setCameraViewWidth(int i) {
        this.cameraViewWidth = i;
    }

    public final void setDrawViewHeight(int i) {
        this.drawViewHeight = i;
    }

    public final void setDrawViewWidth(int i) {
        this.drawViewWidth = i;
    }

    public final void setLandSpace(boolean z) {
        this.isLandSpace = z;
    }

    public final void setRotation(int i) {
        this.rotation = i;
    }

    public final void setSportType(@Nullable Integer num) {
        this.sportType = num;
    }

    public final void setSportType2(int i) {
        this.sportType2 = i;
    }

    @NotNull
    public String toString() {
        return "CameraParams(sportType=" + this.sportType + ", bitmap=" + this.bitmap + ", detectorType=" + this.detectorType + ", cameraFacing=" + this.cameraFacing + ", rotation=" + this.rotation + ", cameraViewWidth=" + this.cameraViewWidth + ", cameraViewHeight=" + this.cameraViewHeight + ", drawViewWidth=" + this.drawViewWidth + ", drawViewHeight=" + this.drawViewHeight + ", isLandSpace=" + this.isLandSpace + ", sportType2=" + this.sportType2 + ')';
    }

    public CameraParams(@Nullable Integer num, @Nullable Bitmap bitmap, @Nullable Integer num2, @Nullable Integer num3, int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        this.sportType = num;
        this.bitmap = bitmap;
        this.detectorType = num2;
        this.cameraFacing = num3;
        this.rotation = i;
        this.cameraViewWidth = i2;
        this.cameraViewHeight = i3;
        this.drawViewWidth = i4;
        this.drawViewHeight = i5;
        this.isLandSpace = z;
        this.sportType2 = i6;
    }

    public /* synthetic */ CameraParams(Integer num, Bitmap bitmap, Integer num2, Integer num3, int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : num, (i7 & 2) == 0 ? bitmap : null, (i7 & 4) != 0 ? 1 : num2, (i7 & 8) != 0 ? 0 : num3, (i7 & 16) != 0 ? 0 : i, (i7 & 32) != 0 ? 0 : i2, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? false : z, (i7 & 1024) == 0 ? i6 : 0);
    }
}
