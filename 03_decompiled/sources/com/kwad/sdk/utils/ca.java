package com.kwad.sdk.utils;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ca {
    private View bqA;
    public Point bqz = new Point();
    public Rect bqx = new Rect();
    public Rect bqy = new Rect();

    public ca(View view) {
        this.bqA = view;
    }

    public final boolean WY() {
        boolean globalVisibleRect = this.bqA.getGlobalVisibleRect(this.bqx, this.bqz);
        Point point = this.bqz;
        if (point.x == 0 && point.y == 0 && this.bqx.height() == this.bqA.getHeight() && this.bqy.height() != 0 && Math.abs(this.bqx.top - this.bqy.top) > this.bqA.getHeight() / 2) {
            this.bqx.set(this.bqy);
        }
        this.bqy.set(this.bqx);
        return globalVisibleRect;
    }
}
