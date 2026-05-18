package com.byazt.sk;

import android.annotation.SuppressLint;
import android.content.Context;

@com.byazt.od.st(st = {0, 1, 1481, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile l st;

    private l(Context context) {
        super(context, "ttopensdk.db");
    }

    public static l st(Context context) {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
