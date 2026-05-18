package com.zjwh.android_wh_physicalfitness.utils.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J'\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0017J'\u0010\u0015\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0018J'\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0019J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0017J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0018J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0019J \u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u001b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016Jb\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001228\u0010!\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\"H\u0016J'\u0010%\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0017J'\u0010%\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0018J'\u0010%\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0019J(\u0010&\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\nH\u0016J \u0010(\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J6\u0010(\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0011\u0018\u00010)H\u0016J \u0010(\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010(\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010+\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J6\u0010+\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0011\u0018\u00010)H\u0016J \u0010+\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010+\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010,\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J(\u0010-\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\nH\u0016¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/image/DefaultImageLoaderProxy;", "Lcom/zjwh/android_wh_physicalfitness/utils/image/ImageLoaderProxy;", "()V", "getCacheBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "width", "", "height", "mFragment", "Landroidx/fragment/app/Fragment;", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "loadCirCleStringPhoto", "", "", "imageView", "Landroid/widget/ImageView;", "loadCircleIntLocalPhoto", "resourceId", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "loadGif", "loadGifAsBitmap", "gifUri", "loadImageWithAdaptiveSize", "targetWidth", "targetHeight", "imageUrl", br.f.L, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "loadLocalPhoto", "loadRoundedCornerPhoto", "corner", "loadStringPhoto", "Lkotlin/Function1;", "", "loadUriPhoto", "loadVideoFirstFrame", "loadVideoFirstFrameCorner", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DefaultImageLoaderProxy implements ImageLoaderProxy {
    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    @Nullable
    public Bitmap getCacheBitmap(@NotNull Context context, @NotNull Uri uri, int width, int height) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Glide.with(context).asBitmap().load(uri).submit(width, height).get();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCirCleStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCircleIntLocalPhoto(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(resourceId).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGif(@NotNull Context context, @Nullable Integer resourceId, @NotNull final ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).asGif().load(resourceId).listener(new RequestListener<GifDrawable>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException e, @NotNull Object model, @NotNull Target<GifDrawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(@NotNull GifDrawable resource, @NotNull Object model, @NotNull Target<GifDrawable> target, @NotNull DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                resource.setLoopCount(2);
                final ImageView imageView2 = imageView;
                resource.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$1$onResourceReady$1
                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationEnd(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationEnd(drawable);
                        imageView2.setVisibility(8);
                    }

                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationStart(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationStart(drawable);
                        imageView2.setVisibility(0);
                    }
                });
                return false;
            }
        }).transition(DrawableTransitionOptions.withCrossFade()).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGifAsBitmap(@NotNull Context context, @NotNull Uri gifUri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gifUri, "gifUri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).asBitmap().load(gifUri).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadImageWithAdaptiveSize(@NotNull final ImageView imageView, final int targetWidth, final int targetHeight, @NotNull String imageUrl, @Nullable final Function2<? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Glide.with(imageView.getContext()).asBitmap().load(imageUrl).into((RequestBuilder<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadImageWithAdaptiveSize$1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                int i;
                Intrinsics.checkNotNullParameter(resource, "resource");
                int width = resource.getWidth();
                int height = resource.getHeight();
                int i2 = targetWidth;
                if (i2 > 0) {
                    i = (int) ((i2 / width) * height);
                } else {
                    int i3 = targetHeight;
                    i2 = (int) ((i3 / height) * width);
                    i = i3;
                }
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = i2;
                layoutParams.height = i;
                imageView.setLayoutParams(layoutParams);
                Function2<Integer, Integer, Unit> function2 = callback;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i2), Integer.valueOf(i));
                }
                imageView.setImageBitmap(resource);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadLocalPhoto(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(resourceId).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadRoundedCornerPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new RoundedCornersTransformation(AppExtendKt.getDp(corner)))).override(imageView.getWidth(), imageView.getHeight()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadUriPhoto(@NotNull Context context, @NotNull Uri uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadVideoFirstFrame(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) RequestOptions.frameOf(0L)).override(imageView.getWidth(), imageView.getHeight()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadVideoFirstFrameCorner(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new RoundedCornersTransformation(AppExtendKt.getDp(corner))).apply(RequestOptions.frameOf(0L)).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    @Nullable
    public Bitmap getCacheBitmap(@NotNull Fragment mFragment, @NotNull Uri uri, int width, int height) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Glide.with(mFragment).asBitmap().load(uri).submit(width, height).get();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGifAsBitmap(@NotNull Fragment mFragment, @NotNull Uri gifUri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(gifUri, "gifUri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).asBitmap().load(gifUri).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    @Nullable
    public Bitmap getCacheBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri uri, int width, int height) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Glide.with(mActivity).asBitmap().load(uri).submit(width, height).get();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGifAsBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri gifUri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(gifUri, "gifUri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).asBitmap().load(gifUri).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadUriPhoto(@NotNull FragmentActivity mActivity, @NotNull Uri uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGif(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull final ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).asGif().load(resourceId).listener(new RequestListener<GifDrawable>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$2
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException e, @NotNull Object model, @NotNull Target<GifDrawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(@NotNull GifDrawable resource, @NotNull Object model, @NotNull Target<GifDrawable> target, @NotNull DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                resource.setLoopCount(2);
                final ImageView imageView2 = imageView;
                resource.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$2$onResourceReady$1
                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationEnd(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationEnd(drawable);
                        imageView2.setVisibility(8);
                    }

                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationStart(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationStart(drawable);
                        imageView2.setVisibility(0);
                    }
                });
                return false;
            }
        }).transition(DrawableTransitionOptions.withCrossFade()).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadLocalPhoto(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).load(resourceId).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadUriPhoto(@NotNull Fragment mFragment, @NotNull Uri uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).load(uri).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCirCleStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).load(uri).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCircleIntLocalPhoto(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).load(resourceId).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull final ImageView imageView, @Nullable final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).listener(new RequestListener<Drawable>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadStringPhoto$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                Function1<Boolean, Unit> function1 = callback;
                if (function1 == null) {
                    return false;
                }
                function1.invoke(Boolean.FALSE);
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                Function1<Boolean, Unit> function1 = callback;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                imageView.setImageDrawable(resource);
                return true;
            }
        }).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadUriPhoto(@NotNull Context context, @NotNull Uri uri, @NotNull ImageView imageView, @Nullable final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(context).load(uri).listener(new RequestListener<Drawable>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadUriPhoto$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                return true;
            }
        }).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadGif(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull final ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).asGif().load(resourceId).listener(new RequestListener<GifDrawable>() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$3
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException e, @NotNull Object model, @NotNull Target<GifDrawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(@NotNull GifDrawable resource, @NotNull Object model, @NotNull Target<GifDrawable> target, @NotNull DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                resource.setLoopCount(2);
                final ImageView imageView2 = imageView;
                resource.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.image.DefaultImageLoaderProxy$loadGif$3$onResourceReady$1
                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationEnd(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationEnd(drawable);
                        imageView2.setVisibility(8);
                    }

                    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
                    public void onAnimationStart(@NotNull Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        super.onAnimationStart(drawable);
                        imageView2.setVisibility(0);
                    }
                });
                return false;
            }
        }).transition(DrawableTransitionOptions.withCrossFade()).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadLocalPhoto(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).load(resourceId).transition(DrawableTransitionOptions.withCrossFade()).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCirCleStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mFragment).load(uri).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.image.ImageLoaderProxy
    public void loadCircleIntLocalPhoto(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Glide.with(mActivity).load(resourceId).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop()).override(imageView.getWidth(), imageView.getHeight())).into(imageView);
    }
}
