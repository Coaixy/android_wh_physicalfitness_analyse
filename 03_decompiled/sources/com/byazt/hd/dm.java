package com.byazt.hd;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 874, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class dm extends TouchDelegate {
    public int eb;
    public Rect ix;
    public boolean k;
    public Rect l;
    public View st;

    public dm(Rect rect, View view) {
        super(rect, view);
        this.ix = rect;
        this.eb = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        Rect rect2 = new Rect(rect);
        this.l = rect2;
        int i = this.eb;
        rect2.inset(-i, -i);
        this.st = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 2) {
                boolean z2 = this.k;
                z = z2 ? this.l.contains(x, y) : true;
                r5 = z2;
            } else {
                if (action == 3) {
                    boolean z3 = this.k;
                    this.k = false;
                    r5 = z3;
                    z = true;
                }
                z = true;
                r5 = false;
            }
        } else if (this.ix.contains(x, y)) {
            this.k = true;
            z = true;
        } else {
            this.k = false;
            z = true;
            r5 = false;
        }
        if (!r5) {
            return false;
        }
        View view = this.st;
        if (z) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f = -(this.eb * 2);
            motionEvent.setLocation(f, f);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
