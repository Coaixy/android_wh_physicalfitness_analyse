package com.byazt.td;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.byazt.brl.dm;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;
import com.byazt.lr.l;
import com.byazt.pvb.mi;
import com.cdo.oaps.ad.OapsKey;

@com.byazt.od.st(st = {0, 1, 85, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<BrokenImage> {
    public volatile boolean hu;
    public String st;
    public float wd;

    public st(Context context) {
        super(context);
        this.hu = false;
    }

    private void dm() {
        mi miVar = this.rh;
        if (miVar != null) {
            miVar.st();
        }
        eb.st().ix().st(this.lg, this.st, new st.InterfaceC0162st() { // from class: com.byazt.td.st.1
            @Override // com.byazt.gnl.st.InterfaceC0162st
            public void st(final Bitmap bitmap) {
                if (bitmap == null) {
                    if (st.this.rh != null) {
                        mi miVar2 = st.this.rh;
                        st stVar = st.this;
                        miVar2.ix(stVar, stVar.st);
                        return;
                    }
                    return;
                }
                final Bitmap[] bitmapArr = new Bitmap[1];
                if (st.this.wd > 0.0f) {
                    bitmapArr[0] = dm.st(st.this.ix, bitmap, (int) st.this.wd);
                }
                dm.st(new Runnable() { // from class: com.byazt.td.st.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BrokenImage brokenImage = (BrokenImage) st.this.eb;
                        Bitmap bitmap2 = bitmapArr[0];
                        if (bitmap2 == null) {
                            bitmap2 = bitmap;
                        }
                        brokenImage.setBitmap(bitmap2);
                    }
                });
                if (st.this.rh != null) {
                    mi miVar3 = st.this.rh;
                    st stVar2 = st.this;
                    miVar3.st(stVar2, stVar2.st);
                }
            }
        });
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void eb() {
        super.eb();
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        dm();
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public BrokenImage st() {
        BrokenImage brokenImage = new BrokenImage(this.ix);
        brokenImage.st(this);
        return brokenImage;
    }

    @Override // com.byazt.lr.l, com.byazt.gnl.k
    public void re() {
        super.re();
    }

    public void st(final int i, final int i2, final int i3) {
        if (this.hu) {
            return;
        }
        this.hu = true;
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.td.st.2
            @Override // java.lang.Runnable
            public void run() {
                ((BrokenImage) st.this.eb).st(i, i2);
                ((BrokenImage) st.this.eb).st(i3);
            }
        });
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.st(str, str2);
        str.hashCode();
        if (str.equals("imageBlur")) {
            this.wd = com.byazt.brl.l.st(str2, -1.0f);
        } else if (str.equals(OapsKey.KEY_SRC)) {
            this.st = str2;
        }
    }
}
