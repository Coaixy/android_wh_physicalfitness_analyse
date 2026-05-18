package com.hihonor.adsdk.reward.e;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class w implements View.OnTouchListener {
    private static final String d = "RewardTouchListener";
    private static final int e = 20;

    /* renamed from: a, reason: collision with root package name */
    protected Point f5020a = new Point();
    protected Point b = new Point();
    protected float c;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        com.hihonor.adsdk.common.b.b.hnadsc(d, "onTouch: " + action, new Object[0]);
        if (action == 0) {
            this.f5020a.set((int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action == 1) {
            if (Math.abs(motionEvent.getX() - this.f5020a.x) >= 20.0f || Math.abs(motionEvent.getY() - this.f5020a.y) >= 20.0f) {
                com.hihonor.adsdk.common.b.b.hnadsc(d, "onTouch: Slide Event", new Object[0]);
                return true;
            }
            this.b.set((int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = motionEvent.getPressure();
        } else if (action != 2) {
            com.hihonor.adsdk.common.b.b.hnadsa(d, (Object) "onTouch,other event");
        }
        return false;
    }
}
