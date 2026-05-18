package com.byazt.aji;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ka.RoundImageView;
import com.byazt.ka.TTRatingBar;
import com.byazt.sq.NativeDrawVideoTsView;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends BackupView {
    public static f[] t = {new f(2, 3.0241935f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY), new f(3, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new f(4, 1.4044944f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 267), new f(16, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new f(5, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new f(15, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300)};
    public int ax;
    public NativeExpressView e;
    public View ek;
    public TextView f;
    public ImageView g;
    public com.byazt.sv.l iy;
    public TextView q;

    public t(Context context) {
        super(context);
        this.st = context;
    }

    private void dm() {
        View oj = com.byazt.jm.eb.oj(this.st);
        this.ek = oj;
        addView(oj);
        FrameLayout frameLayout = (FrameLayout) this.ek.findViewById(2114387734);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387936);
        TextView textView = (TextView) this.ek.findViewById(2114387920);
        TextView textView2 = (TextView) this.ek.findViewById(2114387940);
        TextView textView3 = (TextView) this.ek.findViewById(2114387633);
        TextView textView4 = (TextView) this.ek.findViewById(2114387658);
        textView.setText(getDescription());
        textView2.setText(getTitle());
        tp.st(textView4, this.ix);
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView3.setText(this.ix.vf());
        }
        if (zw.ix(this.ix)) {
            imageView.setVisibility(8);
        } else {
            st(imageView);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        View st = st(this.e);
        NativeExpressView nativeExpressView = this.e;
        if ((nativeExpressView instanceof NativeExpressVideoView) && (st instanceof NativeVideoTsView)) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) nativeExpressView;
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) st;
            nativeVideoTsView.setVideoAdLoadListener(nativeExpressVideoView);
            nativeVideoTsView.setVideoAdInteractionListener(nativeExpressVideoView);
        }
        if (st != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(st, new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.ek.setBackgroundColor(-16777216);
        }
        st(textView2, false);
        st(textView, false);
        st(textView3, true);
    }

    private void eb(int i) {
        if (i == 1) {
            ix();
            this.ek.setBackgroundColor(0);
            if (this.g != null) {
                com.byazt.hd.i.st(getContext(), "tt_dislike_icon_night", this.g);
                return;
            }
            return;
        }
        st();
        this.ek.setBackgroundColor(-1);
        if (this.g != null) {
            com.byazt.hd.i.st(getContext(), "tt_dislike_icon2", this.g);
        }
    }

    private f k(int i) {
        f[] fVarArr = t;
        f fVar = fVarArr[0];
        try {
            for (f fVar2 : fVarArr) {
                if (fVar2.st == i) {
                    return fVar2;
                }
            }
            return fVar;
        } catch (Throwable unused) {
            return fVar;
        }
    }

    private void l(int i) {
        f k = k(this.ix.lx());
        this.re = tp.l(this.st, this.e.getExpectExpressWidth());
        this.mi = tp.l(this.st, this.e.getExpectExpressHeight());
        if (this.re <= 0) {
            this.re = tp.k(this.st);
        }
        if (this.mi <= 0) {
            this.mi = Float.valueOf(this.re / k.l).intValue();
        }
        int i2 = this.re;
        if (i2 > 0 && i2 > tp.k(this.st)) {
            this.re = tp.k(this.st);
            this.mi = Float.valueOf(this.mi * (tp.k(this.st) / this.re)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.re, this.mi);
        }
        layoutParams.width = this.re;
        layoutParams.height = this.mi;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        if (i == 9) {
            this.eb = "draw_ad";
            if (com.byazt.sqp.st.st(this.ix)) {
                v();
                return;
            } else {
                dm();
                return;
            }
        }
        this.eb = "embeded_ad";
        int lx = this.ix.lx();
        if (lx == 2) {
            l();
            return;
        }
        if (lx == 3) {
            re();
            return;
        }
        if (lx == 4) {
            k();
            return;
        }
        if (lx == 5) {
            lg();
            return;
        }
        if (lx == 15) {
            mi();
            return;
        }
        if (lx == 16) {
            m();
            return;
        }
        if (lx == 131) {
            m();
        } else if (lx != 166) {
            m();
        } else {
            sl();
        }
    }

    private void lg() {
        View b = com.byazt.jm.eb.b(this.st);
        this.ek = b;
        addView(b);
        FrameLayout frameLayout = (FrameLayout) this.ek.findViewById(2114387734);
        frameLayout.setVisibility(0);
        this.ek.findViewById(2114387955).setVisibility(8);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        TextView textView = (TextView) this.ek.findViewById(2114387633);
        tp.st((TextView) this.ek.findViewById(2114387658), this.ix);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView.setText(this.ix.vf());
        }
        View st = st(this.e);
        if (st != null) {
            frameLayout.removeAllViews();
            int i = this.re;
            frameLayout.addView(st, new ViewGroup.LayoutParams(i, (i * 9) / 16));
        }
        st(this, false);
        st(textView, true);
    }

    private void m() {
        View nh = com.byazt.jm.eb.nh(this.st);
        this.ek = nh;
        addView(nh);
        this.ek.findViewById(2114387734).setVisibility(8);
        this.ek.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387936);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        TextView textView = (TextView) this.ek.findViewById(2114387633);
        tp.st((TextView) this.ek.findViewById(2114387658), this.ix);
        st(imageView);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView.setText(this.ix.vf());
        }
        st(this, false);
        st(textView, true);
    }

    private void mi() {
        View nh = com.byazt.jm.eb.nh(this.st);
        this.ek = nh;
        addView(nh);
        this.ek.findViewById(2114387734).setVisibility(0);
        this.ek.findViewById(2114387955).setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) this.ek.findViewById(2114387965);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387913);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        TextView textView = (TextView) this.ek.findViewById(2114387855);
        TextView textView2 = (TextView) this.ek.findViewById(2114387856);
        TextView textView3 = (TextView) this.ek.findViewById(2114387633);
        TextView textView4 = (TextView) this.ek.findViewById(2114387908);
        TTRatingBar tTRatingBar = (TTRatingBar) this.ek.findViewById(2114387874);
        tp.st((TextView) this.ek.findViewById(2114387617), this.ix);
        com.byazt.va.ix.st(this.ix.nx()).to(imageView);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        int eb = this.ix.iv() != null ? this.ix.iv().eb() : 4;
        textView4.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(eb)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(eb);
        tTRatingBar.setStarImageWidth(tp.l(this.st, 15.0f));
        tTRatingBar.setStarImageHeight(tp.l(this.st, 14.0f));
        tTRatingBar.setStarImagePadding(tp.l(this.st, 4.0f));
        tTRatingBar.st();
        textView.setText(getNameOrSource());
        textView2.setText(getTitle());
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView3.setText(this.ix.vf());
        }
        View st = st(this.e);
        if (st != null) {
            int i = (this.re * TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED) / MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS;
            frameLayout.removeAllViews();
            frameLayout.addView(st, new ViewGroup.LayoutParams(i, (i * 16) / 9));
        }
        st(this, false);
        st(textView3, true);
    }

    private void re() {
        View b = com.byazt.jm.eb.b(this.st);
        this.ek = b;
        addView(b);
        this.ek.findViewById(2114387734).setVisibility(8);
        this.ek.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387936);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        TextView textView = (TextView) this.ek.findViewById(2114387633);
        tp.st((TextView) this.ek.findViewById(2114387658), this.ix);
        imageView.setAdjustViewBounds(true);
        imageView.setMaxHeight(this.mi);
        st(imageView);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView.setText(this.ix.vf());
        }
        st(this, false);
        st(textView, true);
    }

    private void sl() {
        String valueOf;
        String valueOf2;
        if (this.ix == null) {
            return;
        }
        View a2 = com.byazt.jm.eb.a(this.st);
        this.ek = a2;
        addView(a2);
        FrameLayout frameLayout = (FrameLayout) this.ek.findViewById(2114387621);
        TextView textView = (TextView) this.ek.findViewById(2114387827);
        TextView textView2 = (TextView) this.ek.findViewById(2114387937);
        View view = (TextView) this.ek.findViewById(2114387861);
        RoundImageView roundImageView = (RoundImageView) this.ek.findViewById(2114387902);
        RelativeLayout relativeLayout = (RelativeLayout) this.ek.findViewById(2114387851);
        TextView textView3 = (TextView) this.ek.findViewById(2114387622);
        TextView textView4 = (TextView) this.ek.findViewById(2114387672);
        TextView textView5 = (TextView) this.ek.findViewById(2114387703);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387881);
        if (com.byazt.sqp.st.st(this.ix)) {
            String lg = yq.lg(this.ix);
            if (TextUtils.isEmpty(lg) || roundImageView == null) {
                tp.st((View) relativeLayout, 8);
            } else {
                tp.st((View) relativeLayout, 0);
                com.byazt.va.ix.st(lg).to(roundImageView);
            }
            if (textView2 != null) {
                textView2.setText(yq.l(this.ix));
            }
            if (textView3 != null) {
                int k = yq.k(this.ix);
                if (k < 0) {
                    textView3.setVisibility(4);
                    tp.st((View) imageView, 4);
                } else {
                    String st = com.byazt.hd.i.st(this.st, "tt_live_fans_text");
                    if (k > 10000) {
                        valueOf2 = (k / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf2 = String.valueOf(k);
                    }
                    textView3.setText(String.format(st, valueOf2));
                }
            }
            if (textView4 != null) {
                int eb = yq.eb(this.ix);
                if (eb < 0) {
                    textView4.setVisibility(4);
                    tp.st((View) imageView, 4);
                } else {
                    String st2 = com.byazt.hd.i.st(this.st, "tt_live_watch_text");
                    if (eb > 10000) {
                        valueOf = (eb / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf = String.valueOf(eb);
                    }
                    textView4.setText(String.format(st2, valueOf));
                }
            }
            if (textView != null) {
                textView.setText(yq.re(this.ix));
            }
            View st3 = st(this.e);
            if (st3 != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(st3, new ViewGroup.LayoutParams(-1, -1));
            }
            com.byazt.rv.st t2 = t();
            st(roundImageView, t2, "click_live_avata");
            st(textView2, t2, "click_live_author_nickname");
            st(textView3, t2, "click_live_author_follower_count");
            st(textView4, t2, "click_live_author_following_count");
            st(textView, t2, "click_live_author_description");
            st(frameLayout, t2, "click_live_feed");
            st(view, t2, "click_live_button");
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    t.this.eb();
                }
            });
        }
    }

    private com.byazt.rv.st t() {
        Context context = this.st;
        zw zwVar = this.ix;
        String str = this.eb;
        final com.byazt.rv.st stVar = new com.byazt.rv.st(context, zwVar, str, uh.l(str)) { // from class: com.byazt.aji.t.8
            @Override // com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, com.byazt.tmb.m mVar) {
                if (view == null) {
                    super.st(view, mVar);
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("click_live_element", view.getTag());
                ((com.byazt.cbt.st) st(com.byazt.cbt.st.class)).st(hashMap);
                super.st(view, mVar);
            }
        };
        l lVar = new l() { // from class: com.byazt.aji.t.9
            @Override // com.byazt.aji.l
            public void st(View view, int i, com.byazt.tmb.x xVar) {
                try {
                    xVar.st().put("click_extra_map", ((com.byazt.cbt.st) stVar.st(com.byazt.cbt.st.class)).eb());
                } catch (JSONException unused) {
                }
                t.this.st(view, i, xVar);
            }
        };
        com.byazt.nc.st stVar2 = (com.byazt.nc.st) stVar.st(com.byazt.nc.st.class);
        if (stVar2 != null) {
            stVar2.st(lVar);
            stVar2.st(2);
        }
        return stVar;
    }

    private void v() {
        String valueOf;
        String valueOf2;
        if (this.ix == null) {
            return;
        }
        View jz = com.byazt.jm.eb.jz(this.st);
        this.ek = jz;
        addView(jz);
        FrameLayout frameLayout = (FrameLayout) this.ek.findViewById(2114387765);
        TextView textView = (TextView) this.ek.findViewById(2114387899);
        View view = (RelativeLayout) this.ek.findViewById(2114387650);
        RoundImageView roundImageView = (RoundImageView) this.ek.findViewById(2114387818);
        RelativeLayout relativeLayout = (RelativeLayout) this.ek.findViewById(2114387777);
        TextView textView2 = (TextView) this.ek.findViewById(2114387768);
        TextView textView3 = (TextView) this.ek.findViewById(2114387619);
        TextView textView4 = (TextView) this.ek.findViewById(2114387895);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387881);
        if (com.byazt.sqp.st.st(this.ix)) {
            String lg = yq.lg(this.ix);
            if (TextUtils.isEmpty(lg) || roundImageView == null) {
                tp.st((View) relativeLayout, 8);
            } else {
                tp.st((View) relativeLayout, 0);
                com.byazt.va.ix.st(lg).to(roundImageView);
            }
            if (textView != null) {
                textView.setText(yq.l(this.ix));
            }
            if (textView2 != null) {
                int k = yq.k(this.ix);
                if (k < 0) {
                    textView2.setVisibility(4);
                    tp.st((View) imageView, 4);
                } else {
                    String st = com.byazt.hd.i.st(this.st, "tt_live_fans_text");
                    if (k > 10000) {
                        valueOf2 = (k / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf2 = String.valueOf(k);
                    }
                    textView2.setText(String.format(st, valueOf2));
                }
            }
            if (textView3 != null) {
                int eb = yq.eb(this.ix);
                if (eb < 0) {
                    tp.st((View) imageView, 4);
                    textView3.setVisibility(4);
                } else {
                    String st2 = com.byazt.hd.i.st(this.st, "tt_live_watch_text");
                    if (eb > 10000) {
                        valueOf = (eb / 10000.0f) + IAdInterListener.AdReqParam.WIDTH;
                    } else {
                        valueOf = String.valueOf(eb);
                    }
                    textView3.setText(String.format(st2, valueOf));
                }
            }
            if (textView4 != null) {
                textView4.setText(yq.re(this.ix));
            }
            View st3 = st(this.e);
            if (st3 != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(st3, new ViewGroup.LayoutParams(-1, -1));
            }
            com.byazt.rv.st t2 = t();
            st(roundImageView, t2, "click_live_avata");
            st(textView, t2, "click_live_author_nickname");
            st(textView2, t2, "click_live_author_follower_count");
            st(textView3, t2, "click_live_author_following_count");
            st(textView4, t2, "click_live_author_description");
            st(frameLayout, t2, "click_live_feed");
            st(view, t2, "click_live_button");
        }
    }

    @Override // com.byazt.aji.BackupView, com.byazt.sr.st
    public void b_(int i) {
        super.b_(i);
        eb(i);
    }

    public void ix() {
        TextView textView = this.f;
        if (textView == null || this.q == null) {
            return;
        }
        textView.setTextColor(-1);
        this.q.setTextColor(-1);
    }

    public void st(zw zwVar, NativeExpressView nativeExpressView, com.byazt.sv.l lVar) {
        setBackgroundColor(-1);
        this.ix = zwVar;
        this.e = nativeExpressView;
        this.iy = lVar;
        int sl = uh.sl(zwVar);
        this.ax = sl;
        ix(sl);
        int v = uh.v(this.ix);
        l(v);
        eb(com.byazt.hv.dm.iy().ja());
        int i = v != 9 ? -2 : -1;
        this.e.addView(this, new ViewGroup.LayoutParams(i, i));
    }

    private void k() {
        View ja = com.byazt.jm.eb.ja(this.st);
        this.ek = ja;
        addView(ja);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387695);
        ImageView imageView2 = (ImageView) this.ek.findViewById(2114387692);
        ImageView imageView3 = (ImageView) this.ek.findViewById(2114387690);
        ImageView imageView4 = (ImageView) this.ek.findViewById(2114387931);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        TextView textView = (TextView) this.ek.findViewById(2114387633);
        tp.st((TextView) this.ek.findViewById(2114387658), this.ix);
        com.byazt.va.ix.st(this.ix.r().get(0)).to(imageView);
        com.byazt.va.ix.st(this.ix.r().get(1)).to(imageView2);
        com.byazt.va.ix.st(this.ix.r().get(2)).to(imageView3);
        com.byazt.va.ix.st(this.ix.nx()).to(imageView4);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView.setText(this.ix.vf());
        }
        st(this, false);
        st(textView, true);
    }

    private void st(ImageView imageView) {
        com.byazt.va.ix.st(this.ix.r().get(0)).to(imageView);
        if (com.byazt.agh.st.k(this.ix)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), com.byazt.agh.st.lg(this.ix), com.byazt.swv.st.st(this.ix), com.byazt.agh.st.m(this.ix));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            com.byazt.agh.st.st(imageView, upieImageView);
        }
    }

    private void st(View view, TextView textView, zw zwVar) {
        if (view == null || textView == null) {
            return;
        }
        if (zwVar == null) {
            view.setVisibility(0);
            return;
        }
        if (TextUtils.isEmpty(zwVar.ht())) {
            view.setVisibility(0);
            textView.setVisibility(8);
            tp.st(view, zwVar);
        } else {
            view.setVisibility(8);
            textView.setVisibility(0);
            tp.st(textView, zwVar);
        }
    }

    private void st(View view, com.byazt.rv.ix ixVar, String str) {
        if (view == null || ixVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        view.setTag(str);
        view.setOnClickListener(ixVar);
    }

    @Override // com.byazt.aji.BackupView
    public void st(View view, int i, com.byazt.tmb.x xVar) {
        NativeExpressView nativeExpressView = this.e;
        if (nativeExpressView != null) {
            if (i == 1 && nativeExpressView.getClickListener() != null) {
                this.e.getClickListener().ix(this.g);
            }
            if (i == 2 && this.e.getClickCreativeListener() != null) {
                this.e.getClickCreativeListener().ix(this.g);
            }
            this.e.st(view, i, xVar, -1);
        }
    }

    private void l() {
        View tp = com.byazt.jm.eb.tp(this.st);
        this.ek = tp;
        addView(tp);
        ImageView imageView = (ImageView) this.ek.findViewById(2114387936);
        this.g = (ImageView) this.ek.findViewById(2114387854);
        this.q = (TextView) this.ek.findViewById(2114387920);
        this.f = (TextView) this.ek.findViewById(2114387940);
        st((LinearLayout) this.ek.findViewById(2114387660), (TextView) this.ek.findViewById(2114387658), this.ix);
        st(imageView);
        this.q.setText(getDescription());
        this.f.setText(getTitle());
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.aji.t.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.eb();
            }
        });
        st(this, true);
    }

    @Override // com.byazt.aji.BackupView
    public NativeVideoTsView st(Context context, zw zwVar, String str, boolean z, boolean z2) {
        if ("draw_ad".equals(str)) {
            return new NativeDrawVideoTsView(context, zwVar, str, z, z2);
        }
        return new NativeVideoTsView(context, zwVar, str, z, z2);
    }

    public void st() {
        if (this.f == null || this.q == null) {
            return;
        }
        int lx = this.ix.lx();
        if (lx != 2) {
            if (lx != 3) {
                if (lx == 4) {
                    this.f.setTextColor(Color.parseColor("#FF3E3E3E"));
                    this.q.setTextColor(Color.parseColor("#FF3E3E3E"));
                    return;
                } else if (lx != 5 && lx != 15 && lx != 16) {
                    return;
                }
            }
            this.f.setTextColor(Color.parseColor("#FF222222"));
            this.q.setTextColor(Color.parseColor("#FF505050"));
            return;
        }
        this.f.setTextColor(Color.parseColor("#FFBCBCBC"));
        this.q.setTextColor(Color.parseColor("#FF999999"));
    }
}
