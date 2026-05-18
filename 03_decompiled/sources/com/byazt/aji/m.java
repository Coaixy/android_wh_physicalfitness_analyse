package com.byazt.aji;

import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m implements com.byazt.pvb.i, com.byazt.ty.lg {
    public long eb;
    public String ix;
    public String k;
    public zw l;
    public com.byazt.kg.dm mi;
    public long re;
    public com.byazt.mh.st st;

    public m(com.byazt.mh.st stVar, String str, zw zwVar, String str2) {
        this.st = stVar;
        this.ix = str;
        this.k = str2;
        this.l = zwVar;
    }

    public void ax() {
        this.st.ek();
        this.st.e();
    }

    @Override // com.byazt.ty.lg
    public void dm() {
        this.st.ix();
        com.byazt.kg.dm dmVar = this.mi;
        if (dmVar == null) {
            return;
        }
        dmVar.mi(dw.st(this.l));
    }

    @Override // com.byazt.pvb.i
    public void eb() {
    }

    @Override // com.byazt.pvb.i
    public void k() {
    }

    @Override // com.byazt.ty.lg
    public void lg() {
        this.st.l();
    }

    @Override // com.byazt.ty.lg
    public void m() {
        this.st.st(true);
        this.st.eb();
        com.byazt.id.mi.l(new com.byazt.id.lg("native_success") { // from class: com.byazt.aji.m.2
            @Override // java.lang.Runnable
            public void run() {
                lg.st(m.this.ix, m.this.k, m.this.l);
                com.byazt.zc.k.mi(m.this.l, m.this.ix, "dynamic_backup_render", null);
            }
        });
    }

    @Override // com.byazt.ty.lg
    public void mi() {
        com.byazt.kg.dm dmVar = this.mi;
        if (dmVar == null) {
            return;
        }
        dmVar.re(dw.st(this.l));
    }

    @Override // com.byazt.ty.lg
    public void re() {
        this.st.st();
    }

    @Override // com.byazt.ty.lg
    public void sl() {
        this.st.ax();
    }

    @Override // com.byazt.pvb.i
    public void st(boolean z) {
    }

    @Override // com.byazt.ty.lg
    public void t() {
        this.st.ix();
    }

    @Override // com.byazt.ty.lg
    public void v() {
        this.st.st(true);
        this.st.t();
    }

    @Override // com.byazt.ty.lg
    public void eb(int i) {
        if (i == 3) {
            this.st.ix("dynamic_sub_render2_end");
        } else {
            this.st.ix("dynamic_sub_render_end");
        }
    }

    @Override // com.byazt.ty.lg
    public void ix(boolean z) {
        this.st.st(z ? 1 : 0);
    }

    @Override // com.byazt.ty.lg
    public void k(int i) {
        if (i == 3) {
            this.st.ix("dynamic_sub_render2_start");
        } else {
            this.st.ix("dynamic_sub_render_start");
        }
    }

    @Override // com.byazt.ty.lg
    public void l(int i) {
        if (i == 3) {
            this.st.ix("dynamic_sub_analysis2_end");
        } else {
            this.st.ix("dynamic_sub_analysis_end");
        }
    }

    @Override // com.byazt.ty.lg
    public void re(int i) {
        final String str;
        this.re = System.currentTimeMillis();
        if (i == 3) {
            this.st.l("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.st.l("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.st.st(true);
        com.byazt.id.mi.l(new com.byazt.id.lg("dynamic_success") { // from class: com.byazt.aji.m.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.zc.k.mi(m.this.l, m.this.ix, str, null);
            }
        });
    }

    @Override // com.byazt.ty.lg
    public void ix(int i) {
        if (i == 3) {
            this.st.ix("dynamic_sub_analysis2_start");
        } else {
            this.st.ix("dynamic_sub_analysis_start");
        }
    }

    @Override // com.byazt.ty.lg
    public void st(int i, String str) {
        this.st.st(i, str);
        lg.st(i, this.ix, this.k, this.l);
        com.byazt.kg.dm dmVar = this.mi;
        if (dmVar == null) {
            return;
        }
        dmVar.st(true, dw.st(this.l), 105);
    }

    @Override // com.byazt.pvb.i
    public void l() {
        this.st.k("ugen_sub_render_start");
    }

    @Override // com.byazt.pvb.i
    public void ix() {
        this.st.k("ugen_sub_analysis_end");
    }

    @Override // com.byazt.ty.lg
    public void st(int i) {
        this.eb = System.currentTimeMillis();
        if (i == 3) {
            this.st.st("dynamic_render2_start");
        } else {
            this.st.st("dynamic_render_start");
        }
    }

    @Override // com.byazt.ty.lg
    public void st(int i, int i2, String str, boolean z) {
        this.st.st(true);
        if (i == 3) {
            this.st.ix(i2, "dynamic_render2_error");
        } else {
            this.st.ix(i2, "dynamic_render_error");
        }
        lg.st(i2, this.ix, this.k, this.l);
    }

    public void st(com.byazt.kg.dm dmVar) {
        this.mi = dmVar;
    }

    @Override // com.byazt.pvb.i
    public void st() {
        this.st.k("ugen_render_start");
        this.st.k("ugen_sub_analysis_start");
    }

    @Override // com.byazt.pvb.i
    public void st(com.byazt.pvb.jf jfVar) {
        if (jfVar.st() == 0) {
            this.st.k("ugen_sub_render_end");
            this.st.eb("ugen_render_success");
        } else {
            this.st.l(jfVar.st(), "ugen_render_error");
        }
        this.st.st(true);
    }

    @Override // com.byazt.pvb.i
    public void st(JSONObject jSONObject) {
        this.st.st(jSONObject);
    }
}
