package com.byazt.so;

import android.content.Context;
import android.text.TextUtils;
import android.widget.EditText;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 677, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<EditText> {
    public int dv;
    public int eg;
    public float hu;
    public String mj;
    public String nb;
    public int od;
    public String qk;
    public int st;
    public int wd;
    public String ws;

    public st(Context context) {
        super(context);
        this.st = 1;
        this.dv = Integer.MAX_VALUE;
        this.eg = 2;
    }

    private int sl(String str) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int v(String str) {
        char c;
        switch (str.hashCode()) {
            case -1034364087:
                if (str.equals("number")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3556653:
                if (str.equals("text")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 96619420:
                if (str.equals("email")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 106642798:
                if (str.equals("phone")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1216985755:
                if (str.equals("password")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 128;
        }
        if (c == 1) {
            return 3;
        }
        if (c != 2) {
            return c != 3 ? 1 : 32;
        }
        return 2;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((EditText) this.eb).setInputType(this.st);
        ((EditText) this.eb).setText(this.ws);
        ((EditText) this.eb).setTextSize(1, this.hu);
        ((EditText) this.eb).setTextColor(this.wd);
        ((EditText) this.eb).setLines(this.od);
        ((EditText) this.eb).setMaxLines(this.dv);
        ((EditText) this.eb).setGravity(this.eg);
        ((EditText) this.eb).setHint(this.mj);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public EditText st() {
        UGEditText uGEditText = new UGEditText(this.ix);
        uGEditText.st(this);
        return uGEditText;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "textAlign":
                this.eg = sl(str2);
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
            case "hint":
                this.mj = str2;
                break;
            case "text":
                this.ws = str2;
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
            case "inputType":
                this.st = v(str2);
                break;
        }
    }
}
