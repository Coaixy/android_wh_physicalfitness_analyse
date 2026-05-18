package com.byazt.dq;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 225, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e {
    public static Object st(com.byazt.wi.st stVar) {
        lg st;
        if (stVar == null || (st = st(stVar.st())) == null) {
            return null;
        }
        return st.st(null, stVar.ix());
    }

    public static lg st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "toNumber":
                return new t();
            case "toString":
                return new ax();
            case "formatDecimal":
                return new mi();
            case "modArray":
                return new m();
            case "find":
                return new re();
            case "size":
                return new v();
            case "chunk":
                return new st();
            case "exist":
                return new eb();
            case "split":
                return new sl();
            case "decodeUrl":
                return new ix();
            case "translate":
                return new ek();
            case "encodeUrl":
                return new k();
            case "isDigit":
                return new dm();
            default:
                return null;
        }
    }
}
