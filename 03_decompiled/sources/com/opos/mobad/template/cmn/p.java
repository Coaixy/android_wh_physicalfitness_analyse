package com.opos.mobad.template.cmn;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class p implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private int[] f8852a = {-999, -999, -999, -999};

    public static void a(View view, p pVar) {
        if (view != null) {
            view.setOnClickListener(pVar);
            view.setOnTouchListener(pVar);
        }
    }

    public abstract void b(View view, int[] iArr);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b(view, this.f8852a);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int[] iArr = this.f8852a;
        if (iArr != null && iArr.length >= 4) {
            if (motionEvent.getAction() == 0) {
                this.f8852a[0] = (int) motionEvent.getX();
                this.f8852a[1] = (int) motionEvent.getY();
            } else if (1 == motionEvent.getAction()) {
                this.f8852a[2] = (int) motionEvent.getX();
                this.f8852a[3] = (int) motionEvent.getY();
            }
        }
        return false;
    }
}
