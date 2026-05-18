package com.miui.zeus.mimo.sdk.server.api;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.k4;
import com.miui.zeus.mimo.sdk.n3;
import com.miui.zeus.mimo.sdk.x3;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdRequest {

    /* renamed from: a, reason: collision with root package name */
    public String f6872a;
    public String c;
    public k4 d;
    public String e;
    public String f;
    public String h;
    public x3 i;
    public int b = 1;
    public long g = System.currentTimeMillis();

    public n3 a() {
        return (n3) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500), this});
    }

    public String b() {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500), this});
    }

    public String toString() {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500), this});
    }
}
