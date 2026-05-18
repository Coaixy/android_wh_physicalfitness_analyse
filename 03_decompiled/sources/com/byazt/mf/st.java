package com.byazt.mf;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.lr.l;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;

@com.byazt.od.st(st = {0, 1, 1876, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<UpieImageView> {
    public ImageView.ScaleType st;
    public boolean wd;

    public st(Context context) {
        super(context);
        this.st = ImageView.ScaleType.FIT_XY;
    }

    private ImageView.ScaleType v(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        zw st = com.byazt.hv.st.st(this.k);
        if (st != null) {
            ((UpieImageView) this.eb).st(com.byazt.agh.st.st(st, this.k), com.byazt.swv.st.st(st), com.byazt.agh.st.m(st));
            ((UpieImageView) this.eb).setScaleType(this.st);
        }
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UpieImageView st() {
        return new UpieImageView(this.ix, null, null, null);
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.st = v(str2);
                break;
            case "isBgGaussianBlur":
                this.wd = com.byazt.brl.l.st(str2, false);
                break;
        }
    }
}
