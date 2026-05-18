package com.kwad.components.core.innerEc.live.e;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static boolean aQ(int i) {
        if (i == 607) {
            return true;
        }
        switch (i) {
            case 601:
            case 602:
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_BUFLEN /* 603 */:
                return true;
            default:
                return false;
        }
    }

    public static boolean aR(int i) {
        return i == 60;
    }
}
