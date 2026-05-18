package com.byazt.dmy;

import android.text.TextUtils;
import com.byazt.yyx.ek;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements mi {
    @Override // com.byazt.dmy.mi
    public boolean st(com.byazt.js.ix ixVar, int i, dm dmVar, com.byazt.vr.l lVar) {
        if (ixVar == null) {
            return false;
        }
        return ek.st(ixVar, !TextUtils.isEmpty(ixVar.aa()) ? com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).st(ixVar.aa(), null, true) : com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).ix(ixVar.st()), i, dmVar, true, lVar);
    }
}
