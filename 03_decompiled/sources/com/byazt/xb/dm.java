package com.byazt.xb;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.RoundImageView;
import com.byazt.tmb.an;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 223, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends ix {
    public RoundImageView ax;
    public boolean c;
    public TextView e;
    public RelativeLayout ek;
    public ImageView f;
    public TextView g;
    public RelativeLayout i;
    public TextView iy;
    public RelativeLayout jf;
    public TextView p;
    public TextView q;
    public TextView x;

    public dm(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
    }

    @Override // com.byazt.xb.ix
    public void k(int i) {
        if (this.c) {
            return;
        }
        tp.st((View) this.v, i);
    }

    @Override // com.byazt.xb.ix
    public void l(int i) {
        tp.st((View) this.jf, i);
        tp.st((View) this.i, i);
    }

    @Override // com.byazt.xb.ix
    public void st() {
        String valueOf;
        String valueOf2;
        super.st();
        this.dm = (RelativeLayout) this.ix.findViewById(2114387662);
        this.lg = (FrameLayout) this.ix.findViewById(2114387754);
        this.m = (TextView) this.ix.findViewById(2114387658);
        this.ax = (RoundImageView) this.ix.findViewById(2114387882);
        this.ek = (RelativeLayout) this.ix.findViewById(2114387911);
        this.e = (TextView) this.ix.findViewById(2114387921);
        this.iy = (TextView) this.ix.findViewById(2114387850);
        this.f = (ImageView) this.ix.findViewById(2114387881);
        this.q = (TextView) this.ix.findViewById(2114387781);
        this.g = (TextView) this.ix.findViewById(2114387640);
        this.jf = (RelativeLayout) this.ix.findViewById(2114387663);
        this.i = (RelativeLayout) this.ix.findViewById(2114387835);
        this.v = (RelativeLayout) this.ix.findViewById(2114387717);
        this.p = (TextView) this.ix.findViewById(2114387752);
        this.x = (TextView) this.ix.findViewById(2114387716);
        tp.st(this.m, this.l);
        v();
        if (com.byazt.sqp.st.st(this.l)) {
            String lg = yq.lg(this.l);
            if (TextUtils.isEmpty(lg) || this.ax == null) {
                tp.st((View) this.ek, 8);
            } else {
                tp.st((View) this.ek, 0);
                com.byazt.va.ix.st(lg).to(this.ax);
            }
            if (this.e != null) {
                this.e.setText(yq.l(this.l));
            }
            if (this.iy != null) {
                int k = yq.k(this.l);
                if (k < 0) {
                    this.iy.setVisibility(4);
                    tp.st((View) this.f, 4);
                } else {
                    String st = i.st(this.ix, "tt_live_fans_text");
                    if (k > 10000) {
                        valueOf2 = (k / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf2 = String.valueOf(k);
                    }
                    this.iy.setText(String.format(st, valueOf2));
                }
            }
            if (this.q != null) {
                int eb = yq.eb(this.l);
                if (eb < 0) {
                    this.q.setVisibility(4);
                    tp.st((View) this.f, 4);
                } else {
                    String st2 = i.st(this.ix, "tt_live_watch_text");
                    if (eb > 10000) {
                        valueOf = (eb / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf = String.valueOf(eb);
                    }
                    this.q.setText(String.format(st2, valueOf));
                }
            }
            if (this.g != null) {
                this.g.setText(yq.re(this.l));
            }
        }
    }

    @Override // com.byazt.xb.ix
    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
        tp.st((View) this.p, (View.OnTouchListener) ixVar, "TTBaseVideoActivity#mLiveLoadingBtn");
        tp.st((View) this.p, (View.OnClickListener) ixVar, "TTBaseVideoActivity#mLiveLoadingBtn");
        tp.st((View) this.x, (View.OnClickListener) ixVar, "TTBaseVideoActivity#mLiveVideoBtn");
        tp.st((View) this.x, (View.OnClickListener) ixVar, "TTBaseVideoActivity#mLiveVideoBtn");
        st(ixVar2);
        st((View.OnTouchListener) ixVar2);
    }

    private void st(View.OnTouchListener onTouchListener) {
        tp.st(this.dm, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        tp.st(this.lg, onTouchListener, "TTBaseVideoActivity#mVideoNativeFrame");
        tp.st(this.g, onTouchListener, "TTBaseVideoActivity#mLiveDesc");
        tp.st(this.iy, onTouchListener, "TTBaseVideoActivity#mLiveFans");
        tp.st(this.q, onTouchListener, "TTBaseVideoActivity#mLiveWatch");
        tp.st(this.e, onTouchListener, "TTBaseVideoActivity#mLiveName");
        tp.st(this.ax, onTouchListener, "TTBaseVideoActivity#mLiveIcon");
        tp.st(this.v, onTouchListener, "TTBaseVideoActivity#mLiveBtnLayout");
    }

    private void st(com.byazt.rv.ix ixVar) {
        st(this.lg, ixVar, "click_live_feed");
        st(this.g, ixVar, "click_live_author_description");
        st(this.iy, ixVar, "click_live_author_follower_count");
        st(this.q, ixVar, "click_live_author_following_count");
        st(this.e, ixVar, "click_live_author_nickname");
        st(this.ax, ixVar, "click_live_avata");
        st(this.dm, ixVar, "click_live_button");
        st(this.v, ixVar, "click_live_btn_layout");
    }

    private void st(View view, final com.byazt.rv.ix ixVar, final String str) {
        if (view == null || ixVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.ix;
        zw zwVar = this.l;
        boolean z = this.re;
        view.setOnClickListener(new com.byazt.rv.ix(tTBaseVideoActivity, zwVar, z ? "rewarded_video" : "fullscreen_interstitial_ad", z ? 7 : 5) { // from class: com.byazt.xb.dm.1
            @Override // com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view2, com.byazt.tmb.m mVar) {
                HashMap hashMap = new HashMap();
                hashMap.put("click_live_element", str);
                ((com.byazt.cbt.st) ixVar.st(com.byazt.cbt.st.class)).st(hashMap);
                ixVar.st(view2, mVar);
            }
        });
    }

    public void st(int i, int i2) {
        TextView textView;
        if (i != 0) {
            this.c = true;
            tp.st((View) this.v, 8);
            return;
        }
        tp.st((View) this.v, 0);
        if (i2 >= 0 && com.byazt.qd.ix.st().ix(this.l) && an.st(this.l) && an.eb(this.l) == 3 && (textView = (TextView) this.ix.findViewById(2114387716)) != null) {
            textView.setText(String.format(i.st(this.ix, "tt_reward_auto_jump_live"), i2 + "s"));
        }
    }
}
