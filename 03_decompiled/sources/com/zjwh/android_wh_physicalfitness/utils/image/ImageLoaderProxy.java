package com.zjwh.android_wh_physicalfitness.utils.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J)\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0016J)\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0017J)\u0010\u0014\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0016J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0017J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0018J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&Jd\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00112:\b\u0002\u0010 \u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!H&J)\u0010$\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0016J)\u0010$\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0017J)\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0018J(\u0010%\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\tH&J \u0010'\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J8\u0010'\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0010\u0018\u00010(H&J \u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010'\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010*\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J8\u0010*\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0010\u0018\u00010(H&J \u0010*\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010*\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010+\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J(\u0010,\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\tH&¨\u0006-"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/image/ImageLoaderProxy;", "", "getCacheBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "width", "", "height", "mFragment", "Landroidx/fragment/app/Fragment;", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "loadCirCleStringPhoto", "", "", "imageView", "Landroid/widget/ImageView;", "loadCircleIntLocalPhoto", "resourceId", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "loadGif", "loadGifAsBitmap", "gifUri", "loadImageWithAdaptiveSize", "targetWidth", "targetHeight", "imageUrl", br.f.L, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "loadLocalPhoto", "loadRoundedCornerPhoto", "corner", "loadStringPhoto", "Lkotlin/Function1;", "", "loadUriPhoto", "loadVideoFirstFrame", "loadVideoFirstFrameCorner", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ImageLoaderProxy {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void loadImageWithAdaptiveSize$default(ImageLoaderProxy imageLoaderProxy, ImageView imageView, int i, int i2, String str, Function2 function2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImageWithAdaptiveSize");
            }
            if ((i3 & 16) != 0) {
                function2 = null;
            }
            imageLoaderProxy.loadImageWithAdaptiveSize(imageView, i, i2, str, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void loadStringPhoto$default(ImageLoaderProxy imageLoaderProxy, Context context, String str, ImageView imageView, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadStringPhoto");
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            imageLoaderProxy.loadStringPhoto(context, str, imageView, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void loadUriPhoto$default(ImageLoaderProxy imageLoaderProxy, Context context, Uri uri, ImageView imageView, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUriPhoto");
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            imageLoaderProxy.loadUriPhoto(context, uri, imageView, function1);
        }
    }

    @Nullable
    Bitmap getCacheBitmap(@NotNull Context context, @NotNull Uri uri, int width, int height) throws Exception;

    @Nullable
    Bitmap getCacheBitmap(@NotNull Fragment mFragment, @NotNull Uri uri, int width, int height) throws Exception;

    @Nullable
    Bitmap getCacheBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri uri, int width, int height) throws Exception;

    void loadCirCleStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView);

    void loadCirCleStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView);

    void loadCirCleStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView);

    void loadCircleIntLocalPhoto(@NotNull Context context, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadCircleIntLocalPhoto(@NotNull Fragment mFragment, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadCircleIntLocalPhoto(@NotNull FragmentActivity mActivity, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadGif(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadGif(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadGif(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadGifAsBitmap(@NotNull Context context, @NotNull Uri gifUri, @NotNull ImageView imageView);

    void loadGifAsBitmap(@NotNull Fragment mFragment, @NotNull Uri gifUri, @NotNull ImageView imageView);

    void loadGifAsBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri gifUri, @NotNull ImageView imageView);

    void loadImageWithAdaptiveSize(@NotNull ImageView imageView, int targetWidth, int targetHeight, @NotNull String imageUrl, @Nullable Function2<? super Integer, ? super Integer, Unit> callback);

    void loadLocalPhoto(@NotNull Context context, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadLocalPhoto(@NotNull Fragment mFragment, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadLocalPhoto(@NotNull FragmentActivity mActivity, @DrawableRes @RawRes @Nullable Integer resourceId, @NotNull ImageView imageView);

    void loadRoundedCornerPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner);

    void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView);

    void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, @Nullable Function1<? super Boolean, Unit> callback);

    void loadStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView);

    void loadStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView);

    void loadUriPhoto(@NotNull Context context, @NotNull Uri uri, @NotNull ImageView imageView);

    void loadUriPhoto(@NotNull Context context, @NotNull Uri uri, @NotNull ImageView imageView, @Nullable Function1<? super Boolean, Unit> callback);

    void loadUriPhoto(@NotNull Fragment mFragment, @NotNull Uri uri, @NotNull ImageView imageView);

    void loadUriPhoto(@NotNull FragmentActivity mActivity, @NotNull Uri uri, @NotNull ImageView imageView);

    void loadVideoFirstFrame(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView);

    void loadVideoFirstFrameCorner(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner);
}
