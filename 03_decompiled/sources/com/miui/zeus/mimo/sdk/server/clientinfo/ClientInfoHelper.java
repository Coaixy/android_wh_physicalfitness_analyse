package com.miui.zeus.mimo.sdk.server.clientinfo;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ClientInfoHelper {

    /* renamed from: a, reason: collision with root package name */
    public static String f6877a;

    static {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY)});
    }

    private ClientInfoHelper() {
    }

    public static String a() {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION)});
    }
}
