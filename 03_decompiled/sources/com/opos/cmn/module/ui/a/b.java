package com.opos.cmn.module.ui.a;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private int[] f7518a;

    public b(int[] iArr) {
        this.f7518a = iArr;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int[] iArr = this.f7518a;
        if (iArr != null && iArr.length >= 4) {
            if (motionEvent.getAction() == 0) {
                this.f7518a[0] = (int) motionEvent.getX();
                this.f7518a[1] = (int) motionEvent.getY();
            } else if (1 == motionEvent.getAction()) {
                this.f7518a[2] = (int) motionEvent.getX();
                this.f7518a[3] = (int) motionEvent.getY();
            }
        }
        return false;
    }
}
