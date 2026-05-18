package com.byazt.yy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.byazt.brl.dm;
import com.byazt.brl.k;
import com.byazt.brl.st;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;
import com.byazt.nlq.UGTextView;
import com.byazt.nlq.ix;

@com.byazt.od.st(st = {0, 1, 70, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public String dv;
    public st.C0129st eg;
    public String hu;
    public boolean lk;
    public boolean mj;
    public String nb;
    public String od;
    public int qk;
    public int ws;

    public st(Context context) {
        super(context);
        this.nb = "row";
    }

    private void dm() {
        if (TextUtils.isEmpty(this.hu)) {
            return;
        }
        ((UGTextView) this.eb).setCompoundDrawables(null, null, null, null);
        if (!this.hu.startsWith("local://")) {
            eb.st().ix().st(this.lg, this.hu, new st.InterfaceC0162st() { // from class: com.byazt.yy.st.1
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    dm.st(new Runnable() { // from class: com.byazt.yy.st.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            st.this.ix(new BitmapDrawable(st.this.ix.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String replace = this.hu.replace("local://", "");
            Context context = this.ix;
            ix(dm.st(context, k.ix(context, replace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void ix() {
        super.ix();
        dm();
        ((UGTextView) this.eb).setGravity(17);
    }

    @Override // com.byazt.lr.l
    public void tp() {
        super.tp();
        if (this.mj) {
            ((UGTextView) this.eb).setTextColor(((ix) this).wd);
        }
        if (this.lk) {
            if (this.zh) {
                st(this.co);
            } else {
                l(this.by);
            }
        }
    }

    @Override // com.byazt.lr.l
    public void uh() {
        super.uh();
        if (this.mj) {
            ((UGTextView) this.eb).setTextColor(this.ws);
        }
        if (this.lk) {
            if (this.zh) {
                st(this.eg);
            } else {
                l(this.qk);
            }
        }
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.nb = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.ws = com.byazt.brl.st.st(str2);
                this.mj = true;
                break;
            case "image":
                this.hu = str2;
                break;
            case "highlightImage":
                this.dv = str2;
                break;
            case "highlightBackgroundColor":
                if (com.byazt.brl.st.l(str2)) {
                    this.zh = true;
                    this.eg = com.byazt.brl.st.ix(str2);
                } else {
                    this.qk = com.byazt.brl.st.st(str2);
                    this.zh = false;
                }
                this.lk = true;
                break;
            case "highlightBackgroundImage":
                this.od = str2;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void ix(Drawable drawable) {
        char c;
        if (drawable == null) {
            return;
        }
        String str = this.nb;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 113114:
                if (str.equals("row")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            ((UGTextView) this.eb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (c == 1) {
            ((UGTextView) this.eb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (c != 2) {
            ((UGTextView) this.eb).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((UGTextView) this.eb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
