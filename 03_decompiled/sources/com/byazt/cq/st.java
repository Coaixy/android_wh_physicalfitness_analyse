package com.byazt.cq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

@com.byazt.od.st(st = {0, 1, 947, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final ImageView.ScaleType dm;
    public int eb;
    public int k;
    public final Bitmap.Config l;
    public final int lg = 3840;
    public final int m = 104857600;
    public final int mi;
    public final int re;
    public static final ImageView.ScaleType st = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config ix = Bitmap.Config.ARGB_4444;

    public st(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.l = config;
        this.k = i;
        this.eb = i2;
        this.dm = scaleType;
        this.re = i3;
        this.mi = i4;
        st(i, i2);
    }

    public static int st(int i, int i2, int i3, int i4, int i5, int i6) {
        double min = Math.min(i / i3, i2 / i4);
        if (i5 > 0 && i6 > 0) {
            min = Math.max(min, Math.min(Math.max(i, i2) / Math.max(i5, i6), Math.min(i, i2) / Math.min(i5, i6)));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > min) {
                return (int) f;
            }
            f = f2;
        }
    }

    private static int st(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (i3 * (i2 / i4));
        }
        if (i2 == 0) {
            return i;
        }
        double d = i4 / i3;
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    public Bitmap st(byte[] bArr) {
        Bitmap decodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.k == 0 && this.eb == 0) {
            options.inPreferredConfig = this.l;
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int st2 = st(this.k, this.eb, i, i2, this.dm);
            int st3 = st(this.eb, this.k, i2, i, this.dm);
            options.inJustDecodeBounds = false;
            options.inSampleSize = st(i, i2, st2, st3, this.re, this.mi);
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (decodeByteArray != null && (decodeByteArray.getWidth() > st2 || decodeByteArray.getHeight() > st3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, st2, st3, true);
                if (createScaledBitmap != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                decodeByteArray = createScaledBitmap;
            }
        }
        if (decodeByteArray != null && decodeByteArray.getByteCount() > 104857600) {
            int width = decodeByteArray.getWidth() / 2;
            int height = decodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(decodeByteArray, width, height, true);
                if (createScaledBitmap2 != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                return createScaledBitmap2;
            }
        }
        return decodeByteArray;
    }

    private void st(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.k = 3840;
                this.eb = (i2 * 3840) / i;
                return;
            } else {
                this.k = (i * 3840) / i2;
                this.eb = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.k = 3840;
            this.eb = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.k = (i * 3840) / i2;
            this.eb = 3840;
        }
    }
}
