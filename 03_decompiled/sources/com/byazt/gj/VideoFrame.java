package com.byazt.gj;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.TextureView;
import android.view.View;
import com.byazt.ya.lg;

@com.byazt.od.st(st = {0, 1, 28, 1959})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class VideoFrame extends View {
    public int dm;
    public ScriptIntrinsicBlur eb;
    public final Matrix ix;
    public RenderScript k;
    public final lg.st.C0314st l;
    public Bitmap mi;
    public long re;
    public final TextureView st;

    public VideoFrame(Context context, TextureView textureView, lg.st.C0314st c0314st) {
        super(context);
        this.re = -1L;
        this.mi = null;
        this.dm = 0;
        this.st = textureView;
        this.ix = new Matrix();
        this.l = c0314st;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RenderScript renderScript = this.k;
        if (renderScript != null) {
            renderScript.destroy();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.eb;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
        }
        RenderScript create = RenderScript.create(getContext());
        this.k = create;
        this.eb = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.mi;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mi.recycle();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.eb;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.eb = null;
        }
        RenderScript renderScript = this.k;
        if (renderScript != null) {
            renderScript.destroy();
            this.k = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        super.onDraw(canvas);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.re >= 40) {
            this.re = elapsedRealtime;
            TextureView textureView = this.st;
            if (textureView != null && textureView.isAvailable()) {
                float width = this.st.getWidth() / 160.0f;
                if (width > 0.0f) {
                    this.dm = (int) (this.st.getHeight() / width);
                }
                int i = this.dm;
                if (i > 0 && (bitmap2 = this.st.getBitmap(160, i)) != null) {
                    Bitmap bitmap3 = this.mi;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        this.mi.recycle();
                    }
                    this.mi = st(bitmap2, this.l.st);
                    bitmap2.recycle();
                }
            }
        }
        if (this.dm <= 0 || (bitmap = this.mi) == null || bitmap.isRecycled()) {
            return;
        }
        canvas.save();
        this.ix.reset();
        this.ix.setScale(getWidth() / 160.0f, getHeight() / this.dm);
        canvas.concat(this.ix);
        canvas.drawBitmap(this.mi, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    public Bitmap st(Bitmap bitmap, float f) {
        Bitmap bitmap2;
        try {
            RenderScript renderScript = this.k;
            if (renderScript != null && this.eb != null) {
                Allocation createFromBitmap = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation createTyped = Allocation.createTyped(this.k, createFromBitmap.getType());
                this.eb.setRadius(f);
                this.eb.setInput(createFromBitmap);
                this.eb.forEach(createTyped);
                bitmap2 = Bitmap.createBitmap(bitmap);
                try {
                    createTyped.copyTo(bitmap2);
                    createTyped.destroy();
                    createFromBitmap.destroy();
                    return bitmap2;
                } catch (Throwable th) {
                    th = th;
                    com.byazt.hd.ax.st(th);
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bitmap2 = null;
        }
    }
}
