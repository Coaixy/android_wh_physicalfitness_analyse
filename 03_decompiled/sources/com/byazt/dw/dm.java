package com.byazt.dw;

import com.byazt.aw.e;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Deque;

@com.byazt.od.st(st = {0, 1, 25, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends re {
    @Override // com.byazt.dw.re
    public int st(String str, int i, Deque<com.byazt.zle.st> deque, com.byazt.jo.st stVar) {
        if (!com.byazt.lu.st.k(st(i, str))) {
            return stVar.st(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{st(i, str), st(i2, str)});
        if (com.byazt.pob.l.st(str2) != null) {
            deque.push(new e(com.byazt.pob.l.st(str2)));
            return i + 2;
        }
        String valueOf = String.valueOf(st(i, str));
        if (com.byazt.pob.l.st(valueOf) != null) {
            deque.push(new e(com.byazt.pob.l.st(valueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + valueOf + "examine:" + str.substring(0, i));
    }
}
