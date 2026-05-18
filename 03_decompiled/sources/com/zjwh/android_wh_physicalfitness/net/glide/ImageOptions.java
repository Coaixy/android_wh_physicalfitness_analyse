package com.zjwh.android_wh_physicalfitness.net.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\u001a\u0010)\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u001a\u0010,\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u0010\u0019R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010@\"\u0004\bD\u0010BR\u001a\u0010E\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010@\"\u0004\bF\u0010BR\u001c\u0010G\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010#\"\u0004\bI\u0010%R\u001a\u0010J\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0006\"\u0004\bL\u0010\bR\u001a\u0010M\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR\u001a\u0010P\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010V\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageOptions;", "", "()V", "borderColor", "", "getBorderColor", "()I", "setBorderColor", "(I)V", "borderColors", "", "getBorderColors", "()[I", "setBorderColors", "([I)V", "borderRound", "getBorderRound", "setBorderRound", "borderWidth", "getBorderWidth", "setBorderWidth", "context", "getContext", "()Ljava/lang/Object;", "setContext", "(Ljava/lang/Object;)V", "diskCacheStrategy", "Lcom/bumptech/glide/load/engine/DiskCacheStrategy;", "getDiskCacheStrategy", "()Lcom/bumptech/glide/load/engine/DiskCacheStrategy;", "setDiskCacheStrategy", "(Lcom/bumptech/glide/load/engine/DiskCacheStrategy;)V", "errorDrawableRes", "Landroid/graphics/drawable/Drawable;", "getErrorDrawableRes", "()Landroid/graphics/drawable/Drawable;", "setErrorDrawableRes", "(Landroid/graphics/drawable/Drawable;)V", "errorRes", "getErrorRes", "setErrorRes", "gsBlur", "getGsBlur", "setGsBlur", "gsEnlarge", "getGsEnlarge", "setGsEnlarge", "imageCallBack", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCallBack;", "getImageCallBack", "()Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCallBack;", "setImageCallBack", "(Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCallBack;)V", "imagePath", "getImagePath", "setImagePath", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "isCenterCrop", "", "()Z", "setCenterCrop", "(Z)V", "isCircleCrop", "setCircleCrop", "isConstrain", "setConstrain", "placeholderDrawableRes", "getPlaceholderDrawableRes", "setPlaceholderDrawableRes", "placeholderRes", "getPlaceholderRes", "setPlaceholderRes", "round", "getRound", "setRound", "roundType", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;", "getRoundType", "()Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;", "setRoundType", "(Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;)V", "transform", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "getTransform", "()Lcom/bumptech/glide/load/Transformation;", "setTransform", "(Lcom/bumptech/glide/load/Transformation;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageOptions {
    private int borderRound;

    @Nullable
    private Object context;

    @Nullable
    private Drawable errorDrawableRes;

    @Nullable
    private ImageCallBack imageCallBack;

    @Nullable
    private Object imagePath;

    @Nullable
    private ImageView imageView;
    private boolean isCenterCrop;
    private boolean isCircleCrop;
    private boolean isConstrain;

    @Nullable
    private Drawable placeholderDrawableRes;

    @Nullable
    private Transformation<Bitmap> transform;
    private int placeholderRes = -1;
    private int errorRes = -1;
    private int gsBlur = -1;
    private int gsEnlarge = 10;
    private int round = -1;

    @NotNull
    private ImageCornerType roundType = ImageCornerType.ALL;
    private int borderWidth = -1;
    private int borderColor = -1;

    @NotNull
    private int[] borderColors = new int[0];

    @Nullable
    private DiskCacheStrategy diskCacheStrategy = DiskCacheStrategy.NONE;

    public final int getBorderColor() {
        return this.borderColor;
    }

    @NotNull
    public final int[] getBorderColors() {
        return this.borderColors;
    }

    public final int getBorderRound() {
        return this.borderRound;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    @Nullable
    public final Object getContext() {
        return this.context;
    }

    @Nullable
    public final DiskCacheStrategy getDiskCacheStrategy() {
        return this.diskCacheStrategy;
    }

    @Nullable
    public final Drawable getErrorDrawableRes() {
        return this.errorDrawableRes;
    }

    public final int getErrorRes() {
        return this.errorRes;
    }

    public final int getGsBlur() {
        return this.gsBlur;
    }

    public final int getGsEnlarge() {
        return this.gsEnlarge;
    }

    @Nullable
    public final ImageCallBack getImageCallBack() {
        return this.imageCallBack;
    }

    @Nullable
    public final Object getImagePath() {
        return this.imagePath;
    }

    @Nullable
    public final ImageView getImageView() {
        return this.imageView;
    }

    @Nullable
    public final Drawable getPlaceholderDrawableRes() {
        return this.placeholderDrawableRes;
    }

    public final int getPlaceholderRes() {
        return this.placeholderRes;
    }

    public final int getRound() {
        return this.round;
    }

    @NotNull
    public final ImageCornerType getRoundType() {
        return this.roundType;
    }

    @Nullable
    public final Transformation<Bitmap> getTransform() {
        return this.transform;
    }

    /* renamed from: isCenterCrop, reason: from getter */
    public final boolean getIsCenterCrop() {
        return this.isCenterCrop;
    }

    /* renamed from: isCircleCrop, reason: from getter */
    public final boolean getIsCircleCrop() {
        return this.isCircleCrop;
    }

    /* renamed from: isConstrain, reason: from getter */
    public final boolean getIsConstrain() {
        return this.isConstrain;
    }

    public final void setBorderColor(int i) {
        this.borderColor = i;
    }

    public final void setBorderColors(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.borderColors = iArr;
    }

    public final void setBorderRound(int i) {
        this.borderRound = i;
    }

    public final void setBorderWidth(int i) {
        this.borderWidth = i;
    }

    public final void setCenterCrop(boolean z) {
        this.isCenterCrop = z;
    }

    public final void setCircleCrop(boolean z) {
        this.isCircleCrop = z;
    }

    public final void setConstrain(boolean z) {
        this.isConstrain = z;
    }

    public final void setContext(@Nullable Object obj) {
        this.context = obj;
    }

    public final void setDiskCacheStrategy(@Nullable DiskCacheStrategy diskCacheStrategy) {
        this.diskCacheStrategy = diskCacheStrategy;
    }

    public final void setErrorDrawableRes(@Nullable Drawable drawable) {
        this.errorDrawableRes = drawable;
    }

    public final void setErrorRes(int i) {
        this.errorRes = i;
    }

    public final void setGsBlur(int i) {
        this.gsBlur = i;
    }

    public final void setGsEnlarge(int i) {
        this.gsEnlarge = i;
    }

    public final void setImageCallBack(@Nullable ImageCallBack imageCallBack) {
        this.imageCallBack = imageCallBack;
    }

    public final void setImagePath(@Nullable Object obj) {
        this.imagePath = obj;
    }

    public final void setImageView(@Nullable ImageView imageView) {
        this.imageView = imageView;
    }

    public final void setPlaceholderDrawableRes(@Nullable Drawable drawable) {
        this.placeholderDrawableRes = drawable;
    }

    public final void setPlaceholderRes(int i) {
        this.placeholderRes = i;
    }

    public final void setRound(int i) {
        this.round = i;
    }

    public final void setRoundType(@NotNull ImageCornerType imageCornerType) {
        Intrinsics.checkNotNullParameter(imageCornerType, "<set-?>");
        this.roundType = imageCornerType;
    }

    public final void setTransform(@Nullable Transformation<Bitmap> transformation) {
        this.transform = transformation;
    }
}
