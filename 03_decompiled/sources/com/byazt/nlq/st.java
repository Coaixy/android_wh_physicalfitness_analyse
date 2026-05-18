package com.byazt.nlq;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 15, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<RichTextView> {
    public int dv;
    public int eg;
    public float hu;
    public String nb;
    public int od;
    public String qk;
    public String st;
    public int wd;

    public st(Context context) {
        super(context);
        this.dv = Integer.MAX_VALUE;
        this.eg = 2;
    }

    private int v(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 17;
            case "left":
                return 3;
            case "right":
                return 5;
            default:
                return 2;
        }
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((RichTextView) this.eb).setRichText(this.st);
        ((RichTextView) this.eb).setTextSize(1, this.hu);
        ((RichTextView) this.eb).setTextColor(this.wd);
        ((RichTextView) this.eb).setLines(this.od);
        ((RichTextView) this.eb).setMaxLines(this.dv);
        ((RichTextView) this.eb).setGravity(this.eg);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public RichTextView st() {
        RichTextView richTextView = new RichTextView(this.ix);
        richTextView.st(this);
        return richTextView;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "textAlign":
                this.eg = v(str2);
                break;
            case "textColor":
                this.wd = com.byazt.brl.st.st(str2);
                break;
            case "textStyle":
                this.nb = str2;
                break;
            case "textSize":
                this.hu = Float.parseFloat(str2);
                break;
            case "text":
                this.st = str2;
                break;
            case "lines":
                this.od = Integer.parseInt(str2);
                break;
            case "maxLines":
                this.dv = Integer.parseInt(str2);
                break;
            case "ellipsize":
                this.qk = str2;
                break;
        }
    }
}
