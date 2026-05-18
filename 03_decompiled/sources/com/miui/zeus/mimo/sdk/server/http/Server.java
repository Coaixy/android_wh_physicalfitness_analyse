package com.miui.zeus.mimo.sdk.server.http;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.e5;
import com.miui.zeus.mimo.sdk.g5;
import com.miui.zeus.mimo.sdk.h5;
import ijiami_1011.NCall;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class Server<T extends h5> {

    /* renamed from: a, reason: collision with root package name */
    public final String f6880a;
    public String b;
    public String c;

    public Server(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(s.d(new byte[]{Ascii.ETB, 17, 10, 69, 90, 4, 15, 66, 70, 16, 85, 3, 66, 13, 19, 9, 85}, "bcfe9e"));
        }
        this.f6880a = str;
        System.currentTimeMillis();
    }

    public final g5<T> a(e5 e5Var) {
        return (g5) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY), this, e5Var});
    }

    public abstract g5<T> a(String str);

    public abstract String b();

    public final String a() {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE), this});
    }

    public final void a(HttpRequest httpRequest) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL), this, httpRequest});
    }
}
