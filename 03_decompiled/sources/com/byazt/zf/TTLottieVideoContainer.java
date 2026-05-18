package com.byazt.zf;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.u.ix;

@com.byazt.od.st(st = {0, 1, 318, 1478})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTLottieVideoContainer extends FrameLayout implements com.byazt.u.ix {
    public ix.st st;

    public TTLottieVideoContainer(Context context) {
        super(context);
    }

    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.byazt.u.ix
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(ix.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.u.ix
    public void st(com.byazt.u.st stVar) {
    }

    @Override // com.byazt.u.ix
    public void st(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }
}
