package com.hihonor.hianalytics.util;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.connect.common.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class q {
    public static int a(int i) {
        switch (i) {
            case 257:
                return 10004;
            case 258:
                return 10005;
            case 259:
                return 10006;
            default:
                return 10000;
        }
    }

    public static int b(int i) {
        switch (i) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT /* 515 */:
                return Constants.REQUEST_APPBAR;
            case 516:
                return 10103;
            case MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE /* 517 */:
                return 10104;
            case MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS /* 518 */:
                return 10105;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX /* 519 */:
                return Constants.REQUEST_SEND_TO_MY_COMPUTER;
            default:
                return 10000;
        }
    }

    public static int c(int i) {
        if (i != 17) {
            return i != 18 ? 10000 : 10101;
        }
        return 10100;
    }

    public static int d(int i) {
        if (i != 17) {
            return i != 18 ? 10000 : 10003;
        }
        return 10002;
    }

    public static int e(int i) {
        switch (i) {
            case 4097:
                return 20001;
            case 4098:
                return 22000;
            case 4099:
                return 22001;
            case 4100:
                return 22002;
            default:
                return 20000;
        }
    }
}
