package com.opos.cmn.module.ui;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private int[] f7516a = {-999, -999, -999, -999};

    public abstract void a(View view, int[] iArr);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a(view, this.f7516a);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int[] iArr = this.f7516a;
        if (iArr != null && iArr.length >= 4) {
            if (motionEvent.getAction() == 0) {
                this.f7516a[0] = (int) motionEvent.getX();
                this.f7516a[1] = (int) motionEvent.getY();
            } else if (1 == motionEvent.getAction()) {
                this.f7516a[2] = (int) motionEvent.getX();
                this.f7516a[3] = (int) motionEvent.getY();
            } else if (2 == motionEvent.getAction()) {
                int[] iArr2 = this.f7516a;
                if (iArr2[0] == -999 && iArr2[1] == -999) {
                    iArr2[0] = (int) motionEvent.getX();
                    this.f7516a[1] = (int) motionEvent.getY();
                } else {
                    iArr2[2] = (int) motionEvent.getX();
                    this.f7516a[3] = (int) motionEvent.getY();
                }
            }
        }
        return false;
    }
}
