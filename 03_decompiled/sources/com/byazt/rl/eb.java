package com.byazt.rl;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.byazt.hd.ax;
import com.byazt.lr.st;
import com.byazt.rl.FlexboxLayout;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 289, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends com.byazt.lr.st<FlexboxLayout> {
    public int dv;
    public int hu;
    public int nb;
    public int od;
    public int wd;

    @com.byazt.od.st(st = {0, 1, 289, 163})
    public static class st extends st.C0208st {
        public float ab;
        public int dw;
        public float gi;
        public int mp;
        public float qj;
        public int vr;
        public int wy;
        public int y;
        public int z;

        public st(com.byazt.lr.st stVar) {
            super(stVar);
            this.dw = 1;
            this.gi = 0.0f;
            this.qj = 0.0f;
            this.z = -1;
            this.ab = -1.0f;
            this.wy = -1;
            this.mp = -1;
            this.y = ViewCompat.MEASURED_SIZE_MASK;
            this.vr = ViewCompat.MEASURED_SIZE_MASK;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int eb(String str) {
            boolean z;
            str.hashCode();
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        z = false;
                        break;
                    }
                    z = -1;
                    break;
                case -1720785339:
                    if (str.equals("baseline")) {
                        z = true;
                        break;
                    }
                    z = -1;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        z = 2;
                        break;
                    }
                    z = -1;
                    break;
                case 1384876188:
                    if (str.equals("flex_start")) {
                        z = 3;
                        break;
                    }
                    z = -1;
                    break;
                case 1744442261:
                    if (str.equals("flex_end")) {
                        z = 4;
                        break;
                    }
                    z = -1;
                    break;
                default:
                    z = -1;
                    break;
            }
            switch (z) {
                case false:
                    return 4;
                case true:
                    return 3;
                case true:
                    return 2;
                case true:
                    return 0;
                case true:
                    return 1;
                default:
                    return -1;
            }
        }

        private float ix(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                ax.st(e);
                return 0.0f;
            }
        }

        private float k(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                ax.st(e);
                return -1.0f;
            }
        }

        private float l(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                ax.st(e);
                return 0.0f;
            }
        }

        @Override // com.byazt.lr.st.C0208st
        public String toString() {
            return "LayoutParams{mWidth=" + this.st + ", mHeight=" + this.ix + ", mMargin=" + this.eb + ", mMarginLeft=" + this.re + ", mMarginRight=" + this.mi + ", mMarginTop=" + this.dm + ", mMarginBottom=" + this.lg + ", mParams=" + this.x + ", mOrder=" + this.dw + ", mFlexGrow=" + this.gi + ", mFlexShrink=" + this.qj + ", mAlignSelf=" + this.z + ", mFlexBasisPercent=" + this.ab + ", mMinWidth=" + this.wy + ", mMinHeight=" + this.mp + ", mMaxWidth=" + this.y + ", mMaxHeight=" + this.vr + "} " + super.toString();
        }

        @Override // com.byazt.lr.st.C0208st
        public void st(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.st(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasisPercent":
                    this.ab = k(str2);
                    break;
                case "order":
                    this.dw = st(str2);
                    break;
                case "flexShrink":
                    this.qj = l(str2);
                    break;
                case "flexGrow":
                    this.gi = ix(str2);
                    break;
                case "alignSelf":
                    this.z = eb(str2);
                    break;
            }
        }

        @Override // com.byazt.lr.st.C0208st
        /* renamed from: ix, reason: merged with bridge method [inline-methods] */
        public FlexboxLayout.st st() {
            FlexboxLayout.st stVar = new FlexboxLayout.st((int) this.st, (int) this.ix);
            ((ViewGroup.MarginLayoutParams) stVar).leftMargin = (int) this.re;
            ((ViewGroup.MarginLayoutParams) stVar).rightMargin = (int) this.mi;
            ((ViewGroup.MarginLayoutParams) stVar).topMargin = (int) this.dm;
            ((ViewGroup.MarginLayoutParams) stVar).bottomMargin = (int) this.lg;
            stVar.l(this.dw);
            stVar.k(this.z);
            stVar.st(this.gi);
            stVar.ix(this.qj);
            stVar.l(this.ab);
            return stVar;
        }

        private int st(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                ax.st(e);
                return 1;
            }
        }
    }

    public eb(Context context) {
        super(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int ax(String str) {
        char c;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c != 2) {
            return c != 3 ? 4 : 3;
        }
        return 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int ek(String str) {
        char c;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c == 2) {
            return 2;
        }
        if (c != 3) {
            return c != 4 ? 5 : 3;
        }
        return 4;
    }

    private int sl(String str) {
        str.hashCode();
        return !str.equals("wrap") ? 0 : 1;
    }

    private int t(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.byazt.lr.st
    public st.C0208st dm() {
        return new st(this);
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
        ((FlexboxLayout) this.eb).setFlexDirection(this.wd);
        ((FlexboxLayout) this.eb).setFlexWrap(this.hu);
        ((FlexboxLayout) this.eb).setJustifyContent(this.nb);
        ((FlexboxLayout) this.eb).setAlignItems(this.dv);
        ((FlexboxLayout) this.eb).setAlignContent(this.od);
    }

    @Override // com.byazt.lr.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public FlexboxLayout st() {
        FlexboxLayout flexboxLayout = new FlexboxLayout(this.ix);
        flexboxLayout.st(this);
        return flexboxLayout;
    }

    public int v(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.dv = ax(str2);
                break;
            case "flexDirection":
                this.wd = v(str2);
                break;
            case "alignContent":
                this.od = ek(str2);
                break;
            case "flexWrap":
                this.hu = sl(str2);
                break;
            case "justifyContent":
                this.nb = t(str2);
                break;
        }
    }
}
