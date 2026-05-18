package com.byazt.nlq;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.brl.dm;
import com.byazt.lr.l;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.igexin.push.core.b;

@com.byazt.od.st(st = {0, 1, 15, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l<UGTextView> {
    public int dv;
    public int eg;
    public float er;

    @Deprecated
    public float fi;
    public float gv;

    @Deprecated
    public float h;
    public float hu;
    public TextUtils.TruncateAt lk;

    @Deprecated
    public TextUtils.TruncateAt mj;
    public float nb;
    public int od;
    public float or;
    public float pr;
    public int qk;
    public String st;
    public int u;
    public int wd;
    public int ws;
    public float xb;
    public boolean yx;
    public float zr;

    public ix(Context context) {
        super(context);
        this.wd = -16777216;
        this.hu = 12.0f;
        this.nb = -1.0f;
        this.od = Integer.MAX_VALUE;
        this.eg = GravityCompat.START;
        this.lk = TextUtils.TruncateAt.END;
        this.or = -1.0f;
        this.zr = 400.0f;
    }

    private int ax(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1178781136) {
            if (str.equals(TtmlNode.ITALIC)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != -1039745817) {
            if (hashCode == 3029637 && str.equals(TtmlNode.BOLD)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(PrerollVideoResponse.NORMAL)) {
                c = 2;
            }
            c = 65535;
        }
        if (c != 0) {
            return c != 1 ? 0 : 2;
        }
        return 1;
    }

    private void dm() {
        ((UGTextView) this.eb).setLineSpacing(0.0f, this.or);
    }

    private int e(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int ek(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    c = 1;
                    break;
                }
                break;
            case 3317767:
                if (str.equals(TtmlNode.LEFT)) {
                    c = 2;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 3;
                    break;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    private void s() {
        float f = this.or;
        if (f <= 3.0f) {
            ((UGTextView) this.eb).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int round = Math.round(dm.st(this.ix, (f - (this.hu * 1.2f)) / 2.0f));
            int paddingTop = ((UGTextView) this.eb).getPaddingTop() + round;
            int paddingBottom = ((UGTextView) this.eb).getPaddingBottom() + round;
            T t = this.eb;
            ((UGTextView) t).setPadding(((UGTextView) t).getPaddingLeft(), paddingTop, ((UGTextView) this.eb).getPaddingRight(), paddingBottom);
            ((UGTextView) this.eb).setLineHeight(Math.round(dm.st(this.ix, this.or)));
        }
    }

    private TextUtils.TruncateAt sl(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.mj = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.mj = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.mj = TextUtils.TruncateAt.START;
                break;
            default:
                this.mj = null;
                break;
        }
        return this.mj;
    }

    private TextUtils.TruncateAt t(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        Typeface create;
        super.ix();
        if (TextUtils.equals(b.m, this.st)) {
            this.st = "";
        }
        v(this.st);
        ((UGTextView) this.eb).setTextSize(1, this.hu);
        ((UGTextView) this.eb).setTextColor(this.wd);
        ((UGTextView) this.eb).setLines(this.qk);
        ((UGTextView) this.eb).setMaxLines(this.od);
        ((UGTextView) this.eb).setGravity(this.eg);
        ((UGTextView) this.eb).setIncludeFontPadding(false);
        ((UGTextView) this.eb).setMinTextSize(dm.st(this.ix, this.nb));
        re(this.ws);
        if (z()) {
            st(this.lk);
        } else {
            st(this.mj);
        }
        if (this.or > 0.0f) {
            if (z()) {
                s();
            } else {
                dm();
            }
        }
        int i = Build.VERSION.SDK_INT;
        ((UGTextView) this.eb).setBreakStrategy(0);
        if (!z()) {
            ((UGTextView) this.eb).setShadowLayer(this.gv, this.h, this.fi, this.u);
        } else if (this.yx) {
            if (this.gv <= 0.0f) {
                this.gv = 1.0E-5f;
            }
            ((UGTextView) this.eb).setShadowLayer(this.gv, this.pr, this.xb, this.u);
        }
        int i2 = this.dv;
        if (i2 == 1) {
            ((UGTextView) this.eb).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            create = Typeface.create(Typeface.DEFAULT, (int) this.zr, i2 == 2);
            ((UGTextView) this.eb).setTypeface(create);
        } else if (this.zr >= 500.0f) {
            ((UGTextView) this.eb).setTypeface(Typeface.DEFAULT, 1);
        }
        if (dm.st(this.ix, this.hu) > 0.0f) {
            ((UGTextView) this.eb).setLetterSpacing(this.er / dm.st(this.ix, this.hu));
        }
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UGTextView st() {
        UGTextView uGTextView = new UGTextView(this.ix);
        uGTextView.st(this);
        return uGTextView;
    }

    public void re(int i) {
        this.ws = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((UGTextView) this.eb).setPaintFlags(i);
    }

    public void v(String str) {
        this.st = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(b.m, str)) {
            this.st = "";
        }
        ((UGTextView) this.eb).setText(this.st);
    }

    public void st(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((UGTextView) this.eb).setEllipsize(truncateAt);
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.gv = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "shadowColor":
                this.u = com.byazt.brl.st.st(str2);
                this.yx = true;
                break;
            case "shadowOffsetX":
                this.pr = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.xb = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "textAlign":
                this.eg = ek(str2);
                break;
            case "textColor":
                this.wd = com.byazt.brl.st.st(str2);
                break;
            case "textStyle":
                this.dv = ax(str2);
                break;
            case "textSize":
                this.hu = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "textDecoration":
                this.ws = e(str2);
                break;
            case "shadowDx":
                this.h = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "shadowDy":
                this.fi = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "fontWeight":
                float st = com.byazt.brl.l.st(str2, -1.0f);
                this.zr = st;
                if (st < 1.0f || st > 1000.0f) {
                    this.zr = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.or = com.byazt.brl.l.st(str2, 1.0f);
                break;
            case "text":
                this.st = str2;
                break;
            case "lines":
                this.qk = com.byazt.brl.l.st(str2, 0);
                break;
            case "ellipsis":
                this.lk = t(str2);
                break;
            case "minTextSize":
                this.nb = com.byazt.brl.l.st(str2, -1.0f);
                break;
            case "maxLines":
                int st2 = com.byazt.brl.l.st(str2, Integer.MAX_VALUE);
                this.od = st2 > 0 ? st2 : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.mj = sl(str2);
                break;
            case "letterSpacing":
                this.er = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
        }
    }
}
