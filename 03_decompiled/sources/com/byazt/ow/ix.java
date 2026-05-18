package com.byazt.ow;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.byazt.gx.m;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.iv.tp;
import com.byazt.li.RecyclerView;
import com.byazt.pw.BaseConstants;
import com.byazt.sfz.eb;
import com.byazt.tmb.zw;
import com.byazt.zc.mi;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.x;
import com.tencent.connect.common.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1012, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.sfz.st implements ab.st {
    public com.byazt.ww.k c;
    public long dw;
    public boolean gi;
    public com.byazt.ac.ix i;
    public boolean p;
    public AtomicBoolean qj;
    public final Handler x;

    public ix(Context context, ViewGroup viewGroup, mi miVar, zw zwVar, String str, int i) {
        super(context, viewGroup, miVar, zwVar, str, i);
        this.p = false;
        this.x = new ab(Looper.getMainLooper(), this);
        this.gi = true;
        this.qj = new AtomicBoolean();
        this.dw = System.currentTimeMillis();
    }

    @Override // com.byazt.aji.v
    public void dm() {
    }

    public void e() {
        ScrollView scrollView = new ScrollView(this.ix);
        LinearLayout linearLayout = new LinearLayout(this.ix);
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(this.ix);
        i.st(this.ix, "tt_ecomm_page_backup_img", imageView);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = tp.l(this.ix, 10.0f);
        layoutParams.leftMargin = tp.l(this.ix, 10.0f);
        layoutParams.rightMargin = tp.l(this.ix, 10.0f);
        linearLayout.addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(this.ix);
        imageView2.setScaleType(scaleType);
        i.st(this.ix, "tt_ecomm_page_backup_img", imageView2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = tp.l(this.ix, 10.0f);
        layoutParams2.leftMargin = tp.l(this.ix, 10.0f);
        layoutParams2.rightMargin = tp.l(this.ix, 10.0f);
        linearLayout.addView(imageView2, layoutParams2);
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        this.l.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.byazt.aji.v
    public void eb() {
    }

    public void f() {
        Handler handler = this.x;
        if (handler != null) {
            handler.removeMessages(10081);
            this.x.removeMessages(10082);
        }
    }

    public void g() {
        if (m.ix(this.eb)) {
            this.x.sendEmptyMessageDelayed(10081, 5000L);
        }
    }

    @Override // com.byazt.aji.v
    public int ix() {
        return 0;
    }

    public void iy() {
        f();
        if (this.gi) {
            this.gi = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.dw);
                jSONObject.put(TtmlNode.END, System.currentTimeMillis());
            } catch (JSONException e) {
                ax.st(e);
            }
            com.byazt.zc.k.st(this.eb, x.dh, "agg_stay_page", new com.byazt.ao.st() { // from class: com.byazt.ow.ix.3
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void k() {
    }

    @Override // com.byazt.aji.v
    public int l() {
        return 0;
    }

    @Override // com.byazt.aji.v
    public void lg() {
    }

    @Override // com.byazt.aji.v
    public void m() {
    }

    @Override // com.byazt.aji.v
    public void mi() {
    }

    public void q() {
        this.x.removeMessages(10082);
    }

    @Override // com.byazt.aji.v
    public void re() {
    }

    @Override // com.byazt.aji.v
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.aji.v
    public long st() {
        return 0L;
    }

    @Override // com.byazt.aji.v
    public void eb(int i) {
    }

    @Override // com.byazt.sfz.st
    public void ek() {
        super.ek();
        com.byazt.xj.ix.st().ix(this.eb);
        f();
    }

    @Override // com.byazt.aji.v
    public void ix(int i) {
    }

    @Override // com.byazt.aji.v
    public void k(int i) {
    }

    @Override // com.byazt.aji.v
    public void l(int i) {
    }

    @Override // com.byazt.sfz.st
    public void sl() {
        try {
            this.ek = m.st(this.eb);
            JSONObject we = this.eb.we();
            this.c = new com.byazt.ww.k() { // from class: com.byazt.ow.ix.1
                @Override // com.byazt.ww.k
                public void st(boolean z, List<zw> list, boolean z2) {
                    if (!z) {
                        if (ix.this.jf.get() > 0) {
                            ix.this.jf.get();
                            ix.this.jf.decrementAndGet();
                            ix.this.sl();
                            return;
                        } else {
                            ix.this.k.st(-3, "ad meta info load fail");
                            if (ix.this.re != null) {
                                ix.this.re.st(-3);
                                return;
                            }
                            return;
                        }
                    }
                    if (list != null && list.size() > 0) {
                        ix.this.ix(list);
                        return;
                    }
                    if (ix.this.jf.get() <= 0) {
                        if (ix.this.re != null) {
                            ix.this.re.st(-2);
                        }
                    } else {
                        ix.this.jf.get();
                        ix.this.jf.decrementAndGet();
                        ix.this.sl();
                    }
                }
            };
            zw zwVar = this.eb;
            if (zwVar != null) {
                if (zwVar.mp() != null) {
                    if (this.eb.mp().l() != null) {
                        if (this.eb.mp().l().optInt("use_gnd_prefetch", 0) == 1) {
                        }
                        zw zwVar2 = this.eb;
                        com.byazt.xn.ix.st(zwVar2, we, this.c, zwVar2.tf());
                    }
                }
            }
            if (com.byazt.xj.ix.st().st(this.eb, this.c)) {
                return;
            }
            zw zwVar22 = this.eb;
            com.byazt.xn.ix.st(zwVar22, we, this.c, zwVar22.tf());
        } catch (Exception e) {
            if (this.jf.get() > 0) {
                this.jf.get();
                this.jf.decrementAndGet();
                sl();
            } else {
                this.k.st(-3, e.getMessage());
                com.byazt.emq.st stVar = this.re;
                if (stVar != null) {
                    stVar.st(-3);
                }
            }
        }
    }

    @Override // com.byazt.aji.v
    public void st(float f) {
    }

    @Override // com.byazt.sfz.st
    public List<com.byazt.mb.l> v() {
        this.lg = new ArrayList();
        JSONObject cb = this.eb.cb();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.PARAM_PLATFORM, "android");
            cb.put("env_info", jSONObject);
        } catch (JSONException e) {
            ax.st(e);
        }
        this.lg.add(new com.byazt.mb.l(cb, -2134548432));
        return this.lg;
    }

    @Override // com.byazt.sfz.k
    public void k(com.byazt.lr.l<View> lVar) {
    }

    public void re(int i) {
        if (i == 0) {
            if (this.qj.get()) {
                return;
            }
            this.x.sendEmptyMessageDelayed(10081, 5000L);
            return;
        }
        if (this.qj.get()) {
            com.byazt.sfz.ix ixVar = this.q;
            if (ixVar != null) {
                ixVar.ix();
            }
            this.qj.set(false);
        }
        this.x.removeMessages(10081);
        this.x.removeMessages(10082);
    }

    @Override // com.byazt.aji.v
    public void st(float f, float f2, float f3, float f4, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(@NonNull List<zw> list) {
        this.e = list.size();
        this.iy = list.size();
        this.f = ax();
        zw zwVar = list.get(0);
        if (zwVar != null) {
            this.ax = zwVar.we();
        }
        this.lg = st(list);
        eb.st(this.st, new eb.st() { // from class: com.byazt.ow.ix.2
            @Override // com.byazt.sfz.eb.st
            public void st(JSONObject jSONObject) {
                if (jSONObject != null) {
                    ix ixVar = ix.this;
                    ixVar.st(jSONObject, (List<com.byazt.mb.l>) ixVar.lg);
                } else {
                    ix.this.k.st(-1, "template info load fail");
                    if (ix.this.re != null) {
                        ix.this.re.st(-1);
                    }
                }
            }
        });
    }

    @Override // com.byazt.sfz.k
    public void eb(com.byazt.lr.l<View> lVar) {
        JSONObject m;
        if (lVar == null || (m = lVar.m()) == null) {
            return;
        }
        com.byazt.lr.l<View> k = lVar.k("video_".concat(String.valueOf(m.optInt("image_mode"))));
        if (k instanceof com.byazt.ac.ix) {
            com.byazt.ac.ix ixVar = (com.byazt.ac.ix) k;
            this.i = ixVar;
            ixVar.k(this.p);
            this.i.s();
        }
    }

    public void l(boolean z) {
        this.p = z;
        com.byazt.ac.ix ixVar = this.i;
        if (ixVar != null) {
            ixVar.k(z);
        }
    }

    @Override // com.byazt.aji.v
    public void st(int i, String str) {
    }

    @Override // com.byazt.aji.v
    public void st(zw zwVar) {
    }

    @Override // com.byazt.aji.v
    public void st(boolean z) {
    }

    @Override // com.byazt.sfz.l
    public void l(com.byazt.lr.l lVar) {
        zw st;
        if (lVar == null) {
            return;
        }
        if (lVar.m().has("ugen_sub_meta")) {
            st = com.byazt.hv.st.st(lVar.m().optJSONObject("ugen_sub_meta"));
        } else {
            st = com.byazt.hv.st.st(lVar.m());
        }
        if (st != null) {
            st(st, lVar);
        }
    }

    @Override // com.byazt.sfz.k
    public void st(int i, int i2) {
        if (i2 > 0) {
            this.m.set(1);
        }
    }

    @Override // com.byazt.sfz.k
    public void re(com.byazt.lr.l<View> lVar) {
        JSONObject m;
        if (lVar == null || (m = lVar.m()) == null) {
            return;
        }
        com.byazt.lr.l<View> k = lVar.k("video_".concat(String.valueOf(m.optInt("image_mode"))));
        if (k instanceof com.byazt.ac.ix) {
            ((com.byazt.ac.ix) k).au();
        }
    }

    @Override // com.byazt.sfz.k
    public void st(RecyclerView recyclerView, int i) {
        if (m.ix(this.eb)) {
            re(i);
        }
    }

    @Override // com.byazt.sfz.k
    public void st(com.byazt.lr.l lVar, int i, View view, com.byazt.mb.l lVar2) {
        if (lVar2 == null || lVar2.st() == null) {
            return;
        }
        int hashCode = lVar2.st().hashCode();
        if (this.v.get(Integer.valueOf(hashCode)) != null && this.v.containsKey(Integer.valueOf(hashCode)) && this.v.get(Integer.valueOf(hashCode)).booleanValue()) {
            return;
        }
        st(lVar2.st());
        if (i == this.f) {
            st(lVar);
        }
        this.v.put(Integer.valueOf(hashCode), Boolean.TRUE);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("is_slide", 1);
        } catch (JSONException e) {
            ax.st(e);
        }
        if (this.m.get() == 1) {
            com.byazt.zc.k.st(this.eb, this.sl, "ugeno_coin_eCommerce_is_slide", jSONObject);
        }
    }

    @Override // com.byazt.aji.v
    public void st(int i) {
        com.byazt.ac.ix ixVar = this.i;
        if (ixVar == null) {
            ax.k("BasePageInflater", "onChangeVideoState,mVideoComponent is null !!!!!!!!!!!!");
        } else if (i == 2) {
            ixVar.px();
        } else if (i == 3) {
            ixVar.sp();
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i != 10081) {
            if (i != 10082) {
                return;
            }
            if (this.qj.get()) {
                st(i.st(this.ix, "tt_ecomm_page_reward_slide_tip"));
                this.x.sendEmptyMessageDelayed(10082, 6000L);
                return;
            } else {
                this.x.removeMessages(10082);
                return;
            }
        }
        com.byazt.sfz.ix ixVar = this.q;
        if (ixVar != null) {
            ixVar.st();
            this.qj.set(true);
            st(i.st(this.ix, "tt_ecomm_page_reward_slide_tip"));
            this.x.sendEmptyMessageDelayed(10082, 6000L);
        }
    }

    public void st(String str) {
        ViewGroup viewGroup = this.l;
        if (viewGroup == null || !viewGroup.isShown()) {
            return;
        }
        z.ix(this.ix, str, 0, 49, 0, 60);
    }
}
