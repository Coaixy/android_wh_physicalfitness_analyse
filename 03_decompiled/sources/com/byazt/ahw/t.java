package com.byazt.ahw;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.byazt.hd.ax;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 959, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends dm<com.byazt.hrl.st, com.byazt.hrl.ix> {
    public static final /* synthetic */ boolean st = true;

    public t(com.byazt.hrl.st stVar) {
        super(stVar);
    }

    @Override // com.byazt.ahw.dm
    public Bitmap st(Canvas canvas, Paint paint, int i, Bitmap bitmap, com.byazt.hrl.ix ixVar) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((com.byazt.hrl.st) this.mi).d_();
            try {
                decodeStream = BitmapFactory.decodeStream(((com.byazt.hrl.st) this.mi).eb(), null, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                decodeStream = BitmapFactory.decodeStream(((com.byazt.hrl.st) this.mi).eb(), null, options2);
            }
            try {
                if (!st && decodeStream == null) {
                    throw new AssertionError();
                }
                paint.setXfermode(null);
                canvas.drawBitmap(decodeStream, 0.0f, 0.0f, paint);
                return decodeStream;
            } catch (IOException e) {
                e = e;
                bitmap2 = decodeStream;
                ax.st(e);
                return bitmap2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }
}
