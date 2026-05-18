package com.byazt.aji;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 2052})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class BackupView extends FrameLayout implements com.byazt.sr.st {
    public int dm;
    public String eb;
    public zw ix;
    public Dialog k;
    public com.byazt.ld.ix l;
    public boolean lg;
    public boolean m;
    public int mi;
    public int re;
    public com.byazt.wy.st sl;
    public Context st;
    public NativeVideoTsView t;
    public String v;

    public BackupView(Context context) {
        super(context);
        this.eb = "embeded_ad";
        this.lg = true;
        this.m = true;
        this.sl = new com.byazt.wy.st();
        st();
    }

    private boolean ix() {
        if (k()) {
            return l();
        }
        zw zwVar = this.ix;
        return zwVar != null && zw.ix(zwVar);
    }

    private boolean k() {
        return TextUtils.equals(this.eb, "splash_ad") || TextUtils.equals(this.eb, "cache_splash_ad");
    }

    private boolean l() {
        com.byazt.o.k ek;
        zw zwVar = this.ix;
        return (zwVar == null || zwVar.wg() == 1 || (ek = ez.ek(this.ix)) == null || TextUtils.isEmpty(ek.getVideo_url())) ? false : true;
    }

    private void st() {
        setTag("tt_express_backup_fl_tag_26");
    }

    @Override // com.byazt.sr.st
    public void b_(int i) {
    }

    public void eb() {
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.show();
            return;
        }
        com.byazt.ld.ix ixVar = this.l;
        if (ixVar != null) {
            ixVar.st();
        } else {
            TTDelegateActivity.st(getContext(), this.ix);
        }
    }

    public String getDescription() {
        return !TextUtils.isEmpty(this.ix.af()) ? this.ix.af() : !TextUtils.isEmpty(this.ix.gc()) ? this.ix.gc() : "";
    }

    public zw getMeta() {
        return this.ix;
    }

    public String getNameOrSource() {
        zw zwVar = this.ix;
        return zwVar == null ? "" : (zwVar.iv() == null || TextUtils.isEmpty(this.ix.iv().l())) ? !TextUtils.isEmpty(this.ix.ce()) ? this.ix.ce() : "" : this.ix.iv().l();
    }

    public float getRealHeight() {
        return tp.k(this.st, this.mi);
    }

    public float getRealWidth() {
        return tp.k(this.st, this.re);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        return (this.ix.iv() == null || TextUtils.isEmpty(this.ix.iv().l())) ? !TextUtils.isEmpty(this.ix.ce()) ? this.ix.ce() : !TextUtils.isEmpty(this.ix.af()) ? this.ix.af() : "" : this.ix.iv().l();
    }

    public com.byazt.wy.st getVideoModel() {
        return this.sl;
    }

    public void setDislikeInner(com.byazt.uj.mi miVar) {
        if (miVar instanceof com.byazt.ld.ix) {
            this.l = (com.byazt.ld.ix) miVar;
        }
    }

    public void setDislikeOuter(Dialog dialog) {
        this.k = dialog;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void setThemeChangeReceiver(ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        if (themeStatusBroadcastReceiver == null) {
            return;
        }
        themeStatusBroadcastReceiver.st(this);
    }

    public abstract void st(View view, int i, com.byazt.tmb.x xVar);

    public void st(View view, boolean z) {
        final com.byazt.rv.ix ixVar;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.st;
            zw zwVar = this.ix;
            String str = this.eb;
            ixVar = new com.byazt.rv.st(context, zwVar, str, uh.l(str));
        } else {
            Context context2 = this.st;
            zw zwVar2 = this.ix;
            String str2 = this.eb;
            ixVar = new com.byazt.rv.ix(context2, zwVar2, str2, uh.l(str2));
        }
        view.setOnTouchListener(ixVar);
        view.setOnClickListener(ixVar);
        l lVar = new l() { // from class: com.byazt.aji.BackupView.1
            @Override // com.byazt.aji.l
            public void st(View view2, int i, com.byazt.tmb.x xVar) {
                try {
                    xVar.st().put("click_extra_map", ((com.byazt.cbt.st) ixVar.st(com.byazt.cbt.st.class)).eb());
                } catch (JSONException unused) {
                }
                BackupView.this.st(view2, i, xVar);
            }
        };
        com.byazt.nc.st stVar = (com.byazt.nc.st) ixVar.st(com.byazt.nc.st.class);
        if (stVar != null) {
            stVar.st(lVar);
            stVar.st(z ? 2 : 1);
        }
    }

    public void ix(int i) {
        this.m = this.ix.er() == 1;
        int re = com.byazt.hv.jf.ix().re(i);
        if (3 == re) {
            this.lg = false;
            return;
        }
        if (1 != re || !com.byazt.hd.e.k(this.st)) {
            if (2 == re) {
                if (com.byazt.hd.e.eb(this.st) || com.byazt.hd.e.k(this.st) || com.byazt.hd.e.re(this.st)) {
                    this.lg = true;
                    return;
                }
                return;
            }
            if (5 != re) {
                return;
            }
            if (!com.byazt.hd.e.k(this.st) && !com.byazt.hd.e.re(this.st)) {
                return;
            }
        }
        this.lg = true;
    }

    public View st(final NativeExpressView nativeExpressView) {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2 = this.t;
        if (nativeVideoTsView2 != null) {
            return nativeVideoTsView2;
        }
        if (this.ix != null && this.st != null) {
            if (ix()) {
                try {
                    NativeVideoTsView st = st(this.st, this.ix, this.eb, true, false);
                    this.t = st;
                    st.setAdCreativeClickListener(new NativeVideoTsView.st() { // from class: com.byazt.aji.BackupView.2
                        @Override // com.byazt.sq.NativeVideoTsView.st
                        public void st(View view, int i) {
                            st expressInteractionListener = nativeExpressView.getExpressInteractionListener();
                            if (expressInteractionListener == null) {
                                return;
                            }
                            expressInteractionListener.st(view, i);
                        }
                    });
                    this.t.setVideoCacheUrl(this.v);
                    this.t.setControllerStatusCallBack(new NativeVideoTsView.k() { // from class: com.byazt.aji.BackupView.3
                        @Override // com.byazt.sq.NativeVideoTsView.k
                        public void st(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                            com.byazt.wy.st stVar = BackupView.this.sl;
                            stVar.st = z;
                            stVar.eb = j;
                            stVar.re = j2;
                            stVar.mi = j3;
                            stVar.k = z2;
                            stVar.dm = z3;
                        }
                    });
                    this.t.setIsAutoPlay(this.lg);
                    this.t.setIsQuiet(this.m);
                } catch (Throwable unused) {
                    this.t = null;
                }
            }
            if (ix() && (nativeVideoTsView = this.t) != null && nativeVideoTsView.st(0L, true, false)) {
                return this.t;
            }
        }
        return null;
    }

    public NativeVideoTsView st(Context context, zw zwVar, String str, boolean z, boolean z2) {
        return new NativeVideoTsView(context, zwVar, str, z, z2);
    }

    public void st(View view) {
        if (ez.ek(this.ix) == null || view == null) {
            return;
        }
        st(view, this.ix.ds() == 1 && this.lg);
    }
}
