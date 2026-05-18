package com.byazt.oi;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.brl.dm;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;
import com.byazt.lr.l;
import com.byazt.ya.k;
import com.byazt.ya.lg;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 19, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l<UgenLottieView> {
    public ImageView.ScaleType dv;

    @Deprecated
    public boolean eg;
    public final Map<String, Integer> hu;
    public float lk;
    public boolean mj;
    public ImageView.ScaleType nb;
    public String od;
    public float or;
    public boolean qk;
    public String st;
    public HashMap<String, Bitmap> wd;
    public int ws;

    @com.byazt.od.st(st = {0, 1, 19, 81})
    /* renamed from: com.byazt.oi.ix$1, reason: invalid class name */
    public class AnonymousClass1 implements k {
        public AnonymousClass1() {
        }

        @Override // com.byazt.ya.k
        public Bitmap st(final lg lgVar) {
            final String str;
            if (lgVar == null) {
                return null;
            }
            String ax = lgVar.ax();
            String t = lgVar.t();
            if (!TextUtils.isEmpty(ax) && TextUtils.isEmpty(t)) {
                str = com.byazt.zt.ix.st(ax, ix.this.k);
            } else if (!TextUtils.isEmpty(t) && TextUtils.isEmpty(ax)) {
                str = com.byazt.zt.ix.st(t, ix.this.k);
            } else if (TextUtils.isEmpty(t) || TextUtils.isEmpty(ax)) {
                str = null;
            } else {
                str = com.byazt.zt.ix.st(ax, ix.this.k) + com.byazt.zt.ix.st(t, ix.this.k);
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bitmap bitmap = ix.this.wd.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            Integer num = ix.this.hu.get(str);
            if (num == null || num.intValue() == 2) {
                ix.this.hu.put(str, 1);
            } else if (num.intValue() == 1) {
                return null;
            }
            eb.st().ix().st(ix.this.lg, str, new st.InterfaceC0162st() { // from class: com.byazt.oi.ix.1.1
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(Bitmap bitmap2) {
                    if (bitmap2 == null) {
                        ix.this.hu.put(str, 2);
                        return;
                    }
                    final Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lgVar.st(), lgVar.ix(), false);
                    ix.this.wd.put(str, createScaledBitmap);
                    ix.this.hu.remove(str);
                    dm.st(new Runnable() { // from class: com.byazt.oi.ix.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ((UgenLottieView) ix.this.eb).st(lgVar.sl(), createScaledBitmap);
                        }
                    });
                }
            });
            return ix.this.wd.get(str);
        }
    }

    public ix(Context context) {
        super(context);
        this.od = "images";
        this.or = 1.0f;
        this.hu = new ConcurrentHashMap();
        this.nb = ImageView.ScaleType.FIT_CENTER;
        this.dv = ImageView.ScaleType.FIT_XY;
        this.wd = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private ImageView.ScaleType sl(String str) {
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

    private ImageView.ScaleType t(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            default:
                return scaleType;
        }
    }

    private String v(String str) {
        return (!TextUtils.isEmpty(str) && str.contains("local")) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    public void dm() {
        ((UgenLottieView) this.eb).st();
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UgenLottieView st() {
        UgenLottieView ugenLottieView = new UgenLottieView(this.ix);
        ugenLottieView.st(this);
        return ugenLottieView;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((UgenLottieView) this.eb).setProgress(this.lk);
        if (this.or <= 0.0f) {
            this.or = 1.0f;
        }
        ((UgenLottieView) this.eb).setSpeed(this.or);
        if (this.st.startsWith("local")) {
            ((UgenLottieView) this.eb).setAnimation(v(this.st));
            ((UgenLottieView) this.eb).setImageAssetsFolder(this.od);
        } else {
            ((UgenLottieView) this.eb).setAnimationFromUrl(this.st);
        }
        ((UgenLottieView) this.eb).setImageAssetDelegate(new AnonymousClass1());
        if (z()) {
            ((UgenLottieView) this.eb).setScaleType(this.dv);
        } else {
            ((UgenLottieView) this.eb).setScaleType(this.nb);
        }
        if (z()) {
            ((UgenLottieView) this.eb).setRepeatCount(this.ws);
        } else {
            ((UgenLottieView) this.eb).st(this.eg);
        }
        dm();
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
                this.dv = t(str2);
                break;
            case "scaleType":
                this.nb = sl(str2);
                break;
            case "progress":
                this.lk = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "imagePath":
                this.od = str2;
                break;
            case "autoReverse":
                this.qk = com.byazt.brl.l.st(str2, false);
                break;
            case "src":
                this.st = str2;
                break;
            case "loop":
                if (z()) {
                    this.ws = com.byazt.brl.l.st(str2, 0);
                    break;
                } else {
                    this.eg = com.byazt.brl.l.st(str2, false);
                    break;
                }
            case "speed":
                this.or = com.byazt.brl.l.st(str2, 1.0f);
                break;
            case "autoPlay":
                this.mj = com.byazt.brl.l.st(str2, false);
                break;
            case "autoplay":
                this.mj = com.byazt.brl.l.st(str2, true);
                break;
        }
    }
}
