package com.byazt.fn;

import com.byazt.hd.ax;
import com.byazt.ya.v;
import java.util.HashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 503, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements v {
    public static final Set<String> st = new HashSet();

    @Override // com.byazt.ya.v
    public void ix(String str, Throwable th) {
        boolean z = com.byazt.ya.eb.st;
    }

    @Override // com.byazt.ya.v
    public void st(String str) {
        st(str, null);
    }

    @Override // com.byazt.ya.v
    public void st(String str, Throwable th) {
        Set<String> set = st;
        if (set.contains(str)) {
            return;
        }
        ax.ix("LOTTIE", str, th);
        set.add(str);
    }
}
