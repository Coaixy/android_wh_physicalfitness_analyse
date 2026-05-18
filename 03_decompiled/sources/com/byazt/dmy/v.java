package com.byazt.dmy;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v {
    public static v st;
    public List<lg> ix;

    private v() {
        ArrayList arrayList = new ArrayList();
        this.ix = arrayList;
        arrayList.add(new m());
        this.ix.add(new sl());
        this.ix.add(new re());
        this.ix.add(new st());
    }

    public static v st() {
        if (st == null) {
            synchronized (v.class) {
                try {
                    if (st == null) {
                        st = new v();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(com.byazt.js.ix ixVar, int i, dm dmVar) {
        DownloadInfo ix;
        List<lg> list = this.ix;
        if (list != null && list.size() != 0 && ixVar != null) {
            if (!TextUtils.isEmpty(ixVar.aa())) {
                ix = com.byazt.mk.m.st((Context) null).st(ixVar.aa(), null, true);
            } else {
                ix = com.byazt.mk.m.st((Context) null).ix(ixVar.st());
            }
            if (ix != null && AdBaseConstants.MIME_APK.equals(ix.getMimeType())) {
                boolean z = com.byazt.ytr.st.st(ixVar.q()).st("pause_optimise_switch", 0) == 1;
                for (lg lgVar : this.ix) {
                    if (z || (lgVar instanceof sl)) {
                        if (lgVar.st(ixVar, i, dmVar)) {
                            return;
                        }
                    }
                }
                dmVar.st(ixVar);
                return;
            }
            dmVar.st(ixVar);
            return;
        }
        dmVar.st(ixVar);
    }
}
