package com.byazt.ahw;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.byazt.hrl.mi;
import com.byazt.hrl.re;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 959, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class dm<R extends com.byazt.hrl.re, W extends com.byazt.hrl.mi> {
    public int dm;
    public int lg;
    public int m;
    public final R mi;
    public int sl;
    public int v;
    public final Rect t = new Rect();
    public final Rect ax = new Rect();

    public dm(R r) {
        this.mi = r;
    }

    public abstract Bitmap st(Canvas canvas, Paint paint, int i, Bitmap bitmap, W w);
}
