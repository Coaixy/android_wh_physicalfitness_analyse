package com.byazt.vt;

import android.graphics.Bitmap;
import com.byazt.mr.g;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 901, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public com.byazt.mr.mi ix;
    public byte[] st;

    public eb(byte[] bArr, com.byazt.mr.mi miVar) {
        this.st = bArr;
        this.ix = miVar;
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        com.byazt.gg.re sl = lVar.sl();
        com.byazt.cq.st st = sl.st(lVar);
        try {
            g ek = lVar.ek();
            if (ek != null) {
                ek.onStep(10, null);
            }
            Bitmap st2 = st.st(this.st);
            if (st2 != null) {
                lVar.st(new t(st2, this.st, this.ix, false));
                sl.st(lVar.t()).st(lVar.getMemoryCacheKey(), st2);
            } else {
                st(1002, "decode failed bitmap null", null, lVar);
            }
            if (ek != null) {
                ek.onStep(11, st2);
            }
        } catch (Throwable th) {
            st(1002, "decode failed:" + th.getMessage(), th, lVar);
        }
    }

    private void st(int i, String str, Throwable th, com.byazt.gg.l lVar) {
        if (this.ix == null) {
            lVar.st(new v());
        } else {
            lVar.st(new dm(i, str, th));
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "decode";
    }
}
