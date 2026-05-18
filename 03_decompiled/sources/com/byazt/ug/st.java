package com.byazt.ug;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.brl.k;
import com.byazt.gnl.eb;
import com.byazt.lr.l;
import com.cdo.oaps.ad.OapsKey;

@com.byazt.od.st(st = {0, 1, 893, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<UgenGif> {
    public String st;
    public ImageView.ScaleType wd;

    public st(Context context) {
        super(context);
        this.wd = ImageView.ScaleType.FIT_CENTER;
    }

    private void dm() {
        if (TextUtils.isEmpty(this.st)) {
            return;
        }
        if (!this.st.startsWith("local://")) {
            eb.st().ix().st(this.lg, this.st, (ImageView) this.eb, null);
        } else {
            ((UgenGif) this.eb).st(k.ix(this.ix, this.st.replace("local://", "")), false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private ImageView.ScaleType v(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c = 3;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void eb() {
        super.eb();
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        dm();
        ((UgenGif) this.eb).setScaleType(this.wd);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UgenGif st() {
        UgenGif ugenGif = new UgenGif(this.ix);
        this.eb = ugenGif;
        ugenGif.st(this);
        return (UgenGif) this.eb;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.wd = v(str2);
        } else if (str.equals(OapsKey.KEY_SRC)) {
            this.st = str2;
        }
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void st(boolean z) {
        super.st(z);
        if (z) {
            ix();
        }
    }
}
