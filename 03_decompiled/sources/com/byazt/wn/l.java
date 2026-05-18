package com.byazt.wn;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.hd.ax;
import com.byazt.qw.eb;
import com.byazt.tmb.zw;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1338, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends eb {
    public l(Context context, zw zwVar, com.byazt.qw.ix ixVar, ViewGroup viewGroup) {
        super(context, zwVar, ixVar, viewGroup);
    }

    private JSONObject ax() {
        try {
            return new JSONObject(st.st(this.re, this.mi).st(this.re));
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }

    @Override // com.byazt.qw.eb, com.byazt.ty.k
    public int l() {
        return 8;
    }

    @Override // com.byazt.qw.eb
    public JSONObject st() {
        return ax();
    }
}
