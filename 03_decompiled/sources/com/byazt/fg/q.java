package com.byazt.fg;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.hd.i;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.WriggleGuideAnimationView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class q implements mi<WriggleGuideAnimationView> {
    public boolean dm;
    public com.byazt.ft.mi eb;
    public WriggleGuideAnimationView ix;
    public DynamicBaseWidget k;
    public Context l;
    public com.byazt.ft.m mi;
    public String re;
    public int st;

    public q(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, String str, com.byazt.ft.m mVar, boolean z, int i) {
        this.l = context;
        this.k = dynamicBaseWidget;
        this.eb = miVar;
        this.re = str;
        this.mi = mVar;
        this.dm = z;
        this.st = i;
        eb();
    }

    private void eb() {
        int oj = this.eb.oj();
        final com.byazt.qf.st dynamicClickListener = this.k.getDynamicClickListener();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("convertActionType", 2);
            dynamicClickListener.st(jSONObject);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.re)) {
            Context context = this.l;
            WriggleGuideAnimationView wriggleGuideAnimationView = new WriggleGuideAnimationView(context, com.byazt.ky.st.lg(context), this.mi, this.dm, this.st);
            this.ix = wriggleGuideAnimationView;
            if (wriggleGuideAnimationView.getWriggleLayout() != null) {
                this.ix.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.ix.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.eb.n())) {
                    this.ix.getTopTextView().setText(i.ix(this.l, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.ix.getTopTextView().setText(this.eb.n());
                }
            }
        } else {
            Context context2 = this.l;
            this.ix = new WriggleGuideAnimationView(context2, com.byazt.ky.st.lg(context2), this.mi, this.dm, this.st);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.ix.setTranslationY(-((int) com.byazt.qh.dm.st(this.l, oj)));
        this.ix.setLayoutParams(layoutParams);
        this.ix.setShakeText(this.eb.ja());
        this.ix.setClipChildren(false);
        final View wriggleProgressIv = this.ix.getWriggleProgressIv();
        this.ix.setOnShakeViewListener(new WriggleGuideAnimationView.st() { // from class: com.byazt.fg.q.1
            @Override // com.byazt.zp.WriggleGuideAnimationView.st
            public void st() {
                if (wriggleProgressIv != null) {
                    if (q.this.ix != null) {
                        q.this.ix.setOnClickListener((View.OnClickListener) dynamicClickListener);
                        q.this.ix.performClick();
                    }
                    if (q.this.eb == null || !q.this.eb.s()) {
                        return;
                    }
                    q.this.ix.setOnClickListener(null);
                }
            }
        });
    }

    @Override // com.byazt.fg.mi
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public WriggleGuideAnimationView l() {
        return this.ix;
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        this.ix.clearAnimation();
    }

    @Override // com.byazt.fg.mi
    public void st() {
        this.ix.st();
    }
}
