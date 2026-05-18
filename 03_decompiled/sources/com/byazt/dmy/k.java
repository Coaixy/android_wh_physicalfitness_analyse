package com.byazt.dmy;

import android.text.TextUtils;
import com.byazt.juy.Downloader;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static k st;
    public List<mi> ix;

    private k() {
        ArrayList arrayList = new ArrayList();
        this.ix = arrayList;
        arrayList.add(new eb());
        this.ix.add(new ix());
        this.ix.add(new l());
    }

    public static k st() {
        if (st == null) {
            synchronized (v.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(com.byazt.js.ix ixVar, int i, dm dmVar, com.byazt.vr.l lVar) {
        DownloadInfo ix;
        List<mi> list = this.ix;
        if (list == null || list.size() == 0 || ixVar == null) {
            dmVar.st(ixVar);
        }
        if (!TextUtils.isEmpty(ixVar.aa())) {
            ix = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).st(ixVar.aa(), null, true);
        } else {
            ix = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).ix(ixVar.st());
        }
        if (ix == null) {
            ix = Downloader.getInstance(com.byazt.yyx.sl.getContext()).getDownloadInfo(ixVar.q());
        }
        if (ix != null && AdBaseConstants.MIME_APK.equals(ix.getMimeType())) {
            if (new m().st(ixVar, i, dmVar)) {
                return;
            }
            Iterator<mi> it = this.ix.iterator();
            while (it.hasNext()) {
                if (it.next().st(ixVar, i, dmVar, lVar)) {
                    return;
                }
            }
            dmVar.st(ixVar);
            return;
        }
        dmVar.st(ixVar);
    }
}
