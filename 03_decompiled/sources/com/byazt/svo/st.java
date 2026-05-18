package com.byazt.svo;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.byazt.lr.st;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;

@com.byazt.od.st(st = {0, 1, 243, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.lr.st<UGFrameLayout> {
    public UGFrameLayout wd;

    @com.byazt.od.st(st = {0, 1, 243, 230})
    /* renamed from: com.byazt.svo.st$st, reason: collision with other inner class name */
    public static class C0277st extends st.C0208st {
        public int dw;

        public C0277st(com.byazt.lr.st stVar) {
            super(stVar);
            this.dw = -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int ix(String str) {
            char c;
            str.hashCode();
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -348726240:
                    if (str.equals("center_vertical")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 115029:
                    if (str.equals(Constant.MAP_KEY_TOP)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals(TtmlNode.LEFT)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1063616078:
                    if (str.equals("center_horizontal")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return 80;
                case 1:
                    return 17;
                case 2:
                    return 16;
                case 3:
                    return 48;
                case 4:
                    return 3;
                case 5:
                    return 5;
                case 6:
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.byazt.lr.st.C0208st
        /* renamed from: ix, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams st() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.st, (int) this.ix);
            layoutParams.leftMargin = (int) this.re;
            layoutParams.rightMargin = (int) this.mi;
            layoutParams.topMargin = (int) this.dm;
            layoutParams.bottomMargin = (int) this.lg;
            layoutParams.gravity = this.dw;
            return layoutParams;
        }

        @Override // com.byazt.lr.st.C0208st
        public void st(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.st(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.dw = st(str2);
            }
        }

        private int st(String str) {
            String[] split;
            if (TextUtils.isEmpty(str) || (split = str.split("\\|")) == null || split.length <= 0) {
                return -1;
            }
            int i = 0;
            for (String str2 : split) {
                i |= ix(str2);
            }
            return i;
        }
    }

    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.lr.st
    public st.C0208st dm() {
        return new C0277st(this);
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        this.wd.setEventMap(this.yi);
        super.ix();
    }

    @Override // com.byazt.lr.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout st() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.ix);
        this.wd = uGFrameLayout;
        uGFrameLayout.st(this);
        return this.wd;
    }
}
