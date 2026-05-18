package com.byazt.dw;

import com.byazt.aw.jf;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends re {
    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        if ('(' != st(i, str)) {
            return stVar.st(str, i, deque);
        }
        deque.push(new jf(com.byazt.pob.k.LEFT_PAREN));
        return i + 1;
    }
}
