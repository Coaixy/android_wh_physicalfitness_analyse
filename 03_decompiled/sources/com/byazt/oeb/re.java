package com.byazt.oeb;

import android.telephony.TelephonyManager;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static String st(TelephonyManager telephonyManager) throws SecurityException {
        if (m.ix) {
            m.st("SensitiveUtils gDI c", null);
        }
        return telephonyManager.getDeviceId();
    }
}
