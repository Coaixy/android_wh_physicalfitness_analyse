package com.miui.zeus.mimo.sdk.server;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.e5;
import com.miui.zeus.mimo.sdk.g5;
import com.miui.zeus.mimo.sdk.server.api.AdRequest;
import com.miui.zeus.mimo.sdk.server.api.AdResponse;
import com.miui.zeus.mimo.sdk.server.http.HttpRequest;
import com.miui.zeus.mimo.sdk.server.http.Server;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoAdServer extends Server<AdResponse> {
    public AdRequest d;
    public Context e;
    public long f;
    public long g;

    public MimoAdServer(String str) {
        super(str);
    }

    public g5<AdResponse> a(Context context, AdRequest adRequest) {
        return (g5) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER), this, context, adRequest});
    }

    @Override // com.miui.zeus.mimo.sdk.server.http.Server
    public String b() {
        return (String) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300), this});
    }

    public g5<HttpRequest> c() {
        return (g5) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500), this});
    }

    @Override // com.miui.zeus.mimo.sdk.server.http.Server
    public g5<AdResponse> a(String str) {
        return (g5) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200), this, str});
    }

    public void b(e5 e5Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400), this, e5Var});
    }
}
