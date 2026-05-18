package com.byazt.ad;

import android.text.TextUtils;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 730, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl {
    public static final HashMap<String, t> st = new HashMap<>();

    public static void st(zw zwVar) {
        l lVar = (l) com.byazt.zx.l.st("pitaya");
        if (lVar != null && lVar.isPitayaInitSuccess() && lVar.isPitayaEnvAvailable() && v.ix() && zwVar != null && zwVar.tf() != null) {
            String kr2 = zwVar.kr();
            String bq = zwVar.bq();
            String k = zwVar.tf().k();
            if (TextUtils.isEmpty(k)) {
                return;
            }
            t tVar = new t();
            tVar.st(1);
            tVar.st(kr2);
            tVar.ix(bq);
            st.put(k, tVar);
        }
    }
}
