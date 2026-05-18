package com.miui.zeus.mimo.sdk.server.clientinfo;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import ijiami_1011.NCall;

@SuppressLint({"PackageManagerGetSignatures"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AppSignUtils {

    /* renamed from: a, reason: collision with root package name */
    public static String f6876a;

    static {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS)});
    }

    public static String a(Context context) {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS), context});
    }
}
