package com.zjwh.android_wh_physicalfitness.baiduFace;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BodyDetect;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\tH\u0007J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fJ\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0007J2\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0015j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J \u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/BaiDuHttpUtil;", "", "()V", "BAI_DU_FACE_URL", "", "bitmapToBase64", "bitmap", "Landroid/graphics/Bitmap;", "quality", "", "createBody", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BodyDetect;", "context", "Landroid/content/Context;", "picPath", "Landroid/net/Uri;", "degrees", "getOrientation", "photoUri", "getOrientationFromExif", "getToken", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "client_id", "client_secret", "resizeBitmapToFixedDensity", "targetWidth", "targetHeight", "rotateImage", "bmp", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaiDuHttpUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaiDuHttpUtil.kt\ncom/zjwh/android_wh_physicalfitness/baiduFace/BaiDuHttpUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BaiDuHttpUtil {

    @NotNull
    public static final String BAI_DU_FACE_URL = "https://aip.baidubce.com/rest/2.0/face/v3/detect?access_token=";

    @NotNull
    public static final BaiDuHttpUtil INSTANCE = new BaiDuHttpUtil();

    private BaiDuHttpUtil() {
    }

    private final String bitmapToBase64(Bitmap bitmap, int quality) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        String encodeToString = Base64.getEncoder().encodeToString(byteArray);
        Intrinsics.checkNotNull(encodeToString);
        return encodeToString;
    }

    public static /* synthetic */ BodyDetect createBody$default(BaiDuHttpUtil baiDuHttpUtil, Context context, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return baiDuHttpUtil.createBody(context, uri, i);
    }

    @WorkerThread
    @NotNull
    public final BodyDetect createBody(@NotNull Context context, @Nullable Uri picPath, int degrees) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap decodeStream = BitmapFactory.decodeStream(picPath != null ? context.getContentResolver().openInputStream(picPath) : null);
        Intrinsics.checkNotNull(decodeStream);
        Bitmap resizeBitmapToFixedDensity = resizeBitmapToFixedDensity(decodeStream, 640, 640);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Intrinsics.checkNotNull(resizeBitmapToFixedDensity);
        Bitmap rotateImage = rotateImage(resizeBitmapToFixedDensity, degrees);
        int i = 90;
        do {
            byteArrayOutputStream.reset();
            if (rotateImage != null) {
                rotateImage.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
            i--;
            if (byteArrayOutputStream.size() <= 286720) {
                break;
            }
        } while (i > 0);
        String bitmapToBase64 = rotateImage != null ? INSTANCE.bitmapToBase64(rotateImage, i) : null;
        if (rotateImage != null) {
            rotateImage.recycle();
        }
        BodyDetect bodyDetect = new BodyDetect(null, null, null, 0, null, null, 63, null);
        bodyDetect.setImage(bitmapToBase64);
        bodyDetect.setImage_type("BASE64");
        return bodyDetect;
    }

    public final int getOrientation(@NotNull Context context, @Nullable Uri photoUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNull(photoUri);
        Cursor query = contentResolver.query(photoUri, new String[]{"orientation"}, null, null, null);
        if (query == null) {
            return 270;
        }
        if (query.getCount() != 1) {
            return -1;
        }
        query.moveToFirst();
        int i = query.getInt(0);
        query.close();
        return i;
    }

    @RequiresApi(24)
    public final int getOrientationFromExif(@NotNull Context context, @NotNull Uri photoUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(photoUri);
            if (openInputStream == null) {
                return -1;
            }
            try {
                int attributeInt = new ExifInterface(openInputStream).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                int i = attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0 : 270 : 90 : 180;
                CloseableKt.closeFinally(openInputStream, null);
                return i;
            } finally {
            }
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @NotNull
    public final HashMap<String, String> getToken(@NotNull String client_id, @NotNull String client_secret) {
        Intrinsics.checkNotNullParameter(client_id, "client_id");
        Intrinsics.checkNotNullParameter(client_secret, "client_secret");
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("grant_type", "client_credentials");
        hashMap.put("client_id", client_id);
        hashMap.put("client_secret", client_secret);
        return hashMap;
    }

    @Nullable
    public final Bitmap resizeBitmapToFixedDensity(@NotNull Bitmap bitmap, int targetWidth, int targetHeight) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(targetWidth / width, targetHeight / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    @Nullable
    public final Bitmap rotateImage(@NotNull Bitmap bmp, int degrees) {
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        if (degrees == 0) {
            return bmp;
        }
        bmp.getDensity();
        Matrix matrix = new Matrix();
        matrix.postRotate(-degrees);
        return Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix, true);
    }
}
