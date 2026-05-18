package com.byazt.sk;

import android.annotation.SuppressLint;
import android.content.Context;

@com.byazt.od.st(st = {0, 1, 1481, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile st st;

    private st(Context context) {
        super(context, "ttopensdk2.db");
    }

    public static st st(Context context) {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
