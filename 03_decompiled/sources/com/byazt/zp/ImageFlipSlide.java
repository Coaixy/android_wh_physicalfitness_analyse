package com.byazt.zp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import com.byazt.mr.ax;
import com.byazt.mr.e;
import com.byazt.mr.m;
import com.byazt.mr.x;
import com.byazt.qh.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1248})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ImageFlipSlide extends View {
    public final boolean dm;
    public Path eb;
    public float ix;
    public List<String> k;
    public Bitmap l;
    public final Rect mi;
    public final Rect re;
    public Paint st;

    public ImageFlipSlide(Context context, boolean z) {
        super(context);
        this.ix = 0.1f;
        this.re = new Rect();
        this.mi = new Rect();
        this.dm = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBlurPx() {
        if (this.k == null) {
            return 0;
        }
        for (int i = 0; i < this.k.size(); i++) {
            if (this.k.get(i).contains("blur")) {
                return Integer.parseInt(this.k.get(i).split("\\(")[1].split("px")[0]);
            }
        }
        return 0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.l == null) {
            return;
        }
        if (!this.dm) {
            canvas.clipPath(this.eb);
            canvas.drawBitmap(this.l, 0.0f, 0.0f, this.st);
            return;
        }
        this.re.left = (int) (r0.getWidth() * (1.0f - this.ix));
        this.re.right = this.l.getWidth();
        Rect rect = this.re;
        rect.top = 0;
        rect.bottom = this.l.getHeight();
        this.mi.left = (int) (getWidth() * (1.0f - this.ix));
        this.mi.right = getWidth();
        Rect rect2 = this.mi;
        rect2.top = 0;
        rect2.bottom = getHeight();
        canvas.drawBitmap(this.l, this.re, this.mi, this.st);
    }

    public void st(String str, String str2, List<String> list) {
        final ax key = com.byazt.cb.st.st().eb().from(str).key(str2);
        this.k = list;
        key.config(Bitmap.Config.ARGB_4444).type(2);
        if (getBlurPx() != 0) {
            key.converter(new m() { // from class: com.byazt.zp.ImageFlipSlide.1
                @Override // com.byazt.mr.m
                public Bitmap coverterTo(Bitmap bitmap) {
                    try {
                        return ix.st(ImageFlipSlide.this.getContext(), bitmap, ImageFlipSlide.this.getBlurPx());
                    } catch (Exception unused) {
                        return bitmap;
                    }
                }
            });
        }
        post(new Runnable() { // from class: com.byazt.zp.ImageFlipSlide.2
            @Override // java.lang.Runnable
            public void run() {
                key.to(new x<Bitmap>() { // from class: com.byazt.zp.ImageFlipSlide.2.1
                    @Override // com.byazt.mr.x
                    public void onFailed(int i, String str3, Throwable th) {
                    }

                    @Override // com.byazt.mr.x
                    public void onSuccess(e<Bitmap> eVar) {
                        try {
                            ImageFlipSlide imageFlipSlide = ImageFlipSlide.this;
                            imageFlipSlide.l = imageFlipSlide.st(eVar.getResult(), ImageFlipSlide.this.getWidth(), ImageFlipSlide.this.getHeight());
                        } catch (Exception unused) {
                        }
                        ImageFlipSlide.this.invalidate();
                    }
                });
            }
        });
        Paint paint = new Paint();
        this.st = paint;
        paint.setAntiAlias(true);
        this.st.setDither(true);
        if (this.dm) {
            this.st.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
        List<String> list2 = this.k;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        for (int i = 0; i < this.k.size(); i++) {
            st(colorMatrix, this.k.get(i));
        }
        this.st.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    private void st(ColorMatrix colorMatrix, String str) {
        try {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (str.startsWith("hue-rotate")) {
                colorMatrix2.setRotate(0, Integer.parseInt(str.split("\\(")[1].split("deg")[0]));
            } else {
                if (!str.startsWith("grayscale") && !str.startsWith("contrast")) {
                    if (str.startsWith("invert")) {
                        float parseInt = (Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f) * 255.0f;
                        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, parseInt, 0.0f, -1.0f, 0.0f, 0.0f, parseInt, 0.0f, 0.0f, -1.0f, 0.0f, parseInt, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    } else if (str.startsWith("sepia")) {
                        float parseInt2 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                        colorMatrix2.setScale(parseInt2, parseInt2, 1.0f, 1.0f);
                    } else if (str.startsWith("brightness")) {
                        float parseInt3 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                        colorMatrix2.setScale(parseInt3, parseInt3, parseInt3, 1.0f);
                    }
                }
                colorMatrix2.setSaturation(Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f);
            }
            colorMatrix.postConcat(colorMatrix2);
        } catch (Exception unused) {
        }
    }

    public void st(float f) {
        this.ix = f;
        invalidate();
    }

    public void st(Path path) {
        this.eb = path;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap st(Bitmap bitmap, int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i;
        float f2 = (width * 1.0f) / f;
        float f3 = i2;
        float f4 = (height * 1.0f) / f3;
        Matrix matrix = new Matrix();
        int i6 = 0;
        if (f4 > f2) {
            int i7 = (int) (f3 * f2);
            float f5 = 1.0f / f2;
            matrix.setScale(f5, f5);
            i4 = i7;
            i3 = width;
            i5 = (height / 2) - (i7 / 2);
        } else {
            int i8 = (int) (f * f4);
            float f6 = 1.0f / f4;
            matrix.setScale(f6, f6);
            i3 = i8;
            i4 = height;
            i5 = 0;
            i6 = (width / 2) - (i8 / 2);
        }
        return Bitmap.createBitmap(bitmap, i6, i5, i3, i4, matrix, false);
    }
}
