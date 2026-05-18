package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import com.google.common.base.Ascii;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l6 implements Transformation<Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public int f6790a;
    public int b;
    public boolean c;
    public boolean d;

    public l6() {
        this(25, 8, true, false);
    }

    public Bitmap a(@NonNull Context context, @NonNull Bitmap bitmap) {
        Bitmap a2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = this.b;
        Bitmap copy = Bitmap.createScaledBitmap(bitmap, width / i, height / i, false).copy(Bitmap.Config.ARGB_8888, true);
        ijiami_1011.s.s.s.d(new byte[]{55, 32, 118}, "ca14a0");
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{71, 75, 7, 93, 17, 84, 14, Ascii.ETB, 95, 114, 91, 19, 65, 3, 70, 90, 17, Byte.MAX_VALUE, 0, 12, 92, 100, 95, Ascii.DC4, 86, 88, 2, 19}, "39f3b2"));
        sb.append(Thread.currentThread() == Looper.getMainLooper().getThread());
        try {
            a2 = a(context, copy, this.f6790a);
        } catch (Throwable unused) {
            a2 = b.a(copy, this.f6790a);
        }
        if (!this.d) {
            return a2;
        }
        try {
            return a(a2, Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 0, 80, 83, 0, 7, 81, 85, 2}, "46fc07")));
        } catch (Throwable th) {
            th.printStackTrace();
            return a2;
        }
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof l6) {
            l6 l6Var = (l6) obj;
            if (l6Var.f6790a == this.f6790a && l6Var.b == this.b && l6Var.c == this.c && l6Var.d == this.d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f6790a * 1000) + 1066807208 + (this.b * 10) + (this.c ? 1 : 0) + (this.d ? 1 : 0);
    }

    public String toString() {
        return ijiami_1011.s.s.s.d(new byte[]{119, 85, 68, 74, 109, 66, 0, 11, 65, 86, 88, Ascii.DC4, 88, 88, 69, 81, 86, 94, 73, Ascii.ETB, 83, 84, 94, 19, 70, 4}, "591890") + this.f6790a + ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, Ascii.NAK, 17, 88, 91, 17, 13, 12, 92, 87, 10}, "25b96a") + this.b + ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC}, "29cad5");
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> resource, int i, int i2) {
        try {
            if (this.c && Util.isValidDimensions(i, i2)) {
                BitmapPool bitmapPool = Glide.get(context).getBitmapPool();
                Bitmap bitmap = resource.get();
                Bitmap a2 = a(context.getApplicationContext(), bitmap);
                return bitmap.equals(a2) ? resource : BitmapResource.obtain(a2, bitmapPool);
            }
            return resource;
        } catch (Throwable unused) {
            return resource;
        }
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ijiami_1011.s.s.s.d(new byte[]{6, 88, 88, 75, 89, 10, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, Ascii.SYN, Ascii.EM, 88, 12, 89, 12, 79, Ascii.SYN, 86, 91, Ascii.EM, 19, 17, 94, 89, Ascii.SYN, 26, Ascii.ETB, 19, 4, 92, 67, 81, 9, Ascii.ETB, 90, 84, 17, 93, 12, 15, 75, 112, 92, 66, Ascii.DC4, 49, 69, 84, 11, 71, 5, 14, Ascii.ETB, 95, 81, 67, 15, 10, 89}, "e75e4c") + this.f6790a + this.b + this.c + this.d).getBytes(Key.CHARSET));
    }

    public l6(int i, int i2, boolean z, boolean z2) {
        this.f6790a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final Bitmap a(Bitmap bitmap, int i) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        return createBitmap;
    }

    public final Bitmap a(Context context, Bitmap bitmap, int i) {
        RenderScript renderScript;
        if (n6.a().f6903a.getInt(ijiami_1011.s.s.s.d(new byte[]{13, 80, 77, 62, 17, 81, 15, 1, 87, 66, 104, Ascii.NAK, 5, 71, 93, 17, Ascii.ETB, 107, 4, 11, 83, 82, 91, 3}, "f54ac4"), -1) == 0) {
            return b.a(bitmap, i);
        }
        Bitmap bitmap2 = null;
        try {
            renderScript = RenderScript.create(context);
        } catch (Throwable unused) {
            renderScript = null;
        }
        if (renderScript != null) {
            try {
                renderScript.setMessageHandler(new RenderScript.RSMessageHandler());
                Allocation createFromBitmap = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation createTyped = Allocation.createTyped(renderScript, createFromBitmap.getType());
                ScriptIntrinsicBlur create = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                create.setInput(createFromBitmap);
                create.setRadius(i);
                create.forEach(createTyped);
                createTyped.copyTo(bitmap);
                RenderScript.releaseAllContexts();
                createFromBitmap.destroy();
                createTyped.destroy();
                create.destroy();
                bitmap2 = bitmap;
            } catch (Throwable unused2) {
            }
        }
        if (bitmap2 != null) {
            SharedPreferences.Editor edit = n6.a().f6903a.edit();
            edit.putInt(ijiami_1011.s.s.s.d(new byte[]{89, 4, Ascii.GS, 103, 65, 84, 15, 1, 87, 66, 104, Ascii.NAK, 81, 19, 13, 72, 71, 110, 4, 11, 83, 82, 91, 3}, "2ad831"), 1);
            edit.apply();
            return bitmap2;
        }
        SharedPreferences.Editor edit2 = n6.a().f6903a.edit();
        edit2.putInt(ijiami_1011.s.s.s.d(new byte[]{89, 6, Ascii.ESC, 106, 19, 3, 15, 1, 87, 66, 104, Ascii.NAK, 81, 17, 11, 69, Ascii.NAK, 57, 4, 11, 83, 82, 91, 3}, "2cb5af"), 0);
        edit2.apply();
        return b.a(bitmap, i);
    }
}
