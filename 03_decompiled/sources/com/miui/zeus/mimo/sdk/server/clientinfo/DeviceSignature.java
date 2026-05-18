package com.miui.zeus.mimo.sdk.server.clientinfo;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.MimoLocation;
import com.miui.zeus.mimo.sdk.b4;
import ijiami_1011.NCall;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeviceSignature {

    /* renamed from: a, reason: collision with root package name */
    public static String f6878a = null;
    public static boolean b = true;
    public static String c;
    public static MimoLocation d;
    public static long e;

    public class a implements b4.d {
        public void a(MimoLocation mimoLocation) {
            NCall.IV(new Object[]{390, this, mimoLocation});
        }
    }

    public static MimoLocation a() {
        return (MimoLocation) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO)});
    }

    public static String b(Context context) {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND), context});
    }

    public static String c(Context context) {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND), context});
    }

    public static String d(Context context) {
        return (String) NCall.IL(new Object[]{399, context});
    }

    public static JSONObject e(Context context) {
        return (JSONObject) NCall.IL(new Object[]{400, context});
    }

    public static String f(Context context) {
        return (String) NCall.IL(new Object[]{401, context});
    }

    public static String a(Context context) {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE), context});
    }
}
