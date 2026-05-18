package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.wax.c;
import com.byazt.wax.iy;
import com.byazt.zj.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 201, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends l<com.byazt.zj.ix> {
    public final v ix;
    public final m st;

    public sl() {
        super("com.hihonor.id");
        this.st = new m();
        this.ix = new v();
    }

    @Override // com.byazt.wax.l, com.byazt.wax.iy
    public /* bridge */ /* synthetic */ boolean ix(Context context) {
        return super.ix(context);
    }

    @Override // com.byazt.wax.l, com.byazt.wax.iy
    public iy.st l(Context context) {
        new c(context, st(context), st()).st();
        iy.st stVar = new iy.st();
        stVar.ix = this.st.st();
        stVar.l = this.ix.st();
        return stVar;
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.zj.ix, String> st() {
        return new c.ix<com.byazt.zj.ix, String>() { // from class: com.byazt.wax.sl.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.zj.ix ix(IBinder iBinder) {
                return ix.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.zj.ix ixVar) throws Exception {
                if (ixVar == null) {
                    com.byazt.hd.ax.k("honor# ", "service is null");
                    return null;
                }
                ixVar.st(sl.this.st);
                ixVar.ix(sl.this.ix);
                return "";
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }
}
