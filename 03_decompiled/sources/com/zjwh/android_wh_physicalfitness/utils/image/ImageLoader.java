package com.zjwh.android_wh_physicalfitness.utils.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/image/ImageLoader;", "", "()V", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageLoader {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ImageLoaderProxy mImageLoaderProxy = new DefaultImageLoaderProxy();

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J%\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001aJ%\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001bJ%\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cJ%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001bJ%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017Jb\u0010 \u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00152:\b\u0002\u0010$\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0014\u0018\u00010%J%\u0010(\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001aJ%\u0010(\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001bJ%\u0010(\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cJ&\u0010)\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\fJ\u001e\u0010+\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J4\u0010+\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0014\u0018\u00010,J\u001e\u0010+\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010+\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010.\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010.\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010.\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010/\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J&\u00100\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/image/ImageLoader$Companion;", "", "()V", "mImageLoaderProxy", "Lcom/zjwh/android_wh_physicalfitness/utils/image/ImageLoaderProxy;", "getCacheBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "width", "", "height", "mFragment", "Landroidx/fragment/app/Fragment;", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "getInstance", "loadCirCleStringPhoto", "", "", "imageView", "Landroid/widget/ImageView;", "loadCircleIntLocalPhoto", "resourceId", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;Landroid/widget/ImageView;)V", "loadGif", "loadGifAsBitmap", "gifUri", "loadImageWithAdaptiveSize", "targetWidth", "targetHeight", "imageUrl", br.f.L, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "loadLocalPhoto", "loadRoundedCornerPhoto", "corner", "loadStringPhoto", "Lkotlin/Function1;", "", "loadUriPhoto", "loadVideoFirstFrame", "loadVideoFirstFrameCorner", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void loadImageWithAdaptiveSize$default(Companion companion, ImageView imageView, int i, int i2, String str, Function2 function2, int i3, Object obj) throws Exception {
            if ((i3 & 16) != 0) {
                function2 = null;
            }
            companion.loadImageWithAdaptiveSize(imageView, i, i2, str, function2);
        }

        @Nullable
        public final Bitmap getCacheBitmap(@NotNull Context context, @NotNull Uri uri, int width, int height) throws Exception {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return ImageLoader.mImageLoaderProxy.getCacheBitmap(context, uri, width, height);
        }

        @NotNull
        public final ImageLoaderProxy getInstance() {
            return ImageLoader.mImageLoaderProxy;
        }

        public final void loadCirCleStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCirCleStringPhoto(context, uri, imageView);
        }

        public final void loadCircleIntLocalPhoto(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCircleIntLocalPhoto(context, resourceId, imageView);
        }

        public final void loadGif(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGif(context, resourceId, imageView);
        }

        public final void loadGifAsBitmap(@NotNull Context context, @NotNull Uri gifUri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(gifUri, "gifUri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGifAsBitmap(context, gifUri, imageView);
        }

        public final void loadImageWithAdaptiveSize(@NotNull ImageView imageView, int targetWidth, int targetHeight, @NotNull String imageUrl, @Nullable Function2<? super Integer, ? super Integer, Unit> callback) throws Exception {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            ImageLoader.mImageLoaderProxy.loadImageWithAdaptiveSize(imageView, targetWidth, targetHeight, imageUrl, callback);
        }

        public final void loadLocalPhoto(@NotNull Context context, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadLocalPhoto(context, resourceId, imageView);
        }

        public final void loadRoundedCornerPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadRoundedCornerPhoto(context, uri, imageView, corner);
        }

        public final void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadStringPhoto(context, uri, imageView);
        }

        public final void loadUriPhoto(@NotNull Context context, @NotNull Uri uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadUriPhoto(context, uri, imageView);
        }

        public final void loadVideoFirstFrame(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadVideoFirstFrame(context, uri, imageView);
        }

        public final void loadVideoFirstFrameCorner(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, int corner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadVideoFirstFrameCorner(context, uri, imageView, corner);
        }

        private Companion() {
        }

        @Nullable
        public final Bitmap getCacheBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri uri, int width, int height) throws Exception {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return ImageLoader.mImageLoaderProxy.getCacheBitmap(mActivity, uri, width, height);
        }

        public final void loadCirCleStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCirCleStringPhoto(mFragment, uri, imageView);
        }

        public final void loadCircleIntLocalPhoto(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCircleIntLocalPhoto(mFragment, resourceId, imageView);
        }

        public final void loadGif(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGif(mFragment, resourceId, imageView);
        }

        public final void loadGifAsBitmap(@NotNull FragmentActivity mActivity, @NotNull Uri gifUri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(gifUri, "gifUri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGifAsBitmap(mActivity, gifUri, imageView);
        }

        public final void loadLocalPhoto(@NotNull Fragment mFragment, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadLocalPhoto(mFragment, resourceId, imageView);
        }

        public final void loadStringPhoto(@NotNull Context context, @NotNull String uri, @NotNull ImageView imageView, @Nullable Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadStringPhoto(context, uri, imageView, callback);
        }

        public final void loadUriPhoto(@NotNull Fragment mFragment, @NotNull Uri uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadUriPhoto(mFragment, uri, imageView);
        }

        @Nullable
        public final Bitmap getCacheBitmap(@NotNull Fragment mFragment, @NotNull Uri uri, int width, int height) throws Exception {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return ImageLoader.mImageLoaderProxy.getCacheBitmap(mFragment, uri, width, height);
        }

        public final void loadCirCleStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCirCleStringPhoto(mActivity, uri, imageView);
        }

        public final void loadCircleIntLocalPhoto(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadCircleIntLocalPhoto(mActivity, resourceId, imageView);
        }

        public final void loadGif(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGif(mActivity, resourceId, imageView);
        }

        public final void loadGifAsBitmap(@NotNull Fragment mFragment, @NotNull Uri gifUri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(gifUri, "gifUri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadGifAsBitmap(mFragment, gifUri, imageView);
        }

        public final void loadLocalPhoto(@NotNull FragmentActivity mActivity, @Nullable Integer resourceId, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadLocalPhoto(mActivity, resourceId, imageView);
        }

        public final void loadStringPhoto(@NotNull Fragment mFragment, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mFragment, "mFragment");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadStringPhoto(mFragment, uri, imageView);
        }

        public final void loadUriPhoto(@NotNull FragmentActivity mActivity, @NotNull Uri uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadUriPhoto(mActivity, uri, imageView);
        }

        public final void loadStringPhoto(@NotNull FragmentActivity mActivity, @NotNull String uri, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            ImageLoader.mImageLoaderProxy.loadStringPhoto(mActivity, uri, imageView);
        }
    }
}
