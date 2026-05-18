package com.byazt.dmy;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.yyx.ek;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements lg {
    @Override // com.byazt.dmy.lg
    public boolean st(com.byazt.js.ix ixVar, int i, dm dmVar) {
        if (ixVar == null) {
            return false;
        }
        return ek.st(ixVar, !TextUtils.isEmpty(ixVar.aa()) ? com.byazt.mk.m.st((Context) null).st(ixVar.aa(), null, true) : com.byazt.mk.m.st((Context) null).ix(ixVar.st()), i, dmVar, false, null);
    }
}
