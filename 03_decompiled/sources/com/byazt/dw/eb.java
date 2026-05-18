package com.byazt.dw;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends re {
    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        char st;
        int i2 = i;
        while (true) {
            st = st(i2, str);
            if (!com.byazt.lu.st.ix(st) && !com.byazt.lu.st.l(st)) {
                break;
            }
            i2++;
        }
        if (st != '(') {
            return stVar.st(str, i, deque);
        }
        deque.push(new com.byazt.aw.m(str.substring(i, i2)));
        return i2 + 1;
    }
}
