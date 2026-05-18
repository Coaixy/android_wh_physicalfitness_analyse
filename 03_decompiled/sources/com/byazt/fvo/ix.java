package com.byazt.fvo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.ct.k;
import com.byazt.kf.st;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 1976, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile ix st;
    public Context ix;
    public final com.byazt.kf.st l;

    private ix(Context context) {
        Map<String, Object> map;
        this.ix = context == null ? com.byazt.cm.ix.getContext() : context.getApplicationContext();
        st.C0201st c0201st = new st.C0201st();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        st.C0201st st2 = c0201st.st(10000L, timeUnit).ix(10000L, timeUnit).l(10000L, timeUnit).st(true);
        if (k.st() && (map = k.st) != null) {
            Object obj = map.get("case_id");
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                st2.st(new k.st());
            }
        }
        com.byazt.kf.st st3 = st2.st();
        this.l = st3;
        com.byazt.lx.k st4 = st3.re().st();
        if (st4 != null) {
            st4.st(16);
        }
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix(com.byazt.cm.ix.getContext());
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.kf.st ix() {
        return this.l;
    }
}
