package com.byazt.iv;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.byazt.tp.st;

@com.byazt.od.st(st = {0, 1, 111, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {

    public interface st {
        void st();

        void st(com.byazt.tp.ix ixVar, com.byazt.mr.e eVar);
    }

    public static void st(com.byazt.yi.ix ixVar, int i, int i2, final st stVar, String str, int i3, com.byazt.mr.g gVar, boolean z) {
        com.byazt.hd.ax.k("splashLoadAd", " getImageBytes url ".concat(String.valueOf(ixVar)));
        com.byazt.xn.eb.st().l().st(ixVar, new st.ix() { // from class: com.byazt.iv.g.1
            @Override // com.byazt.tp.st.ix
            public void st(com.byazt.mr.e eVar, com.byazt.tp.ix ixVar2) {
                st stVar2;
                if (ixVar2.k() && (stVar2 = st.this) != null) {
                    stVar2.st(ixVar2, eVar);
                    return;
                }
                st stVar3 = st.this;
                if (stVar3 != null) {
                    stVar3.st();
                }
            }

            @Override // com.byazt.tp.st.ix
            public void st(int i4, String str2, Throwable th) {
                st stVar2 = st.this;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }
        }, i, i2, str, i3, gVar, z);
    }

    public static Drawable st(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
