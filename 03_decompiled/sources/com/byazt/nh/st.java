package com.byazt.nh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.brl.k;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.lr.l;
import com.byazt.me.RoundImageView;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.nf.mi;
import com.byazt.va.ix;
import com.cdo.oaps.ad.OapsKey;

@com.byazt.od.st(st = {0, 1, 198, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<RoundImageView> {
    public String st;
    public int wd;

    public st(Context context) {
        super(context);
        this.wd = 25;
    }

    private void dm() {
        if (TextUtils.isEmpty(this.st)) {
            return;
        }
        ((RoundImageView) this.eb).setImageDrawable(null);
        if (this.st.startsWith("local://")) {
            mi.st(new lg("UG_decode_img") { // from class: com.byazt.nh.st.1
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap decodeResource = BitmapFactory.decodeResource(st.this.ix.getResources(), k.l(st.this.ix, st.this.st.replace("local://", "")));
                    if (decodeResource != null) {
                        st.this.st(decodeResource);
                    }
                }
            });
        } else {
            ix.st(this.st).type(2).to(new x() { // from class: com.byazt.nh.st.2
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                    ax.ix("UGBlurWidget", str, th);
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e eVar) {
                    Object result = eVar.getResult();
                    if (result == null || !(result instanceof Bitmap)) {
                        return;
                    }
                    st.this.st((Bitmap) result);
                }
            }, 4);
        }
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public RoundImageView st() {
        RoundImageView roundImageView = new RoundImageView(this.ix);
        roundImageView.st(this);
        return roundImageView;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        dm();
        ((RoundImageView) this.eb).setScaleType(ImageView.ScaleType.FIT_XY);
        ((RoundImageView) this.eb).setBorderColor(this.sp);
        ((RoundImageView) this.eb).setCornerRadius(this.gu);
        ((RoundImageView) this.eb).setBorderWidth(this.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Bitmap bitmap) {
        final Bitmap st = com.byazt.qh.ix.st(this.ix, bitmap, 25);
        if (st != null) {
            mi.st(new Runnable() { // from class: com.byazt.nh.st.3
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.eb != null) {
                        ((RoundImageView) st.this.eb).setImageBitmap(st);
                    }
                }
            });
        }
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.st(str, str2);
        str.hashCode();
        if (!str.equals("blurRate")) {
            if (str.equals(OapsKey.KEY_SRC)) {
                this.st = str2;
            }
        } else {
            try {
                this.wd = Integer.parseInt(str2);
            } catch (Exception e) {
                ax.ix("UGBlurWidget", e);
            }
        }
    }
}
