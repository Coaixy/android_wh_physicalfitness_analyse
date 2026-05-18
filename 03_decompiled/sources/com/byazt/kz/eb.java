package com.byazt.kz;

import android.util.SparseArray;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1094, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public final SparseArray<Object> st = new SparseArray<>();

    private eb() {
    }

    public static eb st() {
        return new eb();
    }

    public SparseArray<Object> ix() {
        return this.st;
    }

    public eb st(int i) {
        this.st.put(-999900, Integer.valueOf(i));
        return this;
    }

    public eb st(String str) {
        this.st.put(-999901, str);
        return this;
    }

    public eb st(boolean z) {
        this.st.put(-999903, Boolean.valueOf(z));
        return this;
    }

    public eb st(SparseArray<Object> sparseArray) {
        this.st.put(-999902, sparseArray);
        return this;
    }
}
