package com.byazt.mmx;

import android.content.Context;
import com.byazt.svo.UGFrameLayout;

@com.byazt.od.st(st = {0, 1, 1919, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends com.byazt.lr.st<UGFrameLayout> {
    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "onVideoProgress":
            case "onVideoFinish":
            case "onVideoPlay":
            case "onVideoResume":
            case "onVideoPause":
                ix(str, str2);
                break;
        }
    }
}
