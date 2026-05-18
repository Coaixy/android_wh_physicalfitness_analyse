package com.byazt.oeb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MIN_JITTER_BUFFER})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTEncryptUtils {
    public static byte[] a(byte[] bArr, int i) {
        try {
            return com.byakv.z.TTEncryptUtils.st(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] b(byte[] bArr, int i) {
        try {
            return com.byakv.z.TTEncryptUtils.ix(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }
}
