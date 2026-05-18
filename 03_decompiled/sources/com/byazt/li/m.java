package com.byazt.li;

import android.view.View;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static int ix(RecyclerView.g gVar, dm dmVar, View view, View view2, RecyclerView.lg lgVar, boolean z) {
        if (lgVar.q() == 0 || gVar.k() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return gVar.k();
        }
        return (int) (((dmVar.ix(view2) - dmVar.st(view)) / (Math.abs(lgVar.k(view) - lgVar.k(view2)) + 1)) * gVar.k());
    }

    public static int st(RecyclerView.g gVar, dm dmVar, View view, View view2, RecyclerView.lg lgVar, boolean z, boolean z2) {
        if (lgVar.q() == 0 || gVar.k() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (gVar.k() - Math.max(lgVar.k(view), lgVar.k(view2))) - 1) : Math.max(0, Math.min(lgVar.k(view), lgVar.k(view2)));
        if (z) {
            return Math.round((max * (Math.abs(dmVar.ix(view2) - dmVar.st(view)) / (Math.abs(lgVar.k(view) - lgVar.k(view2)) + 1))) + (dmVar.l() - dmVar.st(view)));
        }
        return max;
    }

    public static int st(RecyclerView.g gVar, dm dmVar, View view, View view2, RecyclerView.lg lgVar, boolean z) {
        if (lgVar.q() == 0 || gVar.k() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(lgVar.k(view) - lgVar.k(view2)) + 1;
        }
        return Math.min(dmVar.re(), dmVar.ix(view2) - dmVar.st(view));
    }
}
