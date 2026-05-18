package com.byazt.au;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.security.MessageDigest;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static String st(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return m.st(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }
}
