package com.byazt.me;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.byazt.brl.dm;
import com.byazt.brl.k;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;
import com.byazt.hd.ax;
import com.byazt.lr.l;
import com.byazt.pvb.mi;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1064, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l<RoundImageView> {
    public int dv;
    public int eg;
    public boolean hu;
    public String nb;
    public float od;
    public float qk;
    public String st;
    public ImageView.ScaleType wd;
    public float ws;

    public ix(Context context) {
        super(context);
        this.wd = ImageView.ScaleType.FIT_XY;
        this.dv = -1;
        this.od = -1.0f;
        this.qk = -1.0f;
        this.eg = 0;
        this.ws = 50.0f;
    }

    private void s() {
        if (TextUtils.isEmpty(this.st)) {
            return;
        }
        ((RoundImageView) this.eb).setImageDrawable(null);
        if (this.st.startsWith("local://")) {
            try {
                String replace = this.st.replace("local://", "");
                if (TextUtils.equals(mi(), "raw")) {
                    ((RoundImageView) this.eb).setImageResource(k.st(this.ix, replace));
                    return;
                } else {
                    ((RoundImageView) this.eb).setImageResource(k.ix(this.ix, replace));
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (!this.st.startsWith("@")) {
            sp();
            return;
        }
        try {
            ((RoundImageView) this.eb).setImageResource(Integer.parseInt(this.st.substring(1)));
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private void sp() {
        if (this.od > 0.0f) {
            mi miVar = this.rh;
            if (miVar != null) {
                miVar.st();
            }
            eb.st().ix().st(this.lg, this.st, new st.InterfaceC0162st() { // from class: com.byazt.me.ix.1
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (ix.this.rh != null) {
                            mi miVar2 = ix.this.rh;
                            ix ixVar = ix.this;
                            miVar2.ix(ixVar, ixVar.st);
                            return;
                        }
                        return;
                    }
                    if (ix.this.rh != null) {
                        mi miVar3 = ix.this.rh;
                        ix ixVar2 = ix.this;
                        miVar3.st(ixVar2, ixVar2.st);
                    }
                    final Bitmap st = dm.st(ix.this.ix, bitmap, (int) ix.this.od);
                    if (st != null) {
                        dm.st(new Runnable() { // from class: com.byazt.me.ix.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((RoundImageView) ix.this.eb).setImageBitmap(st);
                            }
                        });
                    }
                    ix ixVar3 = ix.this;
                    if (ixVar3.hu || ixVar3.qk > 0.0f) {
                        Bitmap st2 = dm.st(ix.this.ix, bitmap, ix.this.qk > 0.0f ? (int) ix.this.qk : 10);
                        if (st2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(ix.this.ix.getResources(), st2);
                            dm.st(new Runnable() { // from class: com.byazt.me.ix.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((RoundImageView) ix.this.eb).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        mi miVar2 = this.rh;
        if (miVar2 != null) {
            miVar2.st();
        }
        com.byazt.gnl.st ix = eb.st().ix();
        com.byazt.pvb.ax axVar = this.lg;
        String str = this.st;
        T t = this.eb;
        ix.st(axVar, str, (ImageView) t, ((RoundImageView) t).getWidth(), ((RoundImageView) this.eb).getHeight(), new st.InterfaceC0162st() { // from class: com.byazt.me.ix.2
            @Override // com.byazt.gnl.st.InterfaceC0162st
            public void st(Bitmap bitmap) {
                if (bitmap == null) {
                    if (ix.this.rh != null) {
                        mi miVar3 = ix.this.rh;
                        ix ixVar = ix.this;
                        miVar3.ix(ixVar, ixVar.st);
                        return;
                    }
                    return;
                }
                if (ix.this.rh != null) {
                    mi miVar4 = ix.this.rh;
                    ix ixVar2 = ix.this;
                    miVar4.st(ixVar2, ixVar2.st);
                }
            }
        });
        if (this.hu || this.qk > 0.0f) {
            eb.st().ix().st(this.lg, this.st, new st.InterfaceC0162st() { // from class: com.byazt.me.ix.3
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap st = dm.st(ix.this.ix, bitmap, ix.this.qk > 0.0f ? (int) ix.this.qk : 10);
                    dm.st(new Runnable() { // from class: com.byazt.me.ix.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (st != null) {
                                ((RoundImageView) ix.this.eb).setBackground(new BitmapDrawable(ix.this.ix.getResources(), st));
                            }
                        }
                    });
                }
            });
        }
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
    /* renamed from: dm, reason: merged with bridge method [inline-methods] */
    public RoundImageView st() {
        RoundImageView roundImageView = new RoundImageView(this.ix);
        roundImageView.st(this);
        return roundImageView;
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void eb() {
        super.eb();
        ((RoundImageView) this.eb).post(new Runnable() { // from class: com.byazt.me.ix.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((RoundImageView) ix.this.eb).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(drawable)) {
                    return;
                }
                oO00o00.OooO00o(drawable).start();
            }
        });
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        s();
        ((RoundImageView) this.eb).setScaleType(this.wd);
        ((RoundImageView) this.eb).setBorderColor(this.sp);
        ((RoundImageView) this.eb).setCornerRadius(this.gu);
        ((RoundImageView) this.eb).setBorderWidth(this.s);
        int i = this.dv;
        if (i != -1) {
            ((RoundImageView) this.eb).setColorFilter(i);
        }
        ((RoundImageView) this.eb).setEraseEnabled(this.eg == 1);
        ((RoundImageView) this.eb).setEraseRadius(this.ws);
    }

    public String mi() {
        return this.nb;
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void re() {
        super.re();
        Drawable drawable = ((RoundImageView) this.eb).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(drawable)) {
            return;
        }
        oO00o00.OooO00o(drawable).stop();
    }

    public void sl(String str) {
        this.st = str;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        T t;
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.wd = v(str2);
                break;
            case "imageBlur":
                this.od = com.byazt.brl.l.st(str2, -1.0f);
                break;
            case "eraseRadius":
                float st = com.byazt.brl.l.st(str2, 50.0f);
                this.ws = st;
                T t2 = this.eb;
                if (t2 != 0) {
                    ((RoundImageView) t2).setEraseRadius(st);
                    break;
                }
                break;
            case "isBgGaussianBlur":
                this.hu = com.byazt.brl.l.st(str2, false);
                break;
            case "src":
                this.st = str2;
                break;
            case "erase":
                int st2 = com.byazt.brl.l.st(str2, 0);
                this.eg = st2;
                if (st2 == 1 && (t = this.eb) != 0) {
                    ((RoundImageView) t).setEraseEnabled(true);
                    break;
                }
                break;
            case "tintColor":
                this.dv = com.byazt.brl.st.st(str2);
                break;
            case "imageBgBlur":
                this.qk = com.byazt.brl.l.st(str2, -1.0f);
                break;
        }
    }

    public void ix(Drawable drawable) {
        ((RoundImageView) this.eb).setImageDrawable(drawable);
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void st(String str, Map<String, Object> map) {
        this.mi = (com.byazt.lr.st) ix((l) this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(wy());
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        st(this.mi, str, arrayList.toArray());
    }

    private void st(l lVar, String str, Object... objArr) {
        List<l<View>> mi;
        if (lVar == null) {
            return;
        }
        lVar.st(str, objArr);
        if (!(lVar instanceof com.byazt.lr.st) || (mi = ((com.byazt.lr.st) lVar).mi()) == null || mi.isEmpty()) {
            return;
        }
        Iterator<l<View>> it = mi.iterator();
        while (it.hasNext()) {
            st(it.next(), str, objArr);
        }
    }
}
