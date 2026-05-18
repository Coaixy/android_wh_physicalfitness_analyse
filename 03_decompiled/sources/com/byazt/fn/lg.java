package com.byazt.fn;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.tj.jf;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

@com.byazt.od.st(st = {0, 1, 503, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lg {
    public static final ThreadLocal<PathMeasure> st = new ThreadLocal<PathMeasure>() { // from class: com.byazt.fn.lg.1
        @Override // java.lang.ThreadLocal
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };
    public static final ThreadLocal<Path> ix = new ThreadLocal<Path>() { // from class: com.byazt.fn.lg.2
        @Override // java.lang.ThreadLocal
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };
    public static final ThreadLocal<Path> l = new ThreadLocal<Path>() { // from class: com.byazt.fn.lg.3
        @Override // java.lang.ThreadLocal
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };
    public static final ThreadLocal<float[]> k = new ThreadLocal<float[]>() { // from class: com.byazt.fn.lg.4
        @Override // java.lang.ThreadLocal
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    };
    public static final float eb = (float) (Math.sqrt(2.0d) / 2.0d);

    public static boolean ix(Matrix matrix) {
        float[] fArr = k.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static int st(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (f * 527.0f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static boolean st(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static Path st(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float st(Matrix matrix) {
        float[] fArr = k.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = eb;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void st(Path path, jf jfVar) {
        if (jfVar == null || jfVar.eb()) {
            return;
        }
        st(path, ((com.byazt.pva.k) jfVar.ix()).lg() / 100.0f, ((com.byazt.pva.k) jfVar.l()).lg() / 100.0f, ((com.byazt.pva.k) jfVar.k()).lg() / 360.0f);
    }

    public static void st(Path path, float f, float f2, float f3) {
        com.byazt.ya.eb.st("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = st.get();
        Path path2 = ix.get();
        Path path3 = l.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            com.byazt.ya.eb.ix("applyTrimPathIfNeeded");
            return;
        }
        if (length >= 1.0f && Math.abs((f2 - f) - 1.0f) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = dm.st(min, length);
                max = dm.st(max, length);
            }
            if (min < 0.0f) {
                min = dm.st(min, length);
            }
            if (max < 0.0f) {
                max = dm.st(max, length);
            }
            if (min == max) {
                path.reset();
                com.byazt.ya.eb.ix("applyTrimPathIfNeeded");
                return;
            }
            if (min >= max) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            com.byazt.ya.eb.ix("applyTrimPathIfNeeded");
            return;
        }
        com.byazt.ya.eb.ix("applyTrimPathIfNeeded");
    }

    public static float st() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float st(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap st(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static boolean st(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static void st(Canvas canvas, RectF rectF, Paint paint) {
        st(canvas, rectF, paint, 31);
    }

    public static void st(Canvas canvas, RectF rectF, Paint paint, int i) {
        com.byazt.ya.eb.st("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        com.byazt.ya.eb.ix("Utils#saveLayer");
    }

    public static float st(String str, String str2, int i) {
        if (str2 != null) {
            try {
                if (str2.contains("%")) {
                    return (Integer.parseInt(str2.substring(0, str2.length() - 1)) / 100.0f) * i;
                }
                return Integer.parseInt(str2) * st();
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        if (TextUtils.equals("x", str) || TextUtils.equals("y", str)) {
            return 0.0f;
        }
        return i;
    }
}
