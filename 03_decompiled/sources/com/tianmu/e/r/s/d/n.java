package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.concurrent.locks.Lock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private static final com.tianmu.e.r.q.a0.e f11047a = new a();

    public class a extends com.tianmu.e.r.q.a0.f {
        @Override // com.tianmu.e.r.q.a0.f, com.tianmu.e.r.q.a0.e
        public void a(Bitmap bitmap) {
        }
    }

    @Nullable
    public static com.tianmu.e.r.q.v<Bitmap> a(com.tianmu.e.r.q.a0.e eVar, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            bitmap = b(eVar, current, i, i2);
            z = true;
        }
        if (!z) {
            eVar = f11047a;
        }
        return e.a(bitmap, eVar);
    }

    @Nullable
    private static Bitmap b(com.tianmu.e.r.q.a0.e eVar, Drawable drawable, int i, int i2) {
        StringBuilder sb;
        String str;
        if (i != Integer.MIN_VALUE || drawable.getIntrinsicWidth() > 0) {
            if (i2 != Integer.MIN_VALUE || drawable.getIntrinsicHeight() > 0) {
                if (drawable.getIntrinsicWidth() > 0) {
                    i = drawable.getIntrinsicWidth();
                }
                if (drawable.getIntrinsicHeight() > 0) {
                    i2 = drawable.getIntrinsicHeight();
                }
                Lock a2 = a0.a();
                a2.lock();
                Bitmap a3 = eVar.a(i, i2, Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(a3);
                    drawable.setBounds(0, 0, i, i2);
                    drawable.draw(canvas);
                    canvas.setBitmap(null);
                    a2.unlock();
                    return a3;
                } catch (Throwable th) {
                    a2.unlock();
                    throw th;
                }
            }
            if (!Log.isLoggable("DrawableToBitmap", 5)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Unable to draw ");
            sb.append(drawable);
            str = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height";
        } else {
            if (!Log.isLoggable("DrawableToBitmap", 5)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Unable to draw ");
            sb.append(drawable);
            str = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width";
        }
        sb.append(str);
        return null;
    }
}
