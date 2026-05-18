package com.byazt.rv;

import android.content.Context;
import android.view.View;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 725, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class eb extends st {
    public eb(Context context, zw zwVar, String str, int i) {
        super(context, zwVar, str, i);
    }

    @Override // com.byazt.rv.ix, com.byazt.rv.k
    public void st(View view, m mVar) {
        if (zw.eb(this.st)) {
            return;
        }
        super.st(view, mVar);
    }
}
