package com.bytedance.sdk.openadsdk.core.activity.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ar.BaseLandingPageActivity;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.gi;
import com.byazt.hd.i;
import com.byazt.hd.lg;
import com.byazt.hd.z;
import com.byazt.hv.dm;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.byazt.jm.eb;
import com.byazt.ka.RoundImageView;
import com.byazt.ka.TTProgressBar;
import com.byazt.ld.ix;
import com.byazt.qc.SSWebView;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sq.k;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.va.ix;
import com.byazt.wy.st;
import com.igexin.sdk.PushConsts;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTVideoWebPageActivity extends BaseLandingPageActivity {

    /* renamed from: a, reason: collision with root package name */
    private RoundImageView f3957a;
    private TextView b;
    protected NativeVideoTsView by;
    private st ds;
    protected l j;
    private TextView ja;
    private RelativeLayout jz;
    private int px;
    private long tp;
    private FrameLayout uh;
    private RelativeLayout yq;
    private int zw = 0;
    private int gu = 0;
    private int rt = 0;
    private int oj = 0;
    private boolean an = false;
    private final l.ix nh = new l.ix() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.1
        @Override // com.byazt.r.l.ix
        public void st(boolean z) {
            TTVideoWebPageActivity.this.an = z;
            if (TTVideoWebPageActivity.this.isFinishing()) {
                return;
            }
            if (!z) {
                tp.st((View) TTVideoWebPageActivity.this.i, 0);
                tp.st((View) TTVideoWebPageActivity.this.yq, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoWebPageActivity.this.uh.getLayoutParams();
                marginLayoutParams.width = TTVideoWebPageActivity.this.rt;
                marginLayoutParams.height = TTVideoWebPageActivity.this.oj;
                marginLayoutParams.leftMargin = TTVideoWebPageActivity.this.gu;
                marginLayoutParams.topMargin = TTVideoWebPageActivity.this.zw;
                TTVideoWebPageActivity.this.uh.setLayoutParams(marginLayoutParams);
                return;
            }
            tp.st((View) TTVideoWebPageActivity.this.i, 8);
            tp.st((View) TTVideoWebPageActivity.this.yq, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoWebPageActivity.this.uh.getLayoutParams();
            TTVideoWebPageActivity.this.gu = marginLayoutParams2.leftMargin;
            TTVideoWebPageActivity.this.zw = marginLayoutParams2.topMargin;
            TTVideoWebPageActivity.this.rt = marginLayoutParams2.width;
            TTVideoWebPageActivity.this.oj = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            TTVideoWebPageActivity.this.uh.setLayoutParams(marginLayoutParams2);
        }
    };
    private boolean s = false;
    private boolean sp = true;
    private final gi.st au = new gi.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.2
        @Override // com.byazt.hd.gi.st
        public void st(Context context, Intent intent, boolean z, int i) {
            if (PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(intent.getAction())) {
                if (TTVideoWebPageActivity.this.px == 0 && i != 0) {
                    TTVideoWebPageActivity tTVideoWebPageActivity = TTVideoWebPageActivity.this;
                    if (tTVideoWebPageActivity.i != null && tTVideoWebPageActivity.m != null) {
                        lg.ix().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TTVideoWebPageActivity tTVideoWebPageActivity2 = TTVideoWebPageActivity.this;
                                SSWebView sSWebView = tTVideoWebPageActivity2.i;
                                if (sSWebView != null) {
                                    sSWebView.loadUrl(tTVideoWebPageActivity2.m);
                                }
                            }
                        });
                    }
                }
                NativeVideoTsView nativeVideoTsView = TTVideoWebPageActivity.this.by;
                if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null && !TTVideoWebPageActivity.this.f() && TTVideoWebPageActivity.this.px != i) {
                    ((k) TTVideoWebPageActivity.this.by.getNativeVideoController()).st(context, i);
                }
                TTVideoWebPageActivity.this.px = i;
            }
        }
    };

    private void ax() {
        if (zw.ix(this.ut)) {
            try {
                if (this instanceof TTVideoScrollWebPageActivity) {
                    this.by = new NativeVideoTsView(this.eb, this.ut, true, true);
                } else {
                    this.by = new NativeVideoTsView(this.eb, this.ut, true, false);
                }
                if (this.by.getNativeVideoController() != null) {
                    this.by.getNativeVideoController().st(false);
                    if (this.ds != null) {
                        this.by.getNativeVideoController().l(this.ds.st);
                    }
                }
                this.by.setVideoAdInteractionListener(new com.byazt.nx.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.4
                    @Override // com.byazt.nx.st, com.byazt.r.l.InterfaceC0262l
                    public void st(long j, long j2) {
                        if (TTVideoWebPageActivity.this.g()) {
                            dm.iy().st(j);
                        }
                    }
                });
                if (!this.g) {
                    this.tp = 0L;
                }
                if (this.ds != null && this.by.getNativeVideoController() != null) {
                    this.by.getNativeVideoController().l(this.ds.mi);
                    this.by.getNativeVideoController().k(this.ds.eb);
                }
                if (this.by.getNativeVideoController() != null) {
                    this.by.getNativeVideoController().st(false);
                    this.by.getNativeVideoController().st(this.nh);
                    this.by.setIsQuiet(this.ut.er() == 1);
                }
                if (this.by.st(this.tp, this.sp, f())) {
                    this.uh.setVisibility(0);
                    this.uh.removeAllViews();
                    this.uh.addView(this.by);
                }
                if (f()) {
                    this.by.k(true);
                }
                this.j = this.by.getNativeVideoController();
            } catch (Exception e) {
                ax.st(e);
            }
            if (e.l(this.eb.getApplicationContext()) == 0) {
                try {
                    Activity activity = this.eb;
                    z.st(activity, i.st(activity, "tt_no_network"), 0);
                } catch (Exception unused) {
                }
            }
        }
    }

    private int e() {
        NativeVideoTsView nativeVideoTsView = this.by;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.by.getNativeVideoController().ek();
    }

    private long ek() {
        NativeVideoTsView nativeVideoTsView = this.by;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.by.getNativeVideoController().ax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        NativeVideoTsView nativeVideoTsView = this.by;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return true;
        }
        return this.by.getNativeVideoController().g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        zw zwVar = this.ut;
        if (zwVar == null) {
            return false;
        }
        int d = zwVar.d();
        return this.k == 1 && "embeded_ad_landingpage".equals(this.l) && (d == 1 || d == 2);
    }

    private void iy() {
        zw zwVar = this.ut;
        if (zwVar == null || zwVar.hb() != 4) {
            return;
        }
        tp.st((View) this.jz, 0);
        String af = !TextUtils.isEmpty(this.ut.af()) ? this.ut.af() : !TextUtils.isEmpty(this.ut.gc()) ? this.ut.gc() : !TextUtils.isEmpty(this.ut.ce()) ? this.ut.ce() : "";
        mp nx = this.ut.nx();
        if (nx != null && nx.st() != null) {
            tp.st((View) this.f3957a, 0);
            tp.st((View) this.b, 4);
            ix.st(nx).to(this.f3957a);
        } else if (!TextUtils.isEmpty(af)) {
            tp.st((View) this.f3957a, 4);
            tp.st((View) this.b, 0);
            this.b.setText(af.substring(0, 1));
        }
        if (this.ja != null && !TextUtils.isEmpty(af)) {
            this.ja.setText(af);
        }
        if (!TextUtils.isEmpty(this.ut.vf())) {
            this.wy.setText(this.ut.vf());
        }
        tp.st((View) this.ja, 0);
        if (g()) {
            tp.st((View) this.wy, 8);
        } else {
            tp.st((View) this.wy, 0);
        }
    }

    private boolean q() {
        com.byazt.ld.ix ixVar = this.c;
        return ixVar == null || !ixVar.l();
    }

    public void m() {
        gi.st(this.au, this.eb);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        v();
        NativeVideoTsView nativeVideoTsView = this.by;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.by.getNativeVideoController().m();
        }
        NativeVideoTsView nativeVideoTsView2 = this.by;
        if (nativeVideoTsView2 != null) {
            nativeVideoTsView2.g();
            this.by = null;
        }
        this.ut = null;
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onPause() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2;
        super.onPause();
        try {
            if (!this.s && q()) {
                this.s = true;
                this.j.re();
            }
        } catch (Throwable th) {
            ax.k("BaseLandingPageActivity", "onPause throw Exception :" + th.getMessage());
        }
        if (f() || ((nativeVideoTsView2 = this.by) != null && nativeVideoTsView2.getNativeVideoController() != null && this.by.getNativeVideoController().g())) {
            com.byazt.yk.l st = vr.st("sp_multi_native_video_data");
            st.put("key_video_is_update_flag", true);
            st.put("key_native_video_complete", true);
            st.put("key_video_isfromvideodetailpage", true);
        }
        if (f() || (nativeVideoTsView = this.by) == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        st(this.by.getNativeVideoController());
    }

    @Override // com.byazt.ar.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.sp = false;
        if (this.s && t() && q()) {
            this.s = false;
            this.j.dm();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        zw zwVar = this.ut;
        bundle.putString("material_meta", zwVar != null ? zwVar.cb().toString() : null);
        bundle.putLong("video_play_position", this.tp);
        bundle.putBoolean("is_complete", f());
        long j = this.tp;
        NativeVideoTsView nativeVideoTsView = this.by;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            j = this.by.getNativeVideoController().v();
        }
        bundle.putLong("video_play_position", j);
        super.onSaveInstanceState(bundle);
    }

    public boolean sl() {
        l lVar = this.j;
        return (lVar == null || lVar.iy() == null || !this.j.iy().isPlaying()) ? false : true;
    }

    public boolean t() {
        l lVar = this.j;
        return (lVar == null || lVar.iy() == null || !this.j.iy().isPaused()) ? false : true;
    }

    public void v() {
        try {
            gi.st(this.au);
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public boolean dm() {
        NativeVideoTsView nativeVideoTsView;
        if (super.dm()) {
            return true;
        }
        if (!this.an || (nativeVideoTsView = this.by) == null || nativeVideoTsView.getNativeVideoController() == null) {
            st("detail_back");
            return false;
        }
        ((com.byazt.r.st) this.by.getNativeVideoController()).eb(null, null);
        this.an = false;
        return true;
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public View mi() {
        return eb.st(this.eb, this.ut);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void re() {
        super.re();
        m();
        ax();
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void eb() {
        this.x = (TTProgressBar) findViewById(2114387922);
        this.i = (SSWebView) findViewById(2114387733);
        this.lg = (TTViewStub) findViewById(2114387956);
        st(new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.3
            @Override // com.byazt.ld.ix.st
            public void ix() {
                if (TTVideoWebPageActivity.this.t()) {
                    TTVideoWebPageActivity.this.j.dm();
                }
            }

            @Override // com.byazt.ld.ix.st
            public void st() {
                if (TTVideoWebPageActivity.this.sl()) {
                    TTVideoWebPageActivity.this.j.re();
                }
            }

            @Override // com.byazt.ld.ix.st
            public void st(int i, String str, boolean z) {
                if (TTVideoWebPageActivity.this.t()) {
                    TTVideoWebPageActivity.this.j.dm();
                }
            }
        }, true);
        this.uh = (FrameLayout) findViewById(2114387708);
        this.yq = (RelativeLayout) findViewById(2114387943);
        this.jz = (RelativeLayout) findViewById(2114387655);
        this.b = (TextView) findViewById(2114387957);
        this.ja = (TextView) findViewById(2114387764);
        this.wy = (TextView) findViewById(2114387686);
        this.f3957a = (RoundImageView) findViewById(2114387664);
        iy();
        ix();
        zw zwVar = this.ut;
        if (zwVar != null && this.yq != null && zwVar.ax()) {
            this.yq.setVisibility(8);
        }
        st(true);
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void st(Bundle bundle) {
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        this.px = e.l(getApplicationContext());
        Intent intent = getIntent();
        if (bundle != null && bundle.getLong("video_play_position") > 0) {
            this.tp = bundle.getLong("video_play_position", 0L);
        }
        String stringExtra = intent.getStringExtra("multi_process_data");
        if (stringExtra != null) {
            try {
                this.ds = st.st(new JSONObject(stringExtra));
            } catch (Exception unused2) {
            }
            st stVar = this.ds;
            if (stVar != null) {
                this.tp = stVar.mi;
            }
        }
        if (bundle != null) {
            String string = bundle.getString("material_meta");
            if (this.ut == null) {
                try {
                    this.ut = com.byazt.hv.st.st(new JSONObject(string));
                } catch (Throwable unused3) {
                }
            }
            long j = bundle.getLong("video_play_position");
            if (j > 0) {
                this.tp = j;
            }
        }
    }

    @Override // com.byazt.ar.BaseLandingPageActivity
    public void st(String str) {
        NativeVideoTsView nativeVideoTsView = this.by;
        com.byazt.zc.k.st(this.ut, "embeded_ad", str, ek(), e(), (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) ? null : uh.st(this.ut, this.by.getNativeVideoController().sl(), this.by.getNativeVideoController().iy()));
    }

    private void st(l lVar) {
        ax.k("mutilproces", "initFeedNaitiveControllerData-isComplete=" + lVar.g() + ",position=" + lVar.v() + ",totalPlayDuration=" + (lVar.ax() + lVar.sl()) + ",duration=" + lVar.ax());
        com.byazt.yk.l st = vr.st("sp_multi_native_video_data");
        st.put("key_video_is_update_flag", true);
        st.put("key_video_isfromvideodetailpage", true);
        st.put("key_native_video_complete", lVar.g());
        st.put("key_video_current_play_position", lVar.v());
        st.put("key_video_total_play_duration", lVar.ax() + lVar.sl());
        st.put("key_video_duration", lVar.ax());
    }
}
