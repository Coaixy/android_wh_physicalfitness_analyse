package com.byazt.sk;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hv.jf;

@com.byazt.od.st(st = {0, 1, 1481, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public Context ix;
    public k st;

    public ix(Context context, String str) {
        try {
            this.ix = context == null ? jf.getContext() : context.getApplicationContext();
            if (this.st == null) {
                this.st = new k(this.ix, str);
            }
        } catch (Throwable unused) {
        }
    }

    public k st() {
        return this.st;
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }
}
