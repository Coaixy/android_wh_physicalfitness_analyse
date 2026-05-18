package com.byazt.ya;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 50, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public final LottieAnimationView ix;
    public boolean k;
    public final dm l;
    public final Map<String, String> st;

    public g() {
        this.st = new HashMap();
        this.k = true;
        this.ix = null;
        this.l = null;
    }

    public void ix(String str, String str2) {
        this.st.put(str, str2);
        st();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String l(String str, String str2) {
        if (this.k && this.st.containsKey(str2)) {
            return this.st.get(str2);
        }
        String st = st(str, str2);
        if (this.k) {
            this.st.put(str2, st);
        }
        return st;
    }

    public String st(String str) {
        return str;
    }

    public String st(String str, String str2) {
        return st(str2);
    }

    private void st() {
        LottieAnimationView lottieAnimationView = this.ix;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.invalidateSelf();
        }
    }

    public g(LottieAnimationView lottieAnimationView) {
        this.st = new HashMap();
        this.k = true;
        this.ix = lottieAnimationView;
        this.l = null;
    }
}
