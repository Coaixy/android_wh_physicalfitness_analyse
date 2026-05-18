package com.byazt.dn;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements dm {
    @Override // com.byazt.dn.dm
    public List<mi> st() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mi("slide") { // from class: com.byazt.dn.st.1
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.k(context);
            }
        });
        arrayList.add(new mi("tap") { // from class: com.byazt.dn.st.2
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.eb(context);
            }
        });
        arrayList.add(new mi("timer") { // from class: com.byazt.dn.st.3
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.re(context);
            }
        });
        arrayList.add(new mi("touchStart") { // from class: com.byazt.dn.st.4
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.dm(context);
            }
        });
        arrayList.add(new mi("touchEnd") { // from class: com.byazt.dn.st.5
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.mi(context);
            }
        });
        arrayList.add(new mi("animateState") { // from class: com.byazt.dn.st.6
            @Override // com.byazt.dn.mi
            public com.byazt.mjh.ix st(Context context) {
                return new com.byazt.mjh.st(context);
            }
        });
        return arrayList;
    }
}
