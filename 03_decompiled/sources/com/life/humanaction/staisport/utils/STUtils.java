package com.life.humanaction.staisport.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import android.util.Log;
import android.util.TimingLogger;
import android.widget.ImageView;
import com.huawei.hms.framework.common.BundleUtil;
import com.sensetime.stmobile.model.STPoint;
import com.sensetime.stmobile.model.STPoint3f;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class STUtils {
    public static final String LICENSE_NAME = "SenseME.lic";
    private static final String TIMING_LOG_TAG = "STUtils timing";
    private static Allocation aOut;
    private static Allocation ain;
    private static Bitmap bitmap;
    private static RenderScript mRS;
    private static Object mSaveImageLock = new Object();
    private static ScriptIntrinsicYuvToRGB mYuvToRgb;

    @SuppressLint({"NewApi"})
    public static Bitmap NV21ToRGBABitmap(byte[] bArr, int i, int i2, Context context) {
        TimingLogger timingLogger = new TimingLogger(TIMING_LOG_TAG, "NV21ToRGBABitmap");
        Rect rect = new Rect(0, 0, i, i2);
        try {
            Class.forName("android.renderscript.Element$DataKind").getField("PIXEL_YUV");
            Class.forName("android.renderscript.ScriptIntrinsicYuvToRGB");
            if (mRS == null) {
                RenderScript create = RenderScript.create(context);
                mRS = create;
                mYuvToRgb = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
                RenderScript renderScript = mRS;
                Type.Builder builder = new Type.Builder(renderScript, Element.createPixel(renderScript, Element.DataType.UNSIGNED_8, Element.DataKind.PIXEL_YUV));
                builder.setX(i);
                builder.setY(i2);
                builder.setMipmaps(false);
                builder.setYuvFormat(17);
                ain = Allocation.createTyped(mRS, builder.create(), 1);
                timingLogger.addSplit("Prepare for ain");
                RenderScript renderScript2 = mRS;
                Type.Builder builder2 = new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2));
                builder2.setX(i);
                builder2.setY(i2);
                builder2.setMipmaps(false);
                aOut = Allocation.createTyped(mRS, builder2.create(), 0);
                timingLogger.addSplit("Prepare for aOut");
                bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                timingLogger.addSplit("Create Bitmap");
            }
            ain.copyFrom(bArr);
            timingLogger.addSplit("ain copyFrom");
            mYuvToRgb.setInput(ain);
            timingLogger.addSplit("setInput ain");
            mYuvToRgb.forEach(aOut);
            timingLogger.addSplit("NV21 to ARGB forEach");
            aOut.copyTo(bitmap);
            timingLogger.addSplit("Allocation to Bitmap");
        } catch (Exception unused) {
            YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
            timingLogger.addSplit("NV21 bytes to YuvImage");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            timingLogger.addSplit("YuvImage crop and compress to Jpeg Bytes");
            bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            timingLogger.addSplit("Jpeg Bytes to Bitmap");
        }
        timingLogger.dumpToLog();
        return bitmap;
    }

    public static Rect RotateDeg270(Rect rect, int i, int i2) {
        int i3 = rect.left;
        rect.left = rect.top;
        rect.top = i - rect.right;
        rect.right = rect.bottom;
        rect.bottom = i - i3;
        return rect;
    }

    public static Rect RotateDeg270AndMirrow(Rect rect, int i, int i2) {
        int i3 = rect.left;
        rect.left = rect.top;
        rect.top = i - rect.right;
        rect.right = rect.bottom;
        rect.bottom = i - i3;
        Rect rect2 = new Rect();
        rect2.left = i2 - rect.right;
        rect2.right = i2 - rect.left;
        rect2.top = rect.top;
        rect2.bottom = rect.bottom;
        return rect2;
    }

    public static Rect RotateDeg90(Rect rect, int i, int i2) {
        int i3 = rect.left;
        rect.left = i2 - rect.bottom;
        rect.bottom = rect.right;
        rect.right = i2 - rect.top;
        rect.top = i3;
        return rect;
    }

    public static Rect RotateDeg90AndMirrow(Rect rect, int i, int i2) {
        int i3 = rect.left;
        rect.left = i2 - rect.bottom;
        rect.bottom = rect.right;
        rect.right = i2 - rect.top;
        rect.top = i3;
        Rect rect2 = new Rect();
        rect2.left = i2 - rect.right;
        rect2.right = i2 - rect.left;
        rect2.top = rect.top;
        rect2.bottom = rect.bottom;
        return rect2;
    }

    public static PointF[] adjustToScreenPointsMax(PointF[] pointFArr, int i, int i2, int i3, int i4) {
        if (pointFArr == null || pointFArr.length == 0) {
            return null;
        }
        float f = i2;
        float f2 = i;
        float f3 = i4;
        float f4 = i3;
        int i5 = 0;
        if (f / f2 >= f3 / f4) {
            float f5 = ((f2 / f4) * f3) / f;
            while (i5 < pointFArr.length) {
                PointF pointF = pointFArr[i5];
                float f6 = f3 / 2.0f;
                pointF.set(pointF.x, f6 - ((f6 - pointF.y) * f5));
                i5++;
            }
        } else {
            float f7 = ((f / f3) * f4) / f2;
            while (i5 < pointFArr.length) {
                float f8 = f4 / 2.0f;
                PointF pointF2 = pointFArr[i5];
                pointF2.set(f8 - ((f8 - pointF2.x) * f7), pointF2.y);
                i5++;
            }
        }
        return pointFArr;
    }

    public static PointF[] adjustToScreenPointsMin(PointF[] pointFArr, int i, int i2, int i3, int i4) {
        if (pointFArr == null || pointFArr.length == 0) {
            return null;
        }
        float f = i2;
        float f2 = i;
        float f3 = i4;
        float f4 = i3;
        int i5 = 0;
        if (f / f2 >= f3 / f4) {
            float f5 = f / f3;
            while (i5 < pointFArr.length) {
                PointF pointF = pointFArr[i5];
                pointF.set((f2 / 2.0f) - (((f4 / 2.0f) - pointF.x) * f5), pointF.y * f5);
                i5++;
            }
        } else {
            float f6 = f2 / f4;
            while (i5 < pointFArr.length) {
                PointF pointF2 = pointFArr[i5];
                pointF2.set(pointF2.x * f6, (f / 2.0f) - (((f3 / 2.0f) - pointF2.y) * f6));
                i5++;
            }
        }
        return pointFArr;
    }

    public static Rect adjustToScreenRectMax(Rect rect, int i, int i2, int i3, int i4) {
        if (rect == null) {
            return null;
        }
        float f = i2;
        float f2 = i;
        float f3 = i4;
        float f4 = i3;
        if (f / f2 >= f3 / f4) {
            float f5 = ((f2 / f4) * f3) / f;
            float f6 = f3 / 2.0f;
            rect.top = (int) (f6 - ((f6 - rect.top) * f5));
            rect.bottom = (int) (f6 - ((f6 - rect.bottom) * f5));
            rect.left = rect.left;
            rect.right = rect.right;
        } else {
            rect.top = rect.top;
            rect.bottom = rect.bottom;
            float f7 = ((f / f3) * f4) / f2;
            float f8 = f4 / 2.0f;
            rect.left = (int) (f8 - ((f8 - rect.left) * f7));
            rect.right = (int) (f8 - ((f8 - rect.right) * f7));
        }
        return rect;
    }

    public static Rect adjustToScreenRectMin(Rect rect, int i, int i2, int i3, int i4) {
        if (rect == null) {
            return null;
        }
        float f = i2;
        float f2 = i;
        float f3 = i4;
        float f4 = i3;
        if (f / f2 >= f3 / f4) {
            float f5 = f / f3;
            rect.top = (int) (rect.top * f5);
            rect.bottom = (int) (rect.bottom * f5);
            float f6 = f2 / 2.0f;
            float f7 = f4 / 2.0f;
            rect.left = (int) (f6 - ((f7 - rect.left) * f5));
            rect.right = (int) (f6 - ((f7 - rect.right) * f5));
        } else {
            float f8 = f2 / f4;
            float f9 = f / 2.0f;
            float f10 = f3 / 2.0f;
            rect.top = (int) (f9 - ((f10 - rect.top) * f8));
            rect.bottom = (int) (f9 - ((f10 - rect.bottom) * f8));
            rect.left = (int) (rect.left * f8);
            rect.right = (int) (rect.right * f8);
        }
        return rect;
    }

    public static int computeSampleSize(BitmapFactory.Options options) {
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i > 2048 || i2 > 2048) {
            return 4;
        }
        return (i > 1024 || i2 > 1024) ? 2 : 1;
    }

    public static void copyModelIfNeed(String str, Context context) {
        String modelPath = getModelPath(str, context);
        if (modelPath == null) {
            return;
        }
        File file = new File(modelPath);
        if (file.exists()) {
            return;
        }
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            InputStream open = context.getApplicationContext().getAssets().open(str);
            if (open == null) {
                Log.e("MultiTrack106", "the src module is not existed");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read <= 0) {
                    open.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused) {
            file.delete();
        }
    }

    public static void drawFaceKeyPoints(Canvas canvas, Paint paint, PointF[] pointFArr, float[] fArr, int i, int i2, int i3) {
        if (canvas == null) {
            return;
        }
        int width = canvas.getWidth() != 1080 ? (canvas.getWidth() * 3) / 1080 : 3;
        if (width == 0) {
            width = 1;
        }
        if (pointFArr.length < 3) {
            width = (int) (width * 1.5d);
        }
        if (pointFArr.length == 20) {
            width *= 2;
        }
        PointF[] adjustToScreenPointsMin = adjustToScreenPointsMin(pointFArr, canvas.getWidth(), canvas.getHeight(), i, i2);
        for (int i4 = 0; i4 < adjustToScreenPointsMin.length; i4++) {
            PointF pointF = adjustToScreenPointsMin[i4];
            if (fArr == null || fArr[i4] >= 0.5d) {
                paint.setColor(i3);
            } else {
                paint.setColor(Color.rgb(255, 20, 20));
            }
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(pointF.x, pointF.y, width, paint);
        }
        paint.setColor(i3);
    }

    public static void drawFaceRect(Canvas canvas, Rect rect, int i, int i2) {
        if (canvas == null) {
            return;
        }
        Paint paint = new Paint();
        paint.setColor(Color.rgb(0, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 0));
        paint.setStrokeWidth(canvas.getWidth() != 1080 ? (canvas.getWidth() * 3) / 1080 : 3);
        Rect adjustToScreenRectMin = adjustToScreenRectMin(rect, canvas.getWidth(), canvas.getHeight(), i, i2);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(adjustToScreenRectMin, paint);
    }

    public static void drawGazeLine(Canvas canvas, Paint paint, PointF[] pointFArr, STPoint3f[] sTPoint3fArr, int i, int i2, float[] fArr) {
        if (canvas == null) {
            return;
        }
        paint.setStrokeWidth(10.0f);
        paint.setColor(Color.rgb(0, 0, 255));
        PointF pointF = new PointF();
        adjustToScreenPointsMin(pointFArr, canvas.getWidth(), canvas.getHeight(), i, i2);
        for (int i3 = 0; i3 < 2; i3++) {
            if (fArr[i3] > 0.5d) {
                pointF.x = pointFArr[i3].x + (sTPoint3fArr[i3].getX() * 1000.0f);
                float y = pointFArr[i3].y + (sTPoint3fArr[i3].getY() * 1000.0f);
                pointF.y = y;
                PointF pointF2 = pointFArr[i3];
                canvas.drawLine(pointF2.x, pointF2.y, pointF.x, y, paint);
            }
        }
    }

    public static void drawHandRect(Canvas canvas, Rect rect, int i, int i2) {
        if (canvas == null) {
            return;
        }
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#0a8dff"));
        paint.setStrokeWidth(canvas.getWidth() != 1080 ? (canvas.getWidth() * 3) / 1080 : 3);
        Rect adjustToScreenRectMin = adjustToScreenRectMin(rect, canvas.getWidth(), canvas.getHeight(), i, i2);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(adjustToScreenRectMin, paint);
    }

    public static void drawPoints(Canvas canvas, Paint paint, PointF[] pointFArr, float[] fArr, int i, int i2, int i3) {
        if (canvas == null || pointFArr == null || pointFArr.length == 0) {
            return;
        }
        int i4 = i < 480 ? 1 : 2;
        if (pointFArr.length < 3) {
            i4 = (int) (i4 * 1.5d);
        }
        for (int i5 = 0; i5 < pointFArr.length; i5++) {
            PointF pointF = pointFArr[i5];
            if (fArr == null || fArr[i5] >= 0.5d) {
                paint.setColor(i3);
            } else {
                paint.setColor(Color.rgb(255, 20, 20));
            }
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(pointF.x, pointF.y, i4, paint);
        }
        paint.setColor(i3);
    }

    public static void drawPointsAndLines(Canvas canvas, Paint paint, PointF[] pointFArr, float[] fArr, int i, int i2, int i3) {
        ArrayList arrayList;
        if (canvas == null || pointFArr == null || pointFArr.length == 0) {
            return;
        }
        PointF[] adjustToScreenPointsMin = adjustToScreenPointsMin(pointFArr, canvas.getWidth(), canvas.getHeight(), i, i2);
        float width = canvas.getWidth() >= 1080 ? (canvas.getWidth() * 6) / 1080 : 6;
        paint.setStrokeWidth(width);
        paint.setColor(Color.parseColor("#0a8dff"));
        if (adjustToScreenPointsMin.length == 14 && adjustToScreenPointsMin.length == fArr.length) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new STLine(adjustToScreenPointsMin[0], adjustToScreenPointsMin[1], fArr[0], fArr[1]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[4], fArr[2], fArr[4]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[4], adjustToScreenPointsMin[6], fArr[4], fArr[6]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[3], adjustToScreenPointsMin[5], fArr[3], fArr[5]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[5], adjustToScreenPointsMin[7], fArr[5], fArr[7]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[8], adjustToScreenPointsMin[9], fArr[8], fArr[9]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[8], adjustToScreenPointsMin[10], fArr[8], fArr[10]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[10], adjustToScreenPointsMin[12], fArr[10], fArr[12]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[9], adjustToScreenPointsMin[11], fArr[9], fArr[11]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[11], adjustToScreenPointsMin[13], fArr[11], fArr[13]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[3], fArr[2], fArr[3]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[8], fArr[2], fArr[8]));
            arrayList2.add(new STLine(adjustToScreenPointsMin[3], adjustToScreenPointsMin[9], fArr[3], fArr[9]));
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                if (((STLine) arrayList2.get(i4)).startPointVisiable <= 0.4f || ((STLine) arrayList2.get(i4)).endPointVisiable <= 0.4f) {
                    arrayList = arrayList2;
                } else if (i3 == 270) {
                    arrayList = arrayList2;
                    canvas.drawLine(canvas.getWidth() - ((STLine) arrayList2.get(i4)).startPoint.x, canvas.getHeight() - ((STLine) arrayList2.get(i4)).startPoint.y, canvas.getWidth() - ((STLine) arrayList2.get(i4)).endPoint.x, canvas.getHeight() - ((STLine) arrayList2.get(i4)).endPoint.y, paint);
                } else {
                    arrayList = arrayList2;
                    canvas.drawLine(((STLine) arrayList.get(i4)).startPoint.x, ((STLine) arrayList.get(i4)).startPoint.y, ((STLine) arrayList.get(i4)).endPoint.x, ((STLine) arrayList.get(i4)).endPoint.y, paint);
                }
                i4++;
                arrayList2 = arrayList;
            }
        } else if (adjustToScreenPointsMin.length == 17 && adjustToScreenPointsMin.length == fArr.length) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new STLine(adjustToScreenPointsMin[0], adjustToScreenPointsMin[14], fArr[0], fArr[14]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[14], adjustToScreenPointsMin[1], fArr[14], fArr[1]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[1], adjustToScreenPointsMin[3], fArr[1], fArr[3]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[1], adjustToScreenPointsMin[2], fArr[1], fArr[2]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[3], fArr[2], fArr[3]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[4], fArr[2], fArr[4]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[4], adjustToScreenPointsMin[6], fArr[4], fArr[6]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[3], adjustToScreenPointsMin[5], fArr[3], fArr[5]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[5], adjustToScreenPointsMin[7], fArr[5], fArr[7]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[2], adjustToScreenPointsMin[8], fArr[2], fArr[8]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[3], adjustToScreenPointsMin[9], fArr[3], fArr[9]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[1], adjustToScreenPointsMin[15], fArr[1], fArr[15]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[15], adjustToScreenPointsMin[16], fArr[15], fArr[16]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[8], adjustToScreenPointsMin[16], fArr[8], fArr[16]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[9], adjustToScreenPointsMin[16], fArr[9], fArr[16]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[8], adjustToScreenPointsMin[10], fArr[8], fArr[10]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[10], adjustToScreenPointsMin[12], fArr[10], fArr[12]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[9], adjustToScreenPointsMin[11], fArr[9], fArr[11]));
            arrayList3.add(new STLine(adjustToScreenPointsMin[11], adjustToScreenPointsMin[13], fArr[11], fArr[13]));
            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                if (((STLine) arrayList3.get(i5)).startPointVisiable > 0.4f && ((STLine) arrayList3.get(i5)).endPointVisiable > 0.4f) {
                    canvas.drawLine(((STLine) arrayList3.get(i5)).startPoint.x, ((STLine) arrayList3.get(i5)).startPoint.y, ((STLine) arrayList3.get(i5)).endPoint.x, ((STLine) arrayList3.get(i5)).endPoint.y, paint);
                }
            }
        } else if (adjustToScreenPointsMin.length >= 59 && adjustToScreenPointsMin.length >= fArr.length) {
            ArrayList arrayList4 = new ArrayList();
            int i6 = 0;
            while (i6 < adjustToScreenPointsMin.length - 1) {
                int i7 = i6 + 1;
                arrayList4.add(new STLine(adjustToScreenPointsMin[i6], adjustToScreenPointsMin[i7], fArr[i6], fArr[i7]));
                i6 = i7;
            }
            arrayList4.add(new STLine(adjustToScreenPointsMin[0], adjustToScreenPointsMin[adjustToScreenPointsMin.length - 1], fArr[0], fArr[adjustToScreenPointsMin.length - 1]));
            for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                if (((STLine) arrayList4.get(i8)).startPointVisiable > 0.4f && ((STLine) arrayList4.get(i8)).endPointVisiable > 0.4f) {
                    canvas.drawLine(((STLine) arrayList4.get(i8)).startPoint.x, ((STLine) arrayList4.get(i8)).startPoint.y, ((STLine) arrayList4.get(i8)).endPoint.x, ((STLine) arrayList4.get(i8)).endPoint.y, paint);
                }
            }
        }
        for (int i9 = 0; i9 < adjustToScreenPointsMin.length; i9++) {
            PointF pointF = adjustToScreenPointsMin[i9];
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            if (fArr[i9] > 0.4f) {
                paint.setColor(Color.rgb(0, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 0));
                if (i3 == 270) {
                    canvas.drawCircle(canvas.getWidth() - pointF.x, canvas.getHeight() - pointF.y, width, paint);
                } else {
                    canvas.drawCircle(pointF.x, pointF.y, width, paint);
                }
            }
        }
        paint.setColor(Color.rgb(0, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 0));
    }

    public static void drawPointsImage(Canvas canvas, Paint paint, PointF[] pointFArr, float[] fArr, int i, int i2, boolean z) {
        if (canvas == null) {
            return;
        }
        int i3 = i > 2048 ? 3 : 2;
        for (int i4 = 0; i4 < pointFArr.length; i4++) {
            PointF pointF = pointFArr[i4];
            if (z) {
                pointF.y = i - pointF.y;
            }
            if (fArr[i4] < 0.5d) {
                paint.setColor(Color.rgb(255, 20, 20));
            } else {
                paint.setColor(Color.rgb(0, 255, 0));
            }
            canvas.drawCircle(pointF.x, pointF.y, i3, paint);
        }
        paint.setColor(Color.rgb(0, 255, 0));
    }

    public static int[] getBGRAImageByte(Bitmap bitmap2) {
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        if (!bitmap2.getConfig().equals(Bitmap.Config.ARGB_8888)) {
            return null;
        }
        int[] iArr = new int[width * height];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    public static byte[] getBGRFromBitmap(Bitmap bitmap2) {
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int i = width * height;
        byte[] bArr = new byte[i * 3];
        int[] iArr = new int[i];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int red = Color.red(i3);
            int green = Color.green(i3);
            int i4 = i2 * 3;
            bArr[i4] = (byte) Color.blue(i3);
            bArr[i4 + 1] = (byte) green;
            bArr[i4 + 2] = (byte) red;
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005f, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0057, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005c, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0055, code lost:
    
        if (r2 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap getBitmapAfterRotate(android.net.Uri r17, android.content.Context r18) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String r1 = "orientation"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            r1 = 1
            r8 = 0
            r9 = 0
            android.content.ContentResolver r2 = r18.getContentResolver()     // Catch: java.lang.Throwable -> L44 java.lang.IllegalStateException -> L46 java.lang.IllegalArgumentException -> L49 android.database.sqlite.SQLiteException -> L4c
            r6 = 0
            r7 = 0
            r5 = 0
            r3 = r17
            r4 = r0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L44 java.lang.IllegalStateException -> L46 java.lang.IllegalArgumentException -> L49 android.database.sqlite.SQLiteException -> L4c
            if (r2 == 0) goto L3c
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36 java.lang.IllegalArgumentException -> L38 android.database.sqlite.SQLiteException -> L3a
            r3 = r0[r8]     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36 java.lang.IllegalArgumentException -> L38 android.database.sqlite.SQLiteException -> L3a
            int r3 = r2.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36 java.lang.IllegalArgumentException -> L38 android.database.sqlite.SQLiteException -> L3a
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L36 java.lang.IllegalArgumentException -> L38 android.database.sqlite.SQLiteException -> L3a
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L55 java.lang.IllegalArgumentException -> L5c android.database.sqlite.SQLiteException -> L5f
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L55 java.lang.IllegalArgumentException -> L5c android.database.sqlite.SQLiteException -> L5f
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalStateException -> L55 java.lang.IllegalArgumentException -> L5c android.database.sqlite.SQLiteException -> L5f
            goto L3e
        L33:
            r0 = move-exception
            r9 = r2
            goto L4f
        L36:
            r3 = r9
            goto L55
        L38:
            r3 = r9
            goto L5c
        L3a:
            r3 = r9
            goto L5f
        L3c:
            r0 = r9
            r3 = r0
        L3e:
            if (r2 == 0) goto L62
            r2.close()
            goto L62
        L44:
            r0 = move-exception
            goto L4f
        L46:
            r2 = r9
            r3 = r2
            goto L55
        L49:
            r2 = r9
            r3 = r2
            goto L5c
        L4c:
            r2 = r9
            r3 = r2
            goto L5f
        L4f:
            if (r9 == 0) goto L54
            r9.close()
        L54:
            throw r0
        L55:
            if (r2 == 0) goto L5a
        L57:
            r2.close()
        L5a:
            r0 = r9
            goto L62
        L5c:
            if (r2 == 0) goto L5a
            goto L57
        L5f:
            if (r2 == 0) goto L5a
            goto L57
        L62:
            if (r3 == 0) goto Laa
            if (r0 == 0) goto L73
            java.lang.String r2 = ""
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L73
            int r0 = java.lang.Integer.parseInt(r0)
            goto L74
        L73:
            r0 = r8
        L74:
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r2.inJustDecodeBounds = r1
            android.graphics.BitmapFactory.decodeFile(r3, r2)
            r2.inJustDecodeBounds = r8
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeFile(r3, r2)
            if (r0 == 0) goto La9
            android.graphics.Matrix r15 = new android.graphics.Matrix
            r15.<init>()
            int r13 = r1.getWidth()
            int r14 = r1.getHeight()
            float r0 = (float) r0
            r15.setRotate(r0)
            r12 = 0
            r16 = 1
            r11 = 0
            r10 = r1
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> La0
        La0:
            if (r9 != 0) goto La3
            r9 = r1
        La3:
            if (r1 == r9) goto Laa
            r1.recycle()
            goto Laa
        La9:
            r9 = r1
        Laa:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.utils.STUtils.getBitmapAfterRotate(android.net.Uri, android.content.Context):android.graphics.Bitmap");
    }

    public static int getBitmapDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap getBitmapFromFile(Uri uri) {
        if (uri == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(uri.getPath(), options);
    }

    public static Bitmap getBitmapFromFileAfterRotate(Uri uri) {
        String path;
        Bitmap bitmap2 = null;
        if (uri == null || (path = uri.getPath()) == null) {
            return null;
        }
        int bitmapDegree = getBitmapDegree(path);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        options.inSampleSize = computeSampleSize(options);
        options.inJustDecodeBounds = false;
        Bitmap decodeFile = BitmapFactory.decodeFile(path, options);
        if (bitmapDegree == 0) {
            return decodeFile;
        }
        Matrix matrix = new Matrix();
        int width = decodeFile.getWidth();
        int height = decodeFile.getHeight();
        matrix.setRotate(bitmapDegree);
        try {
            bitmap2 = Bitmap.createBitmap(decodeFile, 0, 0, width, height, matrix, true);
        } catch (Exception unused) {
        }
        if (bitmap2 == null) {
            bitmap2 = decodeFile;
        }
        if (decodeFile == bitmap2) {
            return bitmap2;
        }
        decodeFile.recycle();
        return bitmap2;
    }

    public static int getImageStride(int i, int i2) {
        if (i != 4) {
            if (i == 5) {
                return i2 * 3;
            }
            if (i != 6) {
                return i2;
            }
        }
        return i2 * 4;
    }

    public static String getModelPath(String str, Context context) {
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        return externalFilesDir.getAbsolutePath() + File.separator + str;
    }

    public static Bitmap getRotateBitmap(Bitmap bitmap2, int i) {
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, false);
    }

    public static Bitmap imageCropWithRect(Bitmap bitmap2, Rect rect) {
        if (bitmap2 == null) {
            return null;
        }
        int i = rect.right;
        int i2 = rect.left;
        int i3 = i - i2;
        int i4 = rect.bottom;
        int i5 = rect.top;
        int i6 = i4 - i5;
        if (i3 < 10 || i6 < 10) {
            return bitmap2;
        }
        int i7 = i3 / 6;
        int i8 = i2 - i7;
        rect.left = i8;
        if (i8 < 0) {
            rect.left = 0;
        }
        int i9 = i6 / 4;
        int i10 = i5 - i9;
        rect.top = i10;
        if (i10 < 0) {
            rect.top = 0;
        }
        int i11 = i + i7;
        rect.right = i11;
        if (i11 > bitmap2.getWidth()) {
            rect.right = bitmap2.getWidth();
        }
        int i12 = rect.bottom + i9;
        rect.bottom = i12;
        if (i12 > bitmap2.getHeight()) {
            rect.bottom = bitmap2.getHeight();
        }
        int i13 = rect.left;
        int i14 = rect.top;
        return Bitmap.createBitmap(bitmap2, i13, i14, rect.right - i13, rect.bottom - i14, (Matrix) null, false);
    }

    private static void rceycleBitmap(Bitmap bitmap2) {
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        bitmap2.recycle();
    }

    private static void rceycleBitmapDrawable(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable != null) {
            rceycleBitmap(bitmapDrawable.getBitmap());
        }
    }

    public static void recycleBitmap(Bitmap bitmap2) {
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        bitmap2.recycle();
    }

    public static void recycleImageViewBitMap(ImageView imageView) {
        if (imageView != null) {
            rceycleBitmapDrawable((BitmapDrawable) imageView.getDrawable());
        }
    }

    public static void saveScreenShot(Bitmap bitmap2, Context context, int i) {
        String file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString();
        String str = file + "/sensetime";
        File file2 = new File(str, new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(System.currentTimeMillis())) + BundleUtil.UNDERLINE_TAG + i + ".JPEG");
        try {
            if (file2.exists() || ((file2.getParentFile().exists() || file2.getParentFile().mkdirs()) && file2.createNewFile())) {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap2.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static RectF setMaskRectLoc(float f, float f2, int i, int i2, int i3, int i4, STPoint sTPoint) {
        RectF rectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        double d = i * 1.0d;
        float f3 = (float) ((f * 1.0d) / d);
        rectF.left = f3;
        rectF.right = (float) (f3 + (((i3 * sTPoint.getX()) * 1.0d) / d));
        double d2 = i2 * 1.0d;
        float f4 = 1.0f - ((float) ((f2 * 1.0d) / d2));
        rectF.bottom = f4;
        rectF.top = (float) (f4 - (((i4 * sTPoint.getY()) * 1.0d) / d2));
        return rectF;
    }

    public static PointF RotateDeg270(PointF pointF, int i, int i2) {
        float f = pointF.x;
        pointF.x = pointF.y;
        pointF.y = i - f;
        return pointF;
    }

    public static PointF RotateDeg90(PointF pointF, int i, int i2) {
        float f = pointF.x;
        pointF.x = i2 - pointF.y;
        pointF.y = f;
        return pointF;
    }

    public static PointF RotateDeg270AndMirrow(PointF pointF, int i, int i2) {
        float f = pointF.x;
        float f2 = pointF.y;
        pointF.y = i - f;
        pointF.x = i2 - f2;
        return pointF;
    }

    public static PointF RotateDeg90AndMirrow(PointF pointF, int i, int i2) {
        float f = pointF.x;
        float f2 = i2;
        float f3 = f2 - pointF.y;
        pointF.y = f;
        pointF.x = f2 - f3;
        return pointF;
    }

    public static void drawPoints(Canvas canvas, Paint paint, PointF[] pointFArr, int i, int i2, boolean z) {
        if (canvas == null) {
            return;
        }
        int max = Math.max(i / 360, 2);
        for (PointF pointF : pointFArr) {
            if (z) {
                pointF.y = i - pointF.y;
            }
            paint.setColor(Color.rgb(0, 0, 255));
            canvas.drawCircle(pointF.x, pointF.y, max, paint);
        }
    }

    public static Bitmap NV21ToRGBABitmap(byte[] bArr, int i, int i2) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
    }
}
