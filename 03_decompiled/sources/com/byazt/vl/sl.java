package com.byazt.vl;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 445, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements com.byazt.pc.re {
    public com.byazt.rf.eb st;

    public sl(com.byazt.rf.eb ebVar) {
        this.st = ebVar;
    }

    @Override // com.byazt.pc.re
    public void ix(String str) {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.l(str);
        }
    }

    @Override // com.byazt.pc.re
    public void st(String str) {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.st(str);
        }
    }

    @Override // com.byazt.pc.re
    public void st(String str, byte[] bArr) {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.st(str, bArr);
        }
    }

    @Override // com.byazt.pc.re
    public void st(String str, String str2) {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.ix(str, str2);
        }
    }

    @Override // com.byazt.pc.re
    public com.byazt.pc.eb st() {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar == null) {
            return null;
        }
        return new v(ebVar.st());
    }

    @Override // com.byazt.pc.re
    public void st(final com.byazt.pc.l lVar) {
        com.byazt.rf.eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.st(new com.byazt.ng.st() { // from class: com.byazt.vl.sl.1
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (lVar != null) {
                        lVar.st(new re(kVar), new mi(ixVar));
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    if (lVar != null) {
                        lVar.st(new re(kVar), iOException);
                    }
                }
            });
        }
    }
}
