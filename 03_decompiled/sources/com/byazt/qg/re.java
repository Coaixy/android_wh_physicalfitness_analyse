package com.byazt.qg;

import android.content.Context;
import androidx.annotation.NonNull;

@com.byazt.od.st(st = {0, 1, 1591, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static volatile re st;
    public final l ix;

    private re(@NonNull Context context) {
        this.ix = new l(context);
    }

    public static re st(Context context) {
        if (st == null) {
            synchronized (re.class) {
                try {
                    if (st == null) {
                        st = new re(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st() {
        this.ix.st();
    }
}
