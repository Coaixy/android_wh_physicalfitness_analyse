package com.byazt.tx;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

@com.byazt.od.st(st = {0, 1, 148, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements View.OnTouchListener {
    public static int l = 10;
    public int eb;
    public float ix;
    public com.byazt.fg.dm k;
    public float st;
    public RectF re = new RectF();
    public long mi = 0;
    public final int dm = 200;
    public final int lg = 3;
    public SoftReference<View> m = new SoftReference<>(null);

    public mi(com.byazt.fg.dm dmVar, int i, final ViewGroup viewGroup) {
        this.eb = l;
        this.k = dmVar;
        if (i > 0) {
            this.eb = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.byazt.tx.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    View findViewById = viewGroup.findViewById(2097610746);
                    mi.this.m = new SoftReference(findViewById);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.byazt.fg.dm dmVar;
        com.byazt.fg.dm dmVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.re = st(this.m.get());
            this.st = motionEvent.getRawX();
            this.ix = motionEvent.getRawY();
            this.mi = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.re;
            if (rectF != null && !rectF.contains(this.st, this.ix)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.st);
            float abs2 = Math.abs(rawY - this.ix);
            int ix = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs(rawX - this.st));
            int i = l;
            if (abs < i || abs2 < i) {
                if ((System.currentTimeMillis() - this.mi < 200 || (abs < 3.0f && abs2 < 3.0f)) && (dmVar = this.k) != null) {
                    dmVar.st();
                }
            } else if (rawX > this.st && ix > this.eb && (dmVar2 = this.k) != null) {
                dmVar2.st();
            }
        }
        return true;
    }

    private RectF st(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }
}
