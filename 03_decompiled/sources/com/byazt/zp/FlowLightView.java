package com.byazt.zp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.byazt.hd.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1707})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class FlowLightView extends View {
    public LinearGradient ax;
    public int dm;
    public int eb;
    public final List<st> ek;
    public Rect ix;
    public int k;
    public int l;
    public int[] lg;
    public Bitmap m;
    public int mi;
    public int re;
    public Xfermode sl;
    public Rect st;
    public PorterDuff.Mode t;
    public Paint v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 192})
    public static class st {
        public int ix = 0;
        public final int st;

        public st(int i) {
            this.st = i;
        }

        public void st() {
            this.ix += this.st;
        }
    }

    public FlowLightView(Context context) {
        super(context);
        this.t = PorterDuff.Mode.DST_IN;
        this.ek = new ArrayList();
        st();
    }

    private void st() {
        this.l = i.eb(getContext(), "tt_splash_unlock_image_arrow");
        this.k = Color.parseColor("#00ffffff");
        this.eb = Color.parseColor("#ffffffff");
        int parseColor = Color.parseColor("#00ffffff");
        this.re = parseColor;
        this.mi = 10;
        this.dm = 40;
        this.lg = new int[]{this.k, this.eb, parseColor};
        setLayerType(1, null);
        this.v = new Paint(1);
        this.m = BitmapFactory.decodeResource(getResources(), this.l);
        this.sl = new PorterDuffXfermode(this.t);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.m, this.st, this.ix, this.v);
        canvas.save();
        Iterator<st> it = this.ek.iterator();
        while (it.hasNext()) {
            st next = it.next();
            this.ax = new LinearGradient(next.ix, 0.0f, next.ix + this.dm, this.mi, this.lg, (float[]) null, Shader.TileMode.CLAMP);
            this.v.setColor(-1);
            this.v.setShader(this.ax);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.v);
            this.v.setShader(null);
            next.st();
            if (next.ix > getWidth()) {
                it.remove();
            }
        }
        this.v.setXfermode(this.sl);
        canvas.drawBitmap(this.m, this.st, this.ix, this.v);
        this.v.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.m == null) {
            return;
        }
        this.st = new Rect(0, 0, this.m.getWidth(), this.m.getHeight());
        this.ix = new Rect(0, 0, getWidth(), getHeight());
    }

    public void st(int i) {
        this.ek.add(new st(i));
        postInvalidate();
    }
}
