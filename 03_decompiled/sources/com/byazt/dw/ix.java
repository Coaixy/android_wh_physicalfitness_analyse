package com.byazt.dw;

import com.byazt.aw.g;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends re {
    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        if ('\'' != st(i, str)) {
            return stVar.st(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && st(i3, str) != '\'') {
            i3++;
        }
        if (st(i3, str) != '\'') {
            throw new com.byazt.dbu.st("String expression not surrounded by '", str.substring(i));
        }
        deque.push(new g(str.substring(i2, i3)));
        return i3 + 1;
    }
}
