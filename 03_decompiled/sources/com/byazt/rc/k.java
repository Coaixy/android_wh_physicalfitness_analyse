package com.byazt.rc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Toast;

@com.byazt.od.st(st = {0, 1, 1425, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public static Toast st;

    public static void st(Context context, String str) {
        st(context, str, 0);
    }

    public static void st(Context context, String str, int i) {
        Toast st2 = st(context);
        if (st2 == null) {
            com.byazt.orw.ix.ix("TToast", "toast msg: ".concat(String.valueOf(str)));
            return;
        }
        st2.setDuration(i);
        st2.setText(String.valueOf(str));
        st2.show();
    }

    @SuppressLint({"ShowToast"})
    private static Toast st(Context context) {
        if (context == null) {
            return st;
        }
        Toast makeText = Toast.makeText(context.getApplicationContext(), "", 0);
        st = makeText;
        return makeText;
    }
}
