package com.miui.zeus.mimo.sdk.server.api;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.h5;
import ijiami_1011.NCall;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdResponse extends h5 {
    public JSONObject d;
    public JSONObject e;
    public List<MimoAdInfo> f;
    public long g;

    public AdResponse(String str) {
        super(str);
    }

    @Override // com.miui.zeus.mimo.sdk.h5
    public void a(JSONObject jSONObject) {
        NCall.IV(new Object[]{388, this, jSONObject});
    }

    @Override // com.miui.zeus.mimo.sdk.h5
    public boolean a() {
        return NCall.IZ(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS), this});
    }
}
