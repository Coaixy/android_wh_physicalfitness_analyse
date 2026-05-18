package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.nax.ix;
import com.byazt.wax.c;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 201, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class x extends l<com.byazt.nax.ix> {
    public x() {
        super("com.samsung.android.deviceidservice");
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.nax.ix, String> st() {
        return new c.ix<com.byazt.nax.ix, String>() { // from class: com.byazt.wax.x.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.nax.ix ix(IBinder iBinder) {
                return ix.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.nax.ix ixVar) throws Exception {
                return ixVar.st();
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        return intent;
    }
}
