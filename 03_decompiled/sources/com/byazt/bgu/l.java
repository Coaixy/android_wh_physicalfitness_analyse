package com.byazt.bgu;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static int ix = 1;
    public static int l = 2;
    public static int st;
    public int k = st;
    public long eb = 0;
    public JSONObject re = null;
    public int mi = 0;
    public String dm = "";
    public String lg = "";

    public int ix() {
        return this.mi;
    }

    public boolean st() {
        return this.k == ix;
    }

    public l ix(int i) {
        this.mi = i;
        return this;
    }

    public l st(int i) {
        this.k = i;
        return this;
    }
}
