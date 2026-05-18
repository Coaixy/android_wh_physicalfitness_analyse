package com.byazt.dn;

import com.byazt.dn.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements l {
    @Override // com.byazt.dn.l
    public List<ix> st() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ix("update") { // from class: com.byazt.dn.eb.1
            @Override // com.byazt.dn.ix
            public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                return new com.byazt.dm.eb(lVar, str, stVar);
            }
        });
        arrayList.add(new ix("emit") { // from class: com.byazt.dn.eb.2
            @Override // com.byazt.dn.ix
            public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                return new com.byazt.dm.ix(lVar, str, stVar);
            }
        });
        arrayList.add(new ix("startAnimate") { // from class: com.byazt.dn.eb.3
            @Override // com.byazt.dn.ix
            public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                return new com.byazt.dm.k(lVar, str, stVar);
            }
        });
        return arrayList;
    }
}
