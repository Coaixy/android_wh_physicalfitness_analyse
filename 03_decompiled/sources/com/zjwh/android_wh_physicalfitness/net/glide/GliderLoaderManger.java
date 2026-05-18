package com.zjwh.android_wh_physicalfitness.net.glide;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import java.util.ArrayList;
import jp.wasabeef.glide.transformations.BlurTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/GliderLoaderManger;", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ILoader;", "()V", "cleanMemory", "", "context", "Landroid/content/Context;", "clearMemoryCache", "configOptions", "Lcom/bumptech/glide/request/RequestOptions;", "op", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageOptions;", "displayImage", "options", "getImageRoundType", "Ljp/wasabeef/glide/transformations/RoundedCornersTransformation$CornerType;", "roundType", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;", "pauseLoad", "resumeLoad", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GliderLoaderManger implements ILoader {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageCornerType.values().length];
            try {
                iArr[ImageCornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageCornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageCornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageCornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageCornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageCornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageCornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ImageCornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ImageCornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ImageCornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ImageCornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ImageCornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ImageCornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ImageCornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ImageCornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final RequestOptions configOptions(ImageOptions op) {
        RequestOptions requestOptions = new RequestOptions();
        ArrayList arrayList = new ArrayList();
        if (op.getIsCenterCrop()) {
            arrayList.add(new CenterCrop());
        }
        if (op.getIsCircleCrop()) {
            arrayList.add(new CircleCrop());
        }
        if (op.getRound() != -1) {
            arrayList.add(new RoundedCornersTransformation(op.getRound(), 0, getImageRoundType(op.getRoundType())));
        }
        if (op.getGsBlur() != -1) {
            arrayList.add(new BlurTransformation(op.getGsBlur(), op.getGsEnlarge()));
        }
        if (op.getBorderRound() != -1 && op.getBorderWidth() != -1) {
            Object context = op.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
            arrayList.add(new GlideCircleTransform((Context) context, op.getBorderWidth(), op.getBorderColor(), op.getBorderRound(), op.getBorderColors()));
        }
        if (arrayList.size() > 0) {
            requestOptions = RequestOptions.bitmapTransform(new MultiTransformation(arrayList));
            Intrinsics.checkNotNullExpressionValue(requestOptions, "bitmapTransform(...)");
        }
        if (op.getPlaceholderRes() != -1) {
            RequestOptions placeholder = requestOptions.placeholder(op.getPlaceholderRes());
            Intrinsics.checkNotNullExpressionValue(placeholder, "placeholder(...)");
            requestOptions = placeholder;
        }
        if (op.getPlaceholderDrawableRes() != null) {
            RequestOptions placeholder2 = requestOptions.placeholder(op.getPlaceholderDrawableRes());
            Intrinsics.checkNotNullExpressionValue(placeholder2, "placeholder(...)");
            requestOptions = placeholder2;
        }
        if (op.getErrorRes() != -1) {
            RequestOptions error = requestOptions.error(op.getErrorRes());
            Intrinsics.checkNotNullExpressionValue(error, "error(...)");
            requestOptions = error;
        }
        if (op.getErrorDrawableRes() == null) {
            return requestOptions;
        }
        RequestOptions error2 = requestOptions.error(op.getErrorDrawableRes());
        Intrinsics.checkNotNullExpressionValue(error2, "error(...)");
        return error2;
    }

    private final RoundedCornersTransformation.CornerType getImageRoundType(ImageCornerType roundType) {
        switch (WhenMappings.$EnumSwitchMapping$0[roundType.ordinal()]) {
            case 1:
                return RoundedCornersTransformation.CornerType.ALL;
            case 2:
                return RoundedCornersTransformation.CornerType.TOP_LEFT;
            case 3:
                return RoundedCornersTransformation.CornerType.TOP_RIGHT;
            case 4:
                return RoundedCornersTransformation.CornerType.BOTTOM_LEFT;
            case 5:
                return RoundedCornersTransformation.CornerType.BOTTOM_RIGHT;
            case 6:
                return RoundedCornersTransformation.CornerType.TOP;
            case 7:
                return RoundedCornersTransformation.CornerType.BOTTOM;
            case 8:
                return RoundedCornersTransformation.CornerType.LEFT;
            case 9:
                return RoundedCornersTransformation.CornerType.RIGHT;
            case 10:
                return RoundedCornersTransformation.CornerType.OTHER_TOP_LEFT;
            case 11:
                return RoundedCornersTransformation.CornerType.OTHER_TOP_RIGHT;
            case 12:
                return RoundedCornersTransformation.CornerType.OTHER_BOTTOM_LEFT;
            case 13:
                return RoundedCornersTransformation.CornerType.OTHER_BOTTOM_RIGHT;
            case 14:
                return RoundedCornersTransformation.CornerType.DIAGONAL_FROM_TOP_LEFT;
            case 15:
                return RoundedCornersTransformation.CornerType.DIAGONAL_FROM_TOP_RIGHT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.net.glide.ILoader
    public void cleanMemory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Glide.get(context).clearMemory();
    }

    @Override // com.zjwh.android_wh_physicalfitness.net.glide.ILoader
    public void clearMemoryCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Glide.get(context).clearDiskCache();
    }

    @Override // com.zjwh.android_wh_physicalfitness.net.glide.ILoader
    public void displayImage(@NotNull final ImageOptions options) {
        RequestManager with;
        Intrinsics.checkNotNullParameter(options, "options");
        if (options.getContext() == null) {
            throw new Throwable("context参数不能为null");
        }
        if (options.getImageView() == null) {
            throw new Throwable("imageView参数不能为null");
        }
        if (options.getContext() instanceof Activity) {
            Object context = options.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isDestroyed()) {
                return;
            }
        }
        if (options.getContext() instanceof Fragment) {
            Object context2 = options.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            if (((Fragment) context2).isDetached()) {
                return;
            }
        }
        Object context3 = options.getContext();
        if (context3 instanceof Activity) {
            with = Glide.with((Activity) context3);
            Intrinsics.checkNotNullExpressionValue(with, "with(...)");
        } else if (context3 instanceof Fragment) {
            with = Glide.with((Fragment) context3);
            Intrinsics.checkNotNullExpressionValue(with, "with(...)");
        } else {
            if (!(context3 instanceof Context)) {
                throw new Throwable("context参数不合法");
            }
            with = Glide.with((Context) context3);
            Intrinsics.checkNotNullExpressionValue(with, "with(...)");
        }
        RequestBuilder<Drawable> apply = with.load(options.getImagePath()).apply((BaseRequestOptions<?>) configOptions(options));
        Intrinsics.checkNotNullExpressionValue(apply, "apply(...)");
        final ImageCallBack imageCallBack = options.getImageCallBack();
        if (imageCallBack != null) {
            apply = apply.addListener(new RequestListener<Drawable>() { // from class: com.zjwh.android_wh_physicalfitness.net.glide.GliderLoaderManger$displayImage$1$1
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                    ImageCallBack.this.error();
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                    ImageCallBack.this.success(resource);
                    return false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(apply, "addListener(...)");
        }
        if (options.getIsConstrain()) {
            final ImageView imageView = options.getImageView();
            Intrinsics.checkNotNull(imageView);
            apply.into((RequestBuilder<Drawable>) new CustomViewTarget<ImageView, Drawable>(imageView) { // from class: com.zjwh.android_wh_physicalfitness.net.glide.GliderLoaderManger$displayImage$2
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                }

                @Override // com.bumptech.glide.request.target.CustomViewTarget
                public void onResourceCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }

                public void onResourceReady(@NotNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    float intrinsicWidth = resource.getIntrinsicWidth();
                    float intrinsicHeight = resource.getIntrinsicHeight();
                    ImageView imageView2 = ImageOptions.this.getImageView();
                    Intrinsics.checkNotNull(imageView2);
                    float width = imageView2.getWidth();
                    if (width == 0.0f) {
                        ImageView imageView3 = ImageOptions.this.getImageView();
                        Intrinsics.checkNotNull(imageView3);
                        width = imageView3.getResources().getDisplayMetrics().widthPixels;
                    }
                    int i = (int) ((intrinsicHeight / intrinsicWidth) * width);
                    ImageView imageView4 = ImageOptions.this.getImageView();
                    Intrinsics.checkNotNull(imageView4);
                    ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                    layoutParams.height = i;
                    ImageView imageView5 = ImageOptions.this.getImageView();
                    Intrinsics.checkNotNull(imageView5);
                    imageView5.setLayoutParams(layoutParams);
                    ImageView imageView6 = ImageOptions.this.getImageView();
                    Intrinsics.checkNotNull(imageView6);
                    imageView6.setImageDrawable(resource);
                }
            });
        } else {
            ImageView imageView2 = options.getImageView();
            Intrinsics.checkNotNull(imageView2);
            apply.into(imageView2);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.net.glide.ILoader
    public void pauseLoad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Glide.with(context).pauseRequests();
    }

    @Override // com.zjwh.android_wh_physicalfitness.net.glide.ILoader
    public void resumeLoad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Glide.with(context).resumeRequests();
    }
}
