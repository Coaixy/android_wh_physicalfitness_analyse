package com.byazt.va;

import android.widget.ImageView;
import com.byazt.iv.yq;
import com.byazt.mr.ax;
import com.byazt.mr.i;
import com.byazt.tmb.mp;
import com.tencent.smtt.sdk.TbsListener;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static i ix() {
        return (i) com.byazt.zx.l.st("img_service");
    }

    public static com.byazt.ld.st st() {
        return new com.byazt.ld.st() { // from class: com.byazt.va.ix.1
            @Override // com.byazt.ld.st
            public void st(ImageView imageView, String str) {
                ix.st(com.byazt.pv.l.st(str)).to(imageView);
            }
        };
    }

    public static ax st(String str) {
        return st(ix().from(str));
    }

    public static ax st(mp mpVar) {
        return st(ix().from(mpVar.st()).width(mpVar.ix()).height(mpVar.l()).key(mpVar.mi()));
    }

    public static InputStream st(String str, String str2) {
        return ix().getCacheStream(str, str2);
    }

    private static ax st(ax axVar) {
        return yq.st() ? axVar.track(new l()) : axVar;
    }
}
