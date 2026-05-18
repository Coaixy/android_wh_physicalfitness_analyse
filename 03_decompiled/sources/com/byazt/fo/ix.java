package com.byazt.fo;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.lx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_ERROR_EXIT, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static sl eb = null;
    public static Context ix = null;
    public static boolean k = false;
    public static String l = null;
    public static int re = 1;
    public static boolean st = false;

    public static int eb() {
        return re;
    }

    public static Context getContext() {
        return ix;
    }

    public static boolean ix() {
        return k;
    }

    public static boolean k() {
        return st;
    }

    public static sl l() {
        if (eb == null) {
            sl.st stVar = new sl.st("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eb = stVar.st(10000L, timeUnit).ix(10000L, timeUnit).l(10000L, timeUnit).st();
        }
        return eb;
    }

    public static String st() {
        if (TextUtils.isEmpty(l)) {
            try {
                File file = new File(com.byazt.nt.ix.st(getContext()), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                l = file.getAbsolutePath();
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return l;
    }

    public static void st(Context context, String str) {
        ix = context;
        l = str;
    }

    public static void st(boolean z) {
        k = z;
    }

    public static void st(sl slVar) {
        eb = slVar;
    }
}
