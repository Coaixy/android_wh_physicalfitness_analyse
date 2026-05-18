package com.hihonor.adsdk.common.uikit.hweffect.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsa = "HnShadowUtils";
    private static final int hnadsb = 40;
    private static final int hnadsc = 2;
    private static ArrayMap<C0487c, WeakReference<Bitmap>> hnadsd = new ArrayMap<>();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] hnadsa;

        static {
            b.values();
            int[] iArr = new int[8];
            hnadsa = iArr;
            try {
                b bVar = b.LEFT;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = hnadsa;
                b bVar2 = b.TOP;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = hnadsa;
                b bVar3 = b.RIGHT;
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = hnadsa;
                b bVar4 = b.BOTTOM;
                iArr4[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = hnadsa;
                b bVar5 = b.LEFT_TOP;
                iArr5[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                int[] iArr6 = hnadsa;
                b bVar6 = b.LEFT_BOTTOM;
                iArr6[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                int[] iArr7 = hnadsa;
                b bVar7 = b.RIGHT_TOP;
                iArr7[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int[] iArr8 = hnadsa;
                b bVar8 = b.RIGHT_BOTTOM;
                iArr8[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum b {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        LEFT_TOP,
        LEFT_BOTTOM,
        RIGHT_TOP,
        RIGHT_BOTTOM
    }

    /* renamed from: com.hihonor.adsdk.common.uikit.hweffect.engine.c$c, reason: collision with other inner class name */
    public static class C0487c {
        float hnadsa;
        float hnadsb;
        float hnadsc;
        float hnadsd;
        boolean hnadse;
        b hnadsf;
        int hnadsg;

        public C0487c(float f, float f2, float f3, float f4, boolean z, b bVar, int i) {
            this.hnadsa = f;
            this.hnadsb = f2;
            this.hnadsc = f3;
            this.hnadsd = f4;
            this.hnadse = z;
            this.hnadsf = bVar;
            this.hnadsg = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0487c)) {
                return false;
            }
            C0487c c0487c = (C0487c) obj;
            return Float.compare(c0487c.hnadsa, this.hnadsa) == 0 && Float.compare(c0487c.hnadsb, this.hnadsb) == 0 && Float.compare(c0487c.hnadsc, this.hnadsc) == 0 && Float.compare(c0487c.hnadsd, this.hnadsd) == 0 && this.hnadse == c0487c.hnadse && this.hnadsf == c0487c.hnadsf && this.hnadsg == c0487c.hnadsg;
        }

        public int hashCode() {
            return ((((((((((((Float.valueOf(this.hnadsa).hashCode() + 527) * 31) + Float.valueOf(this.hnadsb).hashCode()) * 31) + Float.valueOf(this.hnadsc).hashCode()) * 31) + Float.valueOf(this.hnadsd).hashCode()) * 31) + Boolean.valueOf(this.hnadse).hashCode()) * 31) + Objects.hashCode(this.hnadsf)) * 31) + Integer.valueOf(this.hnadsg).hashCode();
        }
    }

    private c() {
    }

    public static Bitmap[] hnadsa(Context context, float f, float f2, float f3, boolean z, int i, Paint paint, Paint paint2, List<b> list) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (list == null || list.size() == 0) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "Positions empty!", new Object[0]);
            return null;
        }
        int size = list.size();
        Bitmap[] bitmapArr = new Bitmap[size];
        float f4 = f + f2;
        Bitmap bitmap = null;
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6;
            C0487c c0487c = new C0487c(f, f3, 0.0f, f2, z, list.get(i6), i);
            Bitmap hnadsa2 = hnadsa(c0487c);
            if (hnadsa2 != null) {
                bitmapArr[i7] = hnadsa2;
            } else {
                if (bitmap == null) {
                    bitmap = hnadsa(context, f3, z, paint, paint2, f, f4, f, f4);
                }
                int i8 = 40;
                switch (list.get(i7)) {
                    case LEFT:
                        i2 = (int) f;
                        i3 = (int) (f4 + f3);
                        i4 = 0;
                        i8 = i2;
                        i5 = 40;
                        break;
                    case TOP:
                        i5 = (int) f4;
                        i4 = (int) (f + f3);
                        i3 = 0;
                        break;
                    case RIGHT:
                        i2 = (int) f;
                        i4 = (int) (bitmap.getWidth() - f);
                        i3 = (int) (f4 + f3);
                        i8 = i2;
                        i5 = 40;
                        break;
                    case BOTTOM:
                        i5 = (int) f4;
                        i4 = (int) (f + f3);
                        i3 = (int) (bitmap.getHeight() - f4);
                        break;
                    case LEFT_TOP:
                        i8 = (int) (f + f3);
                        i5 = (int) (f4 + f3);
                        i4 = 0;
                        i3 = 0;
                        break;
                    case LEFT_BOTTOM:
                        i8 = (int) (f + f3);
                        i5 = (int) (f4 + f3);
                        i3 = bitmap.getHeight() - i5;
                        i4 = 0;
                        break;
                    case RIGHT_TOP:
                        i8 = (int) (f + f3);
                        i5 = (int) (f4 + f3);
                        i4 = bitmap.getWidth() - i8;
                        i3 = 0;
                        break;
                    default:
                        i8 = (int) (f + f3);
                        i5 = (int) (f4 + f3);
                        i4 = bitmap.getWidth() - i8;
                        i3 = bitmap.getHeight() - i5;
                        break;
                }
                if (i8 <= 0 || i5 <= 0 || i4 < 0 || i3 < 0 || i4 + i8 > bitmap.getWidth() || i3 + i5 > bitmap.getHeight()) {
                    com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "Invalid width or height!", new Object[0]);
                    i6 = i7 + 1;
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, i4, i3, i8, i5);
                    bitmapArr[i7] = createBitmap;
                    hnadsd.put(c0487c, new WeakReference<>(createBitmap));
                }
            }
            i6 = i7 + 1;
        }
        return bitmapArr;
    }

    private static Bitmap hnadsa(C0487c c0487c) {
        if (hnadsd.containsKey(c0487c)) {
            WeakReference<Bitmap> weakReference = hnadsd.get(c0487c);
            if (weakReference != null && weakReference.get() != null) {
                return weakReference.get();
            }
            hnadsd.remove(c0487c);
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "bitmap recycled", new Object[0]);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "notInCache", new Object[0]);
        return null;
    }

    private static Bitmap hnadsa(Context context, float f, boolean z, Paint paint, Paint paint2, float f2, float f3, float f4, float f5) {
        Canvas canvas = new Canvas();
        float f6 = (2.0f * f) + 40.0f;
        RectF rectF = new RectF(0.0f, 0.0f, f6, f6);
        Path path = new Path();
        Bitmap createBitmap = Bitmap.createBitmap((int) (rectF.width() + f2 + f4), (int) (rectF.height() + f3 + f5), Bitmap.Config.ARGB_4444);
        canvas.setBitmap(createBitmap);
        rectF.offset(f2, f3);
        com.hihonor.adsdk.common.e.b.a.a.hnadsa(context, path, z ? 1 : 0, rectF, f);
        canvas.drawPath(path, paint);
        canvas.drawPath(path, paint2);
        return createBitmap;
    }
}
