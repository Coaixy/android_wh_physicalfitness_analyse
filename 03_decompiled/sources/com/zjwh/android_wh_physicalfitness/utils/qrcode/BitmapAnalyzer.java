package com.zjwh.android_wh_physicalfitness.utils.qrcode;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0011\u0010\u0011\u001a\u00020\u0006*\u00020\u000fH\u0000¢\u0006\u0002\b\u0012J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0012R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/qrcode/BitmapAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "context", "Landroid/content/Context;", "analyzerCallback", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "mContext", "analyze", "image", "Landroidx/camera/core/ImageProxy;", "image2byteArray", "", "Landroid/media/Image;", "yuv420ToBitmap", "toBitmap", "toBitmap$sportsword_1_3_release", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapAnalyzer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapAnalyzer.kt\ncom/zjwh/android_wh_physicalfitness/utils/qrcode/BitmapAnalyzer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BitmapAnalyzer implements ImageAnalysis.Analyzer {

    @NotNull
    private final Function1<Bitmap, Unit> analyzerCallback;

    @NotNull
    private Context mContext;

    /* JADX WARN: Multi-variable type inference failed */
    public BitmapAnalyzer(@NotNull Context context, @NotNull Function1<? super Bitmap, Unit> analyzerCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyzerCallback, "analyzerCallback");
        this.analyzerCallback = analyzerCallback;
        this.mContext = context;
    }

    private final byte[] image2byteArray(Image image) {
        if (image.getFormat() != 35) {
            throw new IllegalArgumentException("Invalid image format".toString());
        }
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane plane = image.getPlanes()[0];
        Image.Plane plane2 = image.getPlanes()[1];
        Image.Plane plane3 = image.getPlanes()[2];
        ByteBuffer buffer = plane.getBuffer();
        ByteBuffer buffer2 = plane2.getBuffer();
        ByteBuffer buffer3 = plane3.getBuffer();
        byte[] bArr = new byte[(int) (width * height * 1.5f)];
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = 0;
            while (i3 < width) {
                bArr[i] = buffer.get((i2 * rowStride) + (i3 * pixelStride));
                i3++;
                i++;
            }
        }
        int rowStride2 = plane2.getRowStride();
        int pixelStride2 = plane2.getPixelStride();
        int i4 = width / 2;
        int i5 = height / 2;
        for (int i6 = 0; i6 < i5; i6++) {
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = (i6 * rowStride2) + (i7 * pixelStride2);
                int i9 = i + 1;
                bArr[i] = buffer3.get(i8);
                i += 2;
                bArr[i9] = buffer2.get(i8);
            }
        }
        return bArr;
    }

    private final Bitmap yuv420ToBitmap(Image image, Context context) {
        RenderScript create = RenderScript.create(context);
        ScriptIntrinsicYuvToRGB create2 = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        byte[] image2byteArray = image2byteArray(image);
        Type.Builder x = new Type.Builder(create, Element.U8(create)).setX(image2byteArray.length);
        Intrinsics.checkNotNullExpressionValue(x, "setX(...)");
        Allocation createTyped = Allocation.createTyped(create, x.create(), 1);
        Type.Builder y = new Type.Builder(create, Element.RGBA_8888(create)).setX(image.getWidth()).setY(image.getHeight());
        Intrinsics.checkNotNullExpressionValue(y, "setY(...)");
        Allocation createTyped2 = Allocation.createTyped(create, y.create(), 1);
        createTyped.copyFrom(image2byteArray);
        create2.setInput(createTyped);
        create2.forEach(createTyped2);
        Bitmap createBitmap = Bitmap.createBitmap(image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createTyped2.copyTo(createBitmap);
        return createBitmap;
    }

    @Override // androidx.camera.core.ImageAnalysis.Analyzer
    @SuppressLint({"UnsafeOptInUsageError"})
    public void analyze(@NotNull ImageProxy image) {
        Bitmap bitmap$sportsword_1_3_release;
        Intrinsics.checkNotNullParameter(image, "image");
        Image image2 = image.getImage();
        if (image2 != null && (bitmap$sportsword_1_3_release = toBitmap$sportsword_1_3_release(image2, this.mContext)) != null) {
            this.analyzerCallback.invoke(bitmap$sportsword_1_3_release);
        }
        image.close();
    }

    @NotNull
    public final Bitmap toBitmap$sportsword_1_3_release(@NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "<this>");
        ByteBuffer buffer = image.getPlanes()[0].getBuffer();
        ByteBuffer buffer2 = image.getPlanes()[2].getBuffer();
        int remaining = buffer.remaining();
        int remaining2 = buffer2.remaining();
        byte[] bArr = new byte[remaining + remaining2];
        buffer.get(bArr, 0, remaining);
        buffer2.get(bArr, remaining, remaining2);
        YuvImage yuvImage = new YuvImage(bArr, 17, image.getWidth(), image.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, yuvImage.getWidth(), yuvImage.getHeight()), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        Intrinsics.checkNotNullExpressionValue(decodeByteArray, "decodeByteArray(...)");
        return decodeByteArray;
    }

    @Nullable
    public final Bitmap toBitmap$sportsword_1_3_release(@NotNull Image image, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(image, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (image.getFormat() == 256) {
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
            int capacity = buffer.capacity();
            byte[] bArr = new byte[capacity];
            buffer.get(bArr);
            return BitmapFactory.decodeByteArray(bArr, 0, capacity, null);
        }
        return yuv420ToBitmap(image, context);
    }
}
