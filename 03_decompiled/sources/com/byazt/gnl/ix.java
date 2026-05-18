package com.byazt.gnl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.brl.dm;
import com.byazt.dn.lg;
import com.byazt.dn.re;
import com.byazt.pvb.ek;
import com.byazt.pvb.re;
import com.byazt.vq.Swiper;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_HARDWARE_DECODE, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends com.byazt.lr.st<Swiper> implements com.byazt.vq.st {
    public int ce;
    public float dv;
    public String eg;
    public float er;
    public String fi;
    public int fq;
    public float gv;
    public int h;
    public boolean hb;
    public boolean hu;
    public int jr;
    public float lk;
    public float mj;
    public boolean nb;
    public boolean nx;
    public boolean oc;
    public float od;
    public float or;
    public float ow;
    public float pr;
    public float qk;
    public boolean sj;
    public boolean u;
    public int wd;
    public String ws;
    public JSONArray xb;
    public int yx;
    public float zr;

    public ix(Context context) {
        super(context);
        this.wd = 0;
        this.hu = true;
        this.nb = true;
        this.dv = 500.0f;
        this.od = -1.0f;
        this.qk = 2000.0f;
        this.eg = "slide";
        this.ws = TtmlNode.TEXT_EMPHASIS_MARK_DOT;
        this.mj = 8.0f;
        this.lk = 8.0f;
        this.or = 50.0f;
        this.zr = 90.0f;
        this.u = false;
        this.yx = Color.parseColor("#666666");
        this.h = Color.parseColor("#ffffff");
        this.fi = "row";
        this.pr = 1.0f;
        this.gv = 0.0f;
        this.er = 0.0f;
        this.ow = 0.0f;
        this.fq = 0;
        this.ce = 0;
        this.hb = true;
        this.nx = false;
        this.oc = true;
        float st = dm.st(this.ix, 8.0f);
        this.mj = st;
        this.lk = st;
    }

    private void mi(int i) {
        lg lgVar = this.eu;
        if (lgVar == null) {
            return;
        }
        lgVar.st("SwiperView://slide", Integer.valueOf(this.jr), Integer.valueOf(i), Integer.valueOf(!this.sj ? 1 : 0));
    }

    private int px() {
        if (this.fq == 1) {
            List<com.byazt.lr.l<View>> list = ((com.byazt.lr.st) this).st;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.xb;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void re(int i) {
        if (this.eu == null) {
            return;
        }
        if (this.jr == 0 && i == px() - 1) {
            this.eu.st("SwiperView://reloop", 1);
        }
        if (this.jr == px() - 1 && i == 0) {
            this.eu.st("SwiperView://reloop", 0);
        }
    }

    private void s() {
        List<com.byazt.lr.l<View>> list = ((com.byazt.lr.st) this).st;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.byazt.lr.l<View> lVar = ((com.byazt.lr.st) this).st.get(0);
        if (this.xb == null) {
            return;
        }
        for (int i = 0; i < this.xb.length(); i++) {
            ek ekVar = new ek(this.ix);
            st(ekVar);
            ekVar.st(this.el);
            try {
                JSONObject optJSONObject = this.xb.optJSONObject(i);
                if (optJSONObject != null) {
                    if (optJSONObject.has("$chunk")) {
                        this.k.put("$item", optJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.k.put("$item", optJSONObject);
                    }
                    ((Swiper) this.eb).st((Swiper) ekVar.st(lVar.qj(), this.k, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void sp() {
        for (int i = 0; i < ((com.byazt.lr.st) this).st.size(); i++) {
            com.byazt.lr.l<View> lVar = ((com.byazt.lr.st) this).st.get(i);
            if (lVar != null) {
                ek ekVar = new ek(this.ix);
                st(ekVar);
                ekVar.st(this.el);
                ((Swiper) this.eb).st((Swiper) ekVar.st(lVar.qj(), this.k, (JSONObject) null));
            }
        }
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
        ((Swiper) this.eb).l((int) this.dv).eb(this.nx).st(this.ws).st(this.mj).ix(this.lk).l(this.or).k(this.zr).ix(this.fi).st(this.wd).ix().k(this.hu).st(this.nb).ix((int) this.dv).k((int) this.qk).eb((int) this.od).ix(this.hb).l(this.u).mi(this.yx).re(this.h).lg((int) this.er).m((int) this.ow).dm((int) this.gv).eb(this.pr).l(this.eg).ax(this.ce);
        ((Swiper) this.eb).setOnPageChangeListener(this);
        if (this.fq == 1) {
            sp();
        } else {
            s();
        }
        ((Swiper) this.eb).l();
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
        if (lVar == null) {
            return;
        }
        ((com.byazt.lr.st) this).st.add(lVar);
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar, ViewGroup.LayoutParams layoutParams) {
        if (lVar == null) {
            return;
        }
        ((com.byazt.lr.st) this).st.add(lVar);
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "startDelay":
                this.od = com.byazt.brl.l.st(str2, -1.0f);
                break;
            case "startIndex":
                this.ce = com.byazt.brl.l.st(str2, 0);
                break;
            case "indicatorColor":
                this.yx = com.byazt.brl.st.st(str2, this.yx);
                break;
            case "indicatorStyle":
                this.ws = str2;
                break;
            case "indicatorWidth":
                this.mj = dm.st(this.ix, com.byazt.brl.l.st(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.lk = dm.st(this.ix, com.byazt.brl.l.st(str2, 8.0f));
                break;
            case "nextMargin":
                this.ow = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "driveMode":
                this.fq = com.byazt.brl.l.st(str2, 0);
                break;
            case "effect":
                this.eg = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.wd = 1;
                    break;
                } else {
                    this.wd = 0;
                    break;
                }
            case "disableOnInteraction":
                this.nx = com.byazt.brl.l.st(str2, false);
                break;
            case "indicator":
                this.u = com.byazt.brl.l.st(str2, false);
                break;
            case "indicatorX":
                this.or = com.byazt.brl.l.st(str2, 50.0f);
                break;
            case "indicatorY":
                this.zr = com.byazt.brl.l.st(str2, 90.0f);
                break;
            case "previousMargin":
                this.er = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "loop":
                this.hu = com.byazt.brl.l.st(str2, true);
                break;
            case "delay":
                this.qk = com.byazt.brl.l.st(str2, 2000.0f);
                break;
            case "speed":
                this.dv = com.byazt.brl.l.st(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.fi = str2;
                break;
            case "allowTouchMove":
                this.hb = com.byazt.brl.l.st(str2, true);
                break;
            case "pageCount":
                this.pr = com.byazt.brl.l.st(str2, 1.0f);
                break;
            case "pageMargin":
                this.gv = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.h = com.byazt.brl.st.st(str2, this.h);
                break;
            case "autoplay":
                this.nb = com.byazt.brl.l.st(str2, true);
                break;
            case "dataList":
                this.xb = com.byazt.brl.ix.st(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.byazt.vq.st
    public void st(boolean z, int i, float f, int i2) {
        st(z, i, f);
    }

    @Override // com.byazt.vq.st
    public void st(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.jr != i) {
            re(i);
            mi(i);
            this.jr = i;
        }
    }

    @Override // com.byazt.vq.st
    public void st(boolean z, int i) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            this.sj = true;
        } else {
            if (!z) {
                this.oc = true;
            }
            this.sj = false;
        }
    }

    private void st(boolean z, int i, float f) {
        if (this.eu != null && !z && i == px() - 1 && f == 0.0f && this.oc) {
            this.eu.st("SwiperView://finish", new Object[0]);
            this.oc = false;
        }
    }

    private void st(ek ekVar) {
        if (this.nx) {
            ekVar.st(new re() { // from class: com.byazt.gnl.ix.1
                @Override // com.byazt.pvb.re
                public void st(com.byazt.lr.l lVar, String str, List<re.st> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ix.this.eb != null) {
                        ((Swiper) ix.this.eb).eb();
                    }
                }
            });
        }
    }
}
