package com.byazt.dw;

import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class re {
    public int getIdentifier(int i, String str) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + i;
            char st = st(i3, str);
            if (!com.byazt.lu.st.ix(st) && !com.byazt.lu.st.l(st)) {
                return i3;
            }
            i2++;
        }
    }

    public int ix(int i, String str) {
        while (com.byazt.lu.st.st(st(i, str))) {
            i++;
        }
        return i;
    }

    public char st(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public abstract int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar);
}
