package com.hihonor.adsdk.reward.e;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.base.widget.RadiusConstrainLayout;
import com.hihonor.adsdk.base.widget.download.HnDownloadButton;
import com.hihonor.adsdk.reward.R;
import com.hihonor.adsdk.reward.e.a;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class c extends a.b {
    private static final String z = "BaseRewardViewHolder";
    protected BaseAd c;
    protected AdListener d;
    protected x e;
    protected com.hihonor.adsdk.base.widget.base.e f;
    protected final Context g;
    protected final View h;
    protected final ImageView i;
    protected final HnDownloadButton j;
    protected final TextView k;
    protected final TextView l;
    protected final TextView m;
    protected final TextView n;
    protected final TextView o;
    protected final TextView p;
    protected final TextView q;
    protected final w r;
    protected boolean s;
    protected boolean t;
    protected boolean u;
    protected boolean v;
    protected boolean w;
    protected boolean x;
    protected boolean y;

    public c(View view, Context context) {
        super(view, context);
        this.f = new com.hihonor.adsdk.base.widget.base.e();
        this.r = new w();
        this.g = this.f5006a.getContext();
        this.h = b(R.id.ad_reward_picture_text_view);
        this.j = (HnDownloadButton) b(R.id.ad_reward_download);
        this.i = (ImageView) b(R.id.ad_reward_image);
        this.k = (TextView) b(R.id.ad_reward_title);
        this.l = (TextView) b(R.id.ad_reward_brand);
        this.m = (TextView) b(R.id.ad_reward_company_name);
        this.n = (TextView) b(R.id.ad_reward_version);
        this.o = (TextView) b(R.id.ad_reward_privacy);
        this.p = (TextView) b(R.id.ad_reward_permissions);
        this.q = (TextView) b(R.id.ad_reward_source);
    }

    public void a(BaseAd baseAd, AdListener adListener, o oVar, x xVar) {
        if (baseAd == null) {
            com.hihonor.adsdk.common.b.b.hnadse(z, "bindData baseAd is null", new Object[0]);
            return;
        }
        this.c = baseAd;
        this.d = adListener;
        this.e = xVar;
        this.f.hnadsa(baseAd);
        if (Objects.isNull(this.f5006a)) {
            com.hihonor.adsdk.common.b.b.hnadse(z, "bindData,rootView is null", new Object[0]);
            return;
        }
        h();
        o();
        f();
        i();
        m();
        d();
        e();
        n();
        k();
        j();
        g();
        l();
    }

    public void d() {
        View view = this.f5006a;
        BaseAd baseAd = this.c;
        com.hihonor.adsdk.base.widget.base.e eVar = this.f;
        w wVar = this.r;
        com.hihonor.adsdk.reward.c.a(view, baseAd, eVar, wVar.f5020a, wVar.b, this.d, this.t, wVar.c);
    }

    public void e() {
        com.hihonor.adsdk.reward.c.a(this.f5006a, this.c, this.u);
    }

    public void f() {
        com.hihonor.adsdk.reward.c.a(this.f5006a, this.c);
    }

    public void g() {
        com.hihonor.adsdk.reward.c.b(this.f5006a, this.c, this.y);
    }

    public void h() {
        if (Objects.nonNull(this.f5006a)) {
            this.f5006a.setOnTouchListener(this.r);
            View view = this.f5006a;
            BaseAd baseAd = this.c;
            com.hihonor.adsdk.base.widget.base.e eVar = this.f;
            w wVar = this.r;
            com.hihonor.adsdk.reward.c.a(view, baseAd, eVar, 9, wVar.f5020a, wVar.b, this.d, wVar.c);
        }
        if (Objects.nonNull(this.h)) {
            this.h.setOnTouchListener(this.r);
            View view2 = this.h;
            BaseAd baseAd2 = this.c;
            com.hihonor.adsdk.base.widget.base.e eVar2 = this.f;
            w wVar2 = this.r;
            com.hihonor.adsdk.reward.c.a(view2, baseAd2, eVar2, 9, wVar2.f5020a, wVar2.b, this.d, wVar2.c);
        }
    }

    public void i() {
        Context context = this.g;
        View view = this.f5006a;
        BaseAd baseAd = this.c;
        com.hihonor.adsdk.base.widget.base.e eVar = this.f;
        w wVar = this.r;
        com.hihonor.adsdk.reward.c.a(context, view, baseAd, eVar, wVar.f5020a, wVar.b, this.d, wVar.c);
    }

    public void j() {
        com.hihonor.adsdk.reward.c.c(this.f5006a, this.c, this.x);
    }

    public void k() {
        com.hihonor.adsdk.reward.c.d(this.f5006a, this.c, this.w);
    }

    public void l() {
        if (Objects.isNull(this.f5006a)) {
            com.hihonor.adsdk.common.b.b.hnadse(z, "initSeparatorView,rootView is null", new Object[0]);
            return;
        }
        View findViewById = this.f5006a.findViewById(R.id.ad_reward_factor_dividing_0);
        View findViewById2 = this.f5006a.findViewById(R.id.ad_reward_factor_dividing_1);
        View findViewById3 = this.f5006a.findViewById(R.id.ad_reward_factor_dividing_2);
        View findViewById4 = this.f5006a.findViewById(R.id.ad_reward_factor_dividing_3);
        if (Objects.isNull(findViewById) || Objects.isNull(findViewById2) || Objects.isNull(findViewById3) || Objects.isNull(findViewById4)) {
            com.hihonor.adsdk.common.b.b.hnadse(z, "No dividing line", new Object[0]);
        } else {
            com.hihonor.adsdk.common.f.w.hnadsa(this.m, findViewById, this.o, findViewById2, this.p, findViewById3, this.q, findViewById4, this.n);
        }
    }

    public void m() {
        com.hihonor.adsdk.reward.c.e(this.f5006a, this.c, this.s);
    }

    public void n() {
        com.hihonor.adsdk.reward.c.f(this.f5006a, this.c, this.v);
    }

    public void o() {
        if (Objects.isNull(this.f5006a)) {
            com.hihonor.adsdk.common.b.b.hnadse(z, "initViewGroupRadius,rootView is null", new Object[0]);
            return;
        }
        RadiusConstrainLayout radiusConstrainLayout = (RadiusConstrainLayout) this.f5006a.findViewById(R.id.ad_reward_layout_radius);
        if (radiusConstrainLayout != null) {
            radiusConstrainLayout.setRadius(this.g.getResources().getDimension(R.dimen.dimens_12));
        }
    }
}
