package com.byazt.mk;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.cvx.v;
import com.byazt.gf.AdDownloadController;
import com.byazt.gf.AdDownloadEventConfig;
import com.byazt.gf.AdDownloadModel;
import com.byazt.lkz.ix;
import com.byazt.pw.BaseConstants;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.uzz.ix;
import com.byazt.yyx.sl;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 58, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.etv.ix {
    public static volatile ix ix = null;
    public static String st = "ix";
    public m l = m.st(sl.getContext());

    private ix() {
    }

    public static DownloadEventConfig l() {
        return new AdDownloadEventConfig.Builder().setClickButtonTag("landing_h5_download_ad_button").setClickItemTag("landing_h5_download_ad_button").setClickStartLabel("click_start_detail").setClickPauseLabel("click_pause_detail").setClickContinueLabel("click_continue_detail").setClickInstallLabel("click_install_detail").setClickOpenLabel("click_open_detail").setStorageDenyLabel("storage_deny_detail").setDownloadScene(1).setIsEnableClickEvent(false).setIsEnableNoChargeClickEvent(true).setIsEnableV3Event(false).build();
    }

    public Dialog ix(Context context, String str, boolean z, final DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2, IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (st(downloadModel.getId())) {
            if (z2) {
                st(downloadModel.getId(), downloadEventConfig, downloadController);
            } else {
                ix(downloadModel.getId());
            }
            return null;
        }
        if (context == null || TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            return null;
        }
        this.l.st(context, i, downloadStatusChangeListener, downloadModel);
        final DownloadEventConfig downloadEventConfig2 = (DownloadEventConfig) t.st(downloadEventConfig, l());
        final DownloadController downloadController2 = (DownloadController) t.st(downloadController, ix());
        downloadEventConfig2.setDownloadScene(1);
        if ((downloadController2.enableShowComplianceDialog() && com.byazt.yrd.ix.st().st(downloadModel)) ? true : (sl.lg().optInt("disable_lp_dialog", 0) == 1) | z) {
            this.l.st(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2, iDownloadButtonClickListener);
            return null;
        }
        v.st(st, "tryStartDownload show dialog appName:" + downloadModel.getDownloadUrl(), null);
        Dialog ix2 = sl.l().ix(new ix.st(context).st(downloadModel.getName()).ix("确认要下载此应用吗？").l("确认").k("取消").st(new ix.InterfaceC0206ix() { // from class: com.byazt.mk.ix.2
            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void ix(DialogInterface dialogInterface) {
                com.byazt.lt.st.st().st("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
                dialogInterface.dismiss();
            }

            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void l(DialogInterface dialogInterface) {
                com.byazt.lt.st.st().st("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
            }

            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void st(DialogInterface dialogInterface) {
                ix.this.l.st(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2);
                com.byazt.lt.st.st().st("landing_download_dialog_confirm", downloadModel, downloadEventConfig2, downloadController2);
                dialogInterface.dismiss();
            }
        }).st(0).st());
        com.byazt.lt.st.st().st("landing_download_dialog_show", downloadModel, downloadEventConfig2, downloadController2);
        return ix2;
    }

    public static ix st() {
        if (ix == null) {
            synchronized (ix.class) {
                try {
                    if (ix == null) {
                        ix = new ix();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    @Override // com.byazt.etv.ix
    public Dialog st(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        return st(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false);
    }

    @Override // com.byazt.etv.ix
    public Dialog st(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return st(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false, iDownloadButtonClickListener);
    }

    public Dialog st(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2) {
        return st(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, null);
    }

    public Dialog st(final Context context, final String str, final boolean z, @NonNull final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final DownloadStatusChangeListener downloadStatusChangeListener, final int i, final boolean z2, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return (Dialog) com.byazt.uzz.ix.st(new ix.st<Dialog>() { // from class: com.byazt.mk.ix.1
            @Override // com.byazt.uzz.ix.st
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Dialog ix() {
                return ix.this.ix(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, iDownloadButtonClickListener);
            }
        });
    }

    @Override // com.byazt.etv.ix
    public boolean st(Context context, long j, String str, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        com.byazt.js.ix k = com.byazt.bgu.re.st().k(j);
        if (k != null) {
            this.l.st(context, i, downloadStatusChangeListener, k.oy());
            return true;
        }
        DownloadModel st2 = com.byazt.bgu.re.st().st(j);
        if (st2 == null) {
            return false;
        }
        this.l.st(context, i, downloadStatusChangeListener, st2);
        return true;
    }

    @Override // com.byazt.etv.ix
    public boolean st(long j, int i) {
        DownloadModel st2 = com.byazt.bgu.re.st().st(j);
        if (st2 == null) {
            return false;
        }
        this.l.st(st2.getDownloadUrl(), i);
        return true;
    }

    public void st(long j, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        DownloadModel st2 = com.byazt.bgu.re.st().st(j);
        com.byazt.js.ix k = com.byazt.bgu.re.st().k(j);
        if (st2 == null && k != null) {
            st2 = k.oy();
        }
        if (st2 == null) {
            return;
        }
        if (downloadEventConfig != null && downloadController != null && !(downloadEventConfig instanceof com.byazt.qjk.l) && !(downloadController instanceof com.byazt.qjk.ix)) {
            downloadEventConfig.setDownloadScene(1);
            this.l.st(st2.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
        } else {
            ix(j);
        }
    }

    public void ix(long j) {
        DownloadModel st2 = com.byazt.bgu.re.st().st(j);
        com.byazt.js.ix k = com.byazt.bgu.re.st().k(j);
        if (st2 == null && k != null) {
            st2 = k.oy();
        }
        if (st2 == null) {
            return;
        }
        DownloadEventConfig ix2 = com.byazt.bgu.re.st().ix(j);
        DownloadController l = com.byazt.bgu.re.st().l(j);
        if (ix2 instanceof com.byazt.qjk.l) {
            ix2 = null;
        }
        if (l instanceof com.byazt.qjk.ix) {
            l = null;
        }
        if (k == null) {
            if (ix2 == null) {
                ix2 = l();
            }
            if (l == null) {
                l = ix();
            }
        } else {
            if (ix2 == null) {
                ix2 = new AdDownloadEventConfig.Builder().setClickButtonTag(k.m()).setRefer(k.lg()).setIsEnableV3Event(k.t()).setIsEnableClickEvent(false).setClickStartLabel("click_start_detail").setClickPauseLabel("click_pause_detail").setClickContinueLabel("click_continue_detail").setClickInstallLabel("click_install_detail").setStorageDenyLabel("storage_deny_detail").build();
            }
            if (l == null) {
                l = k.vz();
            }
        }
        DownloadEventConfig downloadEventConfig = ix2;
        DownloadController downloadController = l;
        downloadEventConfig.setDownloadScene(1);
        this.l.st(st2.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
    }

    @Override // com.byazt.etv.ix
    public boolean st(long j) {
        return (com.byazt.bgu.re.st().st(j) == null && com.byazt.bgu.re.st().k(j) == null) ? false : true;
    }

    @Override // com.byazt.etv.ix
    public boolean st(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return st(context, uri, downloadModel, downloadEventConfig, downloadController, null);
    }

    @Override // com.byazt.etv.ix
    public boolean st(final Context context, final Uri uri, final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return ((Boolean) com.byazt.uzz.ix.st(new ix.st<Boolean>() { // from class: com.byazt.mk.ix.3
            @Override // com.byazt.uzz.ix.st
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean ix() {
                return Boolean.valueOf(ix.this.ix(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener));
            }
        })).booleanValue();
    }

    public static DownloadController st(boolean z) {
        AdDownloadController.Builder shouldUseNewWebView = new AdDownloadController.Builder().setLinkMode(0).setIsEnableBackDialog(true).setIsEnableMultipleDownload(false).setShouldUseNewWebView(false);
        if (z) {
            shouldUseNewWebView.setDownloadMode(2);
        } else {
            shouldUseNewWebView.setDownloadMode(0);
        }
        return shouldUseNewWebView.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ix(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        DownloadController downloadController2 = downloadController;
        if (!com.byazt.lfu.st.st(uri) || sl.lg().optInt("disable_market") == 1) {
            return false;
        }
        Context context2 = context == null ? sl.getContext() : context;
        String ix2 = com.byazt.lfu.st.ix(uri);
        if (downloadModel == null) {
            return com.byazt.cvx.lg.st(context2, ix2).getType() == 5;
        }
        if (!TextUtils.isEmpty(ix2) && (downloadModel instanceof AdDownloadModel)) {
            ((AdDownloadModel) downloadModel).setPackageName(ix2);
        }
        if (downloadController2 != null) {
            downloadController2.setDownloadMode(2);
        } else if ((downloadModel instanceof AdDownloadModel) && TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            ((AdDownloadModel) downloadModel).setDownloadUrl(uri.toString());
            downloadController2 = st(true);
        } else if (downloadModel.getDownloadUrl().startsWith(BaseConstants.SCHEME_MARKET)) {
            downloadController2 = st(true);
        } else {
            downloadController2 = ix();
        }
        com.byazt.bgu.eb ebVar = new com.byazt.bgu.eb(downloadModel.getId(), downloadModel, (DownloadEventConfig) t.st(downloadEventConfig, l()), downloadController2);
        com.byazt.bgu.re.st().st(ebVar.ix);
        com.byazt.bgu.re.st().st(ebVar.st, ebVar.l);
        com.byazt.bgu.re.st().st(ebVar.st, ebVar.k);
        if (t.st(downloadModel) && com.byazt.ytr.st.l().ix("app_link_opt") == 1 && com.byazt.ht.st.st(ebVar)) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "market_url", uri.toString());
        t.st(jSONObject, "download_scene", (Object) 1);
        com.byazt.lt.st.st().ix("market_click_open", jSONObject, ebVar);
        com.byazt.bgu.mi st2 = com.byazt.cvx.lg.st(context2, ebVar, ix2);
        String st3 = t.st(st2.ix(), "open_market");
        if (st2.getType() == 5) {
            com.byazt.ht.st.st(st3, jSONObject, ebVar, true);
            return true;
        }
        if (st2.getType() != 6) {
            return true;
        }
        t.st(jSONObject, "error_code", Integer.valueOf(st2.st()));
        com.byazt.lt.st.st().ix("market_open_failed", jSONObject, ebVar);
        if (com.byazt.yyx.lg.st(downloadModel, iDownloadButtonClickListener)) {
            iDownloadButtonClickListener.handleMarketFailedComplianceDialog();
        }
        return false;
    }

    public static DownloadController ix() {
        return st(false);
    }
}
