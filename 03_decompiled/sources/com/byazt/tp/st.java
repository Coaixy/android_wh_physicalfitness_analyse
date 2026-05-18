package com.byazt.tp;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.mr.e;
import com.byazt.mr.g;
import com.byazt.mr.x;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 477, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {

    public interface ix {
        void st(int i, String str, Throwable th);

        void st(e eVar, com.byazt.tp.ix ixVar);
    }

    @com.byazt.od.st(st = {0, 1, 477, 230})
    /* renamed from: com.byazt.tp.st$st, reason: collision with other inner class name */
    public static class C0285st implements ix {
        @Override // com.byazt.tp.st.ix
        public void st(int i, String str, Throwable th) {
        }

        @Override // com.byazt.tp.st.ix
        public void st(e eVar, com.byazt.tp.ix ixVar) {
        }
    }

    public static C0285st ix() {
        return new C0285st();
    }

    public void st() {
    }

    public void st(com.byazt.yi.ix ixVar, ix ixVar2, int i, int i2, String str) {
        st(ixVar, ixVar2, i, i2, ImageView.ScaleType.CENTER_INSIDE, str);
    }

    public void st(com.byazt.yi.ix ixVar, ix ixVar2, int i, int i2, String str, int i3, g gVar, boolean z) {
        st(ixVar, ixVar2, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, gVar, z);
    }

    public void st(com.byazt.yi.ix ixVar, final ix ixVar2, int i, int i2, ImageView.ScaleType scaleType, String str) {
        com.byazt.va.ix.st(ixVar.st).key(ixVar.ix).width(i).height(i2).cacheDir(str).config(Bitmap.Config.RGB_565).scaleType(scaleType).requestTime(!TextUtils.isEmpty(str)).to(new x() { // from class: com.byazt.tp.st.1
            @Override // com.byazt.mr.x
            public void onFailed(int i3, String str2, Throwable th) {
                st.this.st(i3, str2, th, ixVar2);
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e eVar) {
                st.this.st(eVar, ixVar2);
            }
        });
        st();
    }

    public void st(com.byazt.yi.ix ixVar, final ix ixVar2, int i, int i2, ImageView.ScaleType scaleType, String str, int i3, g gVar, boolean z) {
        com.byazt.va.ix.st(ixVar.st).key(ixVar.ix).width(i).height(i2).cacheDir(str).config(Bitmap.Config.RGB_565).scaleType(scaleType).loadSetp(gVar).headers(z).requestTime(!TextUtils.isEmpty(str)).to(new x() { // from class: com.byazt.tp.st.2
            @Override // com.byazt.mr.x
            public void onFailed(int i4, String str2, Throwable th) {
                st.this.st(i4, str2, th, ixVar2);
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e eVar) {
                st.this.st(eVar, ixVar2);
            }
        }, i3);
        st();
    }

    public void st(e eVar, ix ixVar) {
        if (ixVar != null) {
            Object result = eVar.getResult();
            int st = st(eVar);
            if (result instanceof byte[]) {
                ixVar.st(eVar, new com.byazt.tp.ix((byte[]) result, st));
            } else if (result instanceof Bitmap) {
                ixVar.st(eVar, new com.byazt.tp.ix((Bitmap) result, st));
            } else {
                ixVar.st(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int st(e eVar) {
        Map<String, String> headers = eVar.getHeaders();
        if (headers == null) {
            return 0;
        }
        try {
            String str = headers.get("image_size");
            if (str == null || !(str instanceof String)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public void st(int i, String str, Throwable th, ix ixVar) {
        if (ixVar != null) {
            ixVar.st(i, str, th);
        }
    }
}
