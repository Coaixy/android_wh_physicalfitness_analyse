package com.byazt.sq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.hv.dm;
import com.byazt.iv.tp;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 509, 1895})
@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class NativeDrawVideoTsView extends NativeVideoTsView implements View.OnClickListener {
    public int ix;
    public boolean st;

    public NativeDrawVideoTsView(Context context, zw zwVar) {
        super(context, zwVar);
        this.st = false;
        setOnClickListener(this);
        this.ix = getResources().getConfiguration().orientation;
    }

    private void dm() {
        tp.st((View) this.m, 0);
        tp.st((View) this.v, 0);
        tp.st((View) this.t, 8);
    }

    private void i() {
        sl();
        RelativeLayout relativeLayout = this.m;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            com.byazt.va.ix.st(ez.ix(this.k)).to(this.v);
            st(this.v, ez.ix(this.k));
        }
        dm();
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void ix() {
        if (this.st) {
            super.ix();
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void k() {
        int i = getResources().getConfiguration().orientation;
        if (this.ix == i) {
            super.k();
        } else {
            this.ix = i;
            tp.st(this, new tp.st() { // from class: com.byazt.sq.NativeDrawVideoTsView.2
                @Override // com.byazt.iv.tp.st
                public void st(View view) {
                    NativeDrawVideoTsView nativeDrawVideoTsView = NativeDrawVideoTsView.this;
                    if (nativeDrawVideoTsView.eb == null) {
                        return;
                    }
                    NativeDrawVideoTsView.this.st(nativeDrawVideoTsView.getWidth(), NativeDrawVideoTsView.this.getHeight());
                    NativeDrawVideoTsView.super.k();
                }
            });
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void mi() {
        this.ek = "draw_ad";
        super.mi();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.sl;
        if (imageView != null && imageView.getVisibility() == 0) {
            tp.eb(this.m);
        }
        ix();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i = this.ix;
        int i2 = configuration.orientation;
        if (i == i2) {
            return;
        }
        this.ix = i2;
        tp.st(this, new tp.st() { // from class: com.byazt.sq.NativeDrawVideoTsView.1
            @Override // com.byazt.iv.tp.st
            public void st(View view) {
                NativeDrawVideoTsView nativeDrawVideoTsView = NativeDrawVideoTsView.this;
                if (nativeDrawVideoTsView.eb == null) {
                    return;
                }
                NativeDrawVideoTsView.this.st(nativeDrawVideoTsView.getWidth(), NativeDrawVideoTsView.this.getHeight());
            }
        });
    }

    @Override // com.byazt.sq.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.sl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            i();
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.sl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            i();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.st = z;
    }

    public void st(Bitmap bitmap, int i) {
        dm.iy().st(bitmap);
        this.e = i;
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public com.byazt.r.l st(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        return new l(context, viewGroup, zwVar, str, z, z2, z3);
    }

    public NativeDrawVideoTsView(Context context, zw zwVar, String str, boolean z, boolean z2) {
        super(context, zwVar, str, z, z2);
        this.st = false;
        setOnClickListener(this);
        this.ix = getResources().getConfiguration().orientation;
    }
}
