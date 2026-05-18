package com.byazt.ie;

import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.iv.vr;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPENED_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static com.byazt.yk.l st;

    private static void ix() {
        if (st == null) {
            st = vr.st("csj_live");
        }
    }

    public static void k(String str) {
        st();
        ix(str);
    }

    public static boolean l(String str) {
        ix();
        com.byazt.yk.l lVar = st;
        return (lVar != null ? lVar.get("live_init_".concat(String.valueOf(str)), 0) : 0) < 5;
    }

    public static void st(String str) {
        ix();
        try {
            com.byazt.yk.l lVar = st;
            if (lVar != null) {
                st.put("live_init_".concat(String.valueOf(str)), lVar.get("live_init_".concat(String.valueOf(str)), 0) + 1);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static void ix(String str) {
        ix();
        try {
            com.byazt.yk.l lVar = st;
            if (lVar != null) {
                lVar.put("live_init_".concat(String.valueOf(str)), 0);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static void st() {
        try {
            Function<SparseArray<Object>, Object> re = dm.iy().re(4);
            if (re != null) {
                re.apply(com.byazt.kz.k.st().st(100).st(Void.class).st(0, "com.byted.live.lite").ix());
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
