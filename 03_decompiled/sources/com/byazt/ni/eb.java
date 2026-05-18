package com.byazt.ni;

import com.byazt.ya.ax;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1383, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static final eb st = new eb();
    public final ax<String, com.byazt.ya.re> ix = new ax<>(20);

    public static eb st() {
        return st;
    }

    public com.byazt.ya.re st(String str) {
        if (str == null) {
            return null;
        }
        return this.ix.st((ax<String, com.byazt.ya.re>) str);
    }

    public void st(String str, com.byazt.ya.re reVar) {
        if (str == null) {
            return;
        }
        this.ix.st(str, reVar);
    }

    public void st(int i) {
        this.ix.st(i);
    }
}
