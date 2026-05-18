package com.byazt.zp;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Interpolator {
    public PointF eb;
    public PointF ix;
    public PointF k;
    public PointF l;
    public PointF st;

    public st(PointF pointF, PointF pointF2) throws IllegalArgumentException {
        this.l = new PointF();
        this.k = new PointF();
        this.eb = new PointF();
        float f = pointF.x;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("startX value must be in the range [0, 1]");
        }
        float f2 = pointF2.x;
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("endX value must be in the range [0, 1]");
        }
        this.st = pointF;
        this.ix = pointF2;
    }

    private float k(float f) {
        PointF pointF = this.eb;
        PointF pointF2 = this.st;
        float f2 = pointF2.x * 3.0f;
        pointF.x = f2;
        PointF pointF3 = this.k;
        float f3 = ((this.ix.x - pointF2.x) * 3.0f) - f2;
        pointF3.x = f3;
        PointF pointF4 = this.l;
        float f4 = (1.0f - pointF.x) - f3;
        pointF4.x = f4;
        return f * (pointF.x + ((pointF3.x + (f4 * f)) * f));
    }

    private float l(float f) {
        return this.eb.x + (f * ((this.k.x * 2.0f) + (this.l.x * 3.0f * f)));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return st(ix(f));
    }

    public float ix(float f) {
        float f2 = f;
        for (int i = 1; i < 14; i++) {
            float k = k(f2) - f;
            if (Math.abs(k) < 0.001d) {
                break;
            }
            f2 -= k / l(f2);
        }
        return f2;
    }

    public float st(float f) {
        PointF pointF = this.eb;
        PointF pointF2 = this.st;
        float f2 = pointF2.y * 3.0f;
        pointF.y = f2;
        PointF pointF3 = this.k;
        float f3 = ((this.ix.y - pointF2.y) * 3.0f) - f2;
        pointF3.y = f3;
        PointF pointF4 = this.l;
        float f4 = (1.0f - pointF.y) - f3;
        pointF4.y = f4;
        return f * (pointF.y + ((pointF3.y + (f4 * f)) * f));
    }

    public st(float f, float f2, float f3, float f4) {
        this(new PointF(f, f2), new PointF(f3, f4));
    }
}
