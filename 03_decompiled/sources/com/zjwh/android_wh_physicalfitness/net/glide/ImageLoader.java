package com.zjwh.android_wh_physicalfitness.net.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J0\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010!\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u0002J\u0012\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\"\u001a\u00020#J\u0014\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010$\u001a\u0004\u0018\u00010%J\u0012\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010$\u001a\u00020\u0014J\u0014\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0003J\u0012\u0010'\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010'\u001a\u00020(J\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0000J\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\u0000J\n\u0010+\u001a\u0006\u0012\u0002\b\u00030\u0000J\u0006\u0010,\u001a\u00020 J\u000e\u0010-\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u0002J\u0014\u0010.\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010/\u001a\u0004\u0018\u00010%J\u0012\u0010.\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010/\u001a\u00020\u0014J\u000e\u00100\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u0002J\u001c\u00101\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u00101\u001a\u00020\u00142\b\b\u0002\u00102\u001a\u000203J\u0018\u00104\u001a\u0006\u0012\u0002\b\u00030\u00002\f\u00104\u001a\b\u0012\u0004\u0012\u00020605R\u0010\u0010\u0004\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageLoader;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/content/Context;", "", "context", "(Landroid/content/Context;)V", "Landroid/content/Context;", "imageOptions", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageOptions;", "getImageOptions", "()Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageOptions;", "imageOptions$delegate", "Lkotlin/Lazy;", "loaderManager", "Lcom/zjwh/android_wh_physicalfitness/net/glide/GliderLoaderManger;", "getLoaderManager", "()Lcom/zjwh/android_wh_physicalfitness/net/glide/GliderLoaderManger;", "loaderManager$delegate", "blurry", "gsBlur", "", "gsEnlarge", "border", "borderWidth", "borderRound", "borderColor", "borderColors", "", "callBack", "imageCallBack", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCallBack;", "cleanMemory", "", "clearMemoryCache", "diskCacheStrategy", "Lcom/bumptech/glide/load/engine/DiskCacheStrategy;", "errorRes", "Landroid/graphics/drawable/Drawable;", "imagePath", "imageView", "Landroid/widget/ImageView;", "isCenterCrop", "isCircleCrop", "isConstrain", "load", "pauseLoad", "placeholderRes", "placeRes", "resumeLoad", "round", "roundType", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;", "transform", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageLoader<T extends Context> {

    @NotNull
    private final T context;

    /* renamed from: imageOptions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageOptions;

    /* renamed from: loaderManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loaderManager;

    public ImageLoader(@NotNull T context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.imageOptions = LazyKt.lazy(new Function0<ImageOptions>(this) { // from class: com.zjwh.android_wh_physicalfitness.net.glide.ImageLoader$imageOptions$2
            final /* synthetic */ ImageLoader<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ImageOptions invoke() {
                Context context2;
                ImageOptions imageOptions = new ImageOptions();
                context2 = ((ImageLoader) this.this$0).context;
                imageOptions.setContext(context2);
                return imageOptions;
            }
        });
        this.loaderManager = LazyKt.lazy(new Function0<GliderLoaderManger>() { // from class: com.zjwh.android_wh_physicalfitness.net.glide.ImageLoader$loaderManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GliderLoaderManger invoke() {
                return new GliderLoaderManger();
            }
        });
    }

    public static /* synthetic */ ImageLoader blurry$default(ImageLoader imageLoader, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 30;
        }
        return imageLoader.blurry(i, i2);
    }

    public static /* synthetic */ ImageLoader border$default(ImageLoader imageLoader, int i, int i2, int i3, int[] iArr, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = -1;
        }
        if ((i4 & 8) != 0) {
            iArr = new int[0];
        }
        return imageLoader.border(i, i2, i3, iArr);
    }

    private final ImageOptions getImageOptions() {
        return (ImageOptions) this.imageOptions.getValue();
    }

    private final GliderLoaderManger getLoaderManager() {
        return (GliderLoaderManger) this.loaderManager.getValue();
    }

    public static /* synthetic */ ImageLoader round$default(ImageLoader imageLoader, int i, ImageCornerType imageCornerType, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            imageCornerType = ImageCornerType.ALL;
        }
        return imageLoader.round(i, imageCornerType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> blurry(int gsBlur, int gsEnlarge) {
        getImageOptions().setGsBlur(gsBlur);
        getImageOptions().setGsEnlarge(gsEnlarge);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> border(int borderWidth, int borderRound, int borderColor, @NotNull int[] borderColors) {
        Intrinsics.checkNotNullParameter(borderColors, "borderColors");
        getImageOptions().setBorderWidth(borderWidth);
        getImageOptions().setBorderRound(borderRound);
        getImageOptions().setBorderColor(borderColor);
        getImageOptions().setBorderColors(borderColors);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> callBack(@NotNull ImageCallBack imageCallBack) {
        Intrinsics.checkNotNullParameter(imageCallBack, "imageCallBack");
        getImageOptions().setImageCallBack(imageCallBack);
        return this;
    }

    public final void cleanMemory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getLoaderManager().cleanMemory(context);
    }

    public final void clearMemoryCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getLoaderManager().clearMemoryCache(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> diskCacheStrategy(@NotNull DiskCacheStrategy diskCacheStrategy) {
        Intrinsics.checkNotNullParameter(diskCacheStrategy, "diskCacheStrategy");
        getImageOptions().setDiskCacheStrategy(diskCacheStrategy);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> errorRes(int errorRes) {
        getImageOptions().setErrorRes(errorRes);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> imagePath(@Nullable Object imagePath) {
        getImageOptions().setImagePath(imagePath);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> imageView(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        getImageOptions().setImageView(imageView);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> isCenterCrop() {
        getImageOptions().setCenterCrop(true);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> isCircleCrop() {
        getImageOptions().setCircleCrop(true);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> isConstrain() {
        getImageOptions().setConstrain(true);
        return this;
    }

    public final void load() {
        getLoaderManager().displayImage(getImageOptions());
    }

    public final void pauseLoad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getLoaderManager().pauseLoad(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> placeholderRes(int placeRes) {
        getImageOptions().setPlaceholderRes(placeRes);
        return this;
    }

    public final void resumeLoad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getLoaderManager().resumeLoad(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> round(int round, @NotNull ImageCornerType roundType) {
        Intrinsics.checkNotNullParameter(roundType, "roundType");
        getImageOptions().setRound(round);
        getImageOptions().setRoundType(roundType);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> transform(@NotNull Transformation<Bitmap> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        getImageOptions().setTransform(transform);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> errorRes(@Nullable Drawable errorRes) {
        getImageOptions().setErrorDrawableRes(errorRes);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ImageLoader<?> placeholderRes(@Nullable Drawable placeRes) {
        getImageOptions().setPlaceholderDrawableRes(placeRes);
        return this;
    }
}
