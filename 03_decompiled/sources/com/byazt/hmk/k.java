package com.byazt.hmk;

import android.text.TextUtils;
import com.byazt.un.eb;

@com.byazt.od.st(st = {0, 1, 977, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public eb.st ix;
    public String st;

    public k(eb.st stVar) {
        this.ix = stVar;
        if (stVar == null || TextUtils.isEmpty(stVar.st) || TextUtils.equals("00000000-0000-0000-0000-000000000000", stVar.st)) {
            this.st = "error";
        }
    }

    public String getType() {
        return this.st;
    }

    public eb.st st() {
        return this.ix;
    }

    public k(String str) {
        this.st = str;
    }
}
