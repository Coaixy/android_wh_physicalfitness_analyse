package com.byazt.pe;

import android.annotation.SuppressLint;
import android.content.Context;

@com.byazt.od.st(st = {0, 1, 1541, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends mi {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile re st;

    private re(Context context) {
        super(context);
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
}
