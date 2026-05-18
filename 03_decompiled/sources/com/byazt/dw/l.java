package com.byazt.dw;

import com.byazt.aw.i;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends re {
    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        char st = st(i, str);
        return (com.byazt.lu.st.ix(st) || st == '$') ? st(str, i, deque) : stVar.st(str, i, deque);
    }

    private int st(String str, int i, Deque<com.byazt.zle.st> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char st = st(i2, str);
            if (!com.byazt.lu.st.ix(st) && !com.byazt.lu.st.l(st) && '.' != st && '[' != st && ']' != st && '_' != st && '$' != st) {
                break;
            }
            i3++;
        }
        String substring = str.substring(i, i2);
        if (com.byazt.pob.st.st(substring) != null) {
            deque.push(new com.byazt.aw.mi(substring));
        } else {
            deque.push(new i(substring));
        }
        return i2;
    }
}
