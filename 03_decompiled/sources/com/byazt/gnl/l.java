package com.byazt.gnl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.brl.dm;
import com.byazt.pvb.ek;
import com.byazt.vq.Swiper;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_HARDWARE_DECODE, 18})
@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends com.byazt.lr.st<Swiper> {
    public float dv;
    public boolean eg;
    public float h;
    public boolean hu;
    public float lk;
    public int mj;
    public boolean nb;
    public float od;
    public JSONArray or;
    public String qk;
    public float u;
    public String wd;
    public int ws;
    public float yx;
    public com.byazt.lr.l zr;

    public l(Context context) {
        super(context);
        this.hu = true;
        this.nb = true;
        this.dv = 0.0f;
        this.od = 2000.0f;
        this.qk = PrerollVideoResponse.NORMAL;
        this.eg = true;
        this.ws = Color.parseColor("#666666");
        this.mj = Color.parseColor("#ffffff");
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
        JSONArray jSONArray = this.or;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((Swiper) this.eb).dm((int) this.u).lg((int) this.yx).m((int) this.h).l(this.eg).re(this.mj).mi(this.ws).l(this.qk).k(this.hu).eb(this.lk).st(this.nb).k((int) this.od).l(this.eg);
        for (int i = 0; i < this.or.length(); i++) {
            ek ekVar = new ek(this.ix);
            ekVar.st(this.el);
            com.byazt.lr.l<View> ix = ekVar.ix(this.zr.qj(), null);
            ekVar.ix(this.or.optJSONObject(i));
            ((Swiper) this.eb).st((Swiper) ix);
        }
        if (this.nb) {
            ((Swiper) this.eb).l();
        }
    }

    @Override // com.byazt.lr.l
    public void st(JSONObject jSONObject) {
    }

    @Override // com.byazt.lr.l
    public View st() {
        Swiper swiper = new Swiper(this.ix);
        this.eb = swiper;
        swiper.st((k) this);
        return this.eb;
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar) {
        this.zr = lVar;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "delayStart":
                this.dv = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "indicatorColor":
                this.ws = com.byazt.brl.st.st(str2);
                break;
            case "nextMargin":
                this.h = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "effect":
                this.qk = str2;
                break;
            case "direction":
                this.wd = str2;
                break;
            case "indicator":
                this.eg = com.byazt.brl.l.st(str2, true);
                break;
            case "previousMargin":
                this.yx = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "loop":
                this.hu = com.byazt.brl.l.st(str2, true);
                break;
            case "speed":
                this.od = com.byazt.brl.l.st(str2, 500.0f);
                break;
            case "pageCount":
                this.lk = com.byazt.brl.l.st(str2, 1.0f);
                break;
            case "pageMargin":
                this.u = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.mj = com.byazt.brl.st.st(str2);
                break;
            case "autoplay":
                this.nb = com.byazt.brl.l.st(str2, true);
                break;
            case "dataList":
                this.or = com.byazt.brl.ix.st(str2, (JSONArray) null);
                break;
        }
    }
}
