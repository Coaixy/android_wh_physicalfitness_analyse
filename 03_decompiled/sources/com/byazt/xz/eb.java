package com.byazt.xz;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static String st = "com.bytedance.openadsdk";
    public static String ix = "content://" + st + ".TTMultiProvider";

    static {
        st();
    }

    public static void st() {
        Context context = ix.getContext();
        if (context != null) {
            st = context.getPackageName();
            ix = "content://" + st + ".TTMultiProvider";
        }
    }
}
