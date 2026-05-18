package com.byazt.dw;

import com.byazt.aw.ek;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends re {
    private boolean st(String str, int i, Deque<com.byazt.zle.st> deque) {
        if ('-' != st(i, str)) {
            return com.byazt.lu.st.l(st(i, str));
        }
        if (deque.peek() != null && !com.byazt.pob.l.st(deque.peek().st())) {
            return false;
        }
        if (com.byazt.lu.st.l(st(i + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
    }

    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        char st;
        if (!st(str, i, deque)) {
            return stVar.st(str, i, deque);
        }
        int i2 = st(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            st = st(i2, str);
            if (com.byazt.lu.st.l(st) || (!z && st == '.')) {
                i2++;
                if (st == '.') {
                    z = true;
                }
            }
        }
        if (st != '.') {
            deque.push(new ek(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
