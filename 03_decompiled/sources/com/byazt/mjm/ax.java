package com.byazt.mjm;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    @Nullable
    public lg ix() {
        return null;
    }

    public boolean l() {
        return true;
    }

    public boolean st() {
        return true;
    }

    public static ax st(final com.byazt.gs.l lVar) {
        return new ax() { // from class: com.byazt.mjm.ax.1
            @Override // com.byazt.mjm.ax
            public lg ix() {
                com.byazt.gs.k ek;
                com.byazt.gs.l lVar2 = com.byazt.gs.l.this;
                return (lVar2 == null || (ek = lVar2.ek()) == null || ek.st() == 0.0d || ek.ix() == 0.0d) ? super.ix() : new lg(ek.st(), ek.ix());
            }

            @Override // com.byazt.mjm.ax
            public boolean l() {
                com.byazt.gs.l lVar2 = com.byazt.gs.l.this;
                return lVar2 != null ? lVar2.dm() : super.l();
            }

            @Override // com.byazt.mjm.ax
            public boolean st() {
                com.byazt.gs.l lVar2 = com.byazt.gs.l.this;
                return lVar2 != null ? lVar2.lg() : super.st();
            }
        };
    }
}
