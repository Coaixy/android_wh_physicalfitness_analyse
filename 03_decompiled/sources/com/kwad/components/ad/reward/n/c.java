package com.kwad.components.ad.reward.n;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSRatingBar;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.sdk.core.download.a.a implements com.kwad.sdk.widget.d {
    private KsAppTagsView CA;
    private a CB;
    private volatile boolean CC = false;
    private com.kwad.components.ad.j.a CD;
    private Runnable CE;
    private View Cr;
    private View Cs;
    private Button Ct;
    private Button Cu;
    private TextView Cv;
    private ImageView Cw;
    private TextView Cx;
    private TextView Cy;
    private KSRatingBar Cz;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    public interface a {
        void d(boolean z, int i);
    }

    public static class b {
        private float CG;
        private List<String> CH;
        private int CI = 15;
        private String CJ;
        private String appName;
        private String tw;
        private String tx;

        public static b ab(AdTemplate adTemplate) {
            if (adTemplate == null) {
                return null;
            }
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            b bVar = new b();
            if (com.kwad.sdk.core.response.b.e.O(adTemplate)) {
                bVar.appName = com.kwad.sdk.core.response.b.a.aB(eM);
            } else {
                bVar.appName = com.kwad.sdk.core.response.b.a.az(eM);
            }
            bVar.CG = com.kwad.sdk.core.response.b.a.aG(eM);
            bVar.tx = com.kwad.sdk.core.response.b.a.ay(eM);
            if (com.kwad.sdk.core.response.b.e.O(adTemplate)) {
                bVar.tw = com.kwad.sdk.core.response.b.a.cT(eM);
            } else {
                bVar.tw = com.kwad.sdk.core.response.b.a.ct(eM);
            }
            if (com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(adTemplate)))) {
                bVar.CI = com.kwad.components.ad.reward.a.b.hI();
                bVar.CJ = "安装并体验%s秒  可领取奖励";
            } else {
                bVar.CI = com.kwad.sdk.core.config.e.JT();
                bVar.CJ = "浏览详情页%s秒，领取奖励";
            }
            bVar.CH = com.kwad.sdk.core.response.b.d.eD(adTemplate);
            return bVar;
        }

        public final String ls() {
            return String.format(this.CJ, Integer.valueOf(this.CI));
        }
    }

    public c(View view) {
        this.Cr = view;
        initView();
        this.CD = new com.kwad.components.ad.j.a(view);
    }

    private void e(View view, boolean z) {
        int id = view.getId();
        if (id == R.id.ksad_reward_apk_info_install_container || id == R.id.ksad_reward_apk_info_install_action || id == R.id.ksad_reward_apk_info_install_start) {
            com.kwad.sdk.core.d.c.d("ApkInfoCardViewHelper", "onClick install");
            this.CC = true;
            a aVar = this.CB;
            if (aVar != null) {
                aVar.d(z, 1);
            }
        }
    }

    private void initView() {
        this.Ct = (Button) this.Cr.findViewById(R.id.ksad_reward_apk_info_install_action);
        this.Cu = (Button) this.Cr.findViewById(R.id.ksad_reward_apk_info_install_start);
        this.Cs = this.Cr.findViewById(R.id.ksad_reward_apk_info_install_container);
        this.Cw = (ImageView) this.Cr.findViewById(R.id.ksad_reward_apk_info_icon);
        this.Cv = (TextView) this.Cr.findViewById(R.id.ksad_reward_apk_info_name);
        this.Cx = (TextView) this.Cr.findViewById(R.id.ksad_reward_apk_info_desc);
        this.Cz = (KSRatingBar) this.Cr.findViewById(R.id.ksad_reward_apk_info_score);
        this.CA = (KsAppTagsView) this.Cr.findViewById(R.id.ksad_reward_apk_info_tags);
    }

    public final void j(String str, int i) {
        Button button = this.Cu;
        if (button == null || str == null || i == 0) {
            return;
        }
        button.setText(str);
    }

    public final void lq() {
        Runnable runnable;
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.c(this);
        }
        com.kwad.components.ad.j.a aVar = this.CD;
        if (aVar != null) {
            aVar.lq();
        }
        View view = this.Cs;
        if (view == null || (runnable = this.CE) == null) {
            return;
        }
        view.removeCallbacks(runnable);
        this.CE = null;
    }

    public final void lr() {
        this.CD.nW();
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFailed() {
        AdTemplate adTemplate = this.mAdTemplate;
        this.Cu.setText(adTemplate != null ? com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即下载");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFinished() {
        AdTemplate adTemplate = this.mAdTemplate;
        this.Cu.setText(adTemplate == null ? "" : com.kwad.sdk.core.response.b.a.cF(adTemplate));
    }

    @Override // com.kwad.sdk.core.download.a.a, com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadStarted() {
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onIdle() {
        AdTemplate adTemplate = this.mAdTemplate;
        this.Cu.setText(adTemplate != null ? com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即下载");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onInstalled() {
        AdTemplate adTemplate = this.mAdTemplate;
        this.Cu.setText(adTemplate != null ? com.kwad.sdk.core.response.b.a.af(com.kwad.sdk.core.response.b.e.eM(adTemplate)) : "立即打开");
    }

    @Override // com.kwad.sdk.core.download.a.a
    public final void onPaused(int i) {
        super.onPaused(i);
        if (i != 0) {
            this.CD.nW();
            this.Cu.setText(com.kwad.sdk.core.response.b.a.ew(i));
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onProgressUpdate(int i) {
        if (i != 0) {
            this.CD.nW();
            this.Cu.setText(com.kwad.sdk.core.response.b.a.ev(i));
        }
    }

    public final void a(com.kwad.components.core.e.d.d dVar) {
        this.mApkDownloadHelper = dVar;
        if (dVar != null) {
            dVar.b(this);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            e(view, false);
        }
    }

    public final void c(AdTemplate adTemplate, boolean z) {
        this.mAdTemplate = adTemplate;
        b ab = b.ab(adTemplate);
        if (ab == null) {
            return;
        }
        KSImageLoader.loadAppIcon(this.Cw, ab.tw, adTemplate, 12);
        this.Cv.setText(ab.appName);
        this.Cx.setText(ab.tx);
        this.Cz.setStar(ab.CG);
        if (com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(adTemplate)))) {
            this.Cu.setText(com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
            this.Cz.setVisibility(0);
        } else {
            this.Cu.setText("查看详情");
            this.Cz.setVisibility(8);
        }
        this.Ct.setText(ab.ls());
        this.Ct.setClickable(true);
        this.Cu.setClickable(true);
        this.Cs.setClickable(true);
        new com.kwad.sdk.widget.h(this.Ct, this);
        new com.kwad.sdk.widget.h(this.Cu, this);
        new com.kwad.sdk.widget.h(this.Cs, this);
        List<String> list = ab.CH;
        if (z && list.size() == 0) {
            this.Cx.setVisibility(8);
            TextView textView = (TextView) this.Cr.findViewById(R.id.ksad_reward_apk_info_desc_2);
            this.Cy = textView;
            textView.setVisibility(0);
            this.Cy.setText(ab.tx);
        }
        if (list.size() == 0) {
            this.CA.setVisibility(8);
        }
        this.CA.setAppTags(list);
        if (this.CE == null) {
            this.CE = new Runnable() { // from class: com.kwad.components.ad.reward.n.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.kwad.sdk.core.d.c.d("ApkInfoCardViewHelper", hashCode() + " parentHeight: " + c.this.Cs.getHeight());
                    if (c.this.CC) {
                        return;
                    }
                    c.this.CD.jl();
                }
            };
        }
        this.Cs.postDelayed(this.CE, 1600L);
    }

    public final void a(a aVar) {
        this.CB = aVar;
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        e(view, true);
    }
}
