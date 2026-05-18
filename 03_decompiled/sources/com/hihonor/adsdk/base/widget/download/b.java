package com.hihonor.adsdk.base.widget.download;

import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.download.g;
import com.hihonor.adsdk.base.download.p;
import com.hihonor.adsdk.common.f.b0;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b implements p {
    private static final String hnadsb = "HnDownloadButtonStateChangeListener";
    WeakReference<HnDownloadButton> hnadsa;

    public b(HnDownloadButton hnDownloadButton) {
        this.hnadsa = new WeakReference<>(hnDownloadButton);
    }

    @Nullable
    private HnDownloadButton hnadsa() {
        WeakReference<HnDownloadButton> weakReference = this.hnadsa;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadsb(int i, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "StateChangeCallback onStartDownloadFail: " + i + ", " + str, new Object[0]);
        b0.hnadsb(R.string.ads_download_fail);
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadsc(int i, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onPauseFail: " + i + ", " + str, new Object[0]);
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadsd(int i, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onGetAppStatusFail: " + i + ", " + str, new Object[0]);
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadse(int i, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onCancelFail: " + i + ", " + str, new Object[0]);
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadsa(int i, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "StateChangeCallback onStartInstallFail: " + i + ", " + str, new Object[0]);
        b0.hnadsb(R.string.ads_install_fail);
    }

    @Override // com.hihonor.adsdk.base.download.p
    public void hnadsa(g gVar) {
        if (gVar == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onStatusChange: adDIInfo is null", new Object[0]);
            return;
        }
        HnDownloadButton hnadsa = hnadsa();
        if (hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "onStatusChange: downloadButton is null", new Object[0]);
            return;
        }
        int e = gVar.e();
        int k = gVar.k();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "adDIInfo status: %s, progress: %s, AppPackage: %s", Integer.valueOf(k), Integer.valueOf(e), gVar.hnadsd());
        if (k != -1) {
            if (k != 2100) {
                switch (k) {
                    case 2003:
                        hnadsa.onStartOrContinueDownLoad();
                        break;
                    case 2004:
                        hnadsa.onDownloading(e);
                        break;
                    case 2005:
                        hnadsa.onDownloadSuccess();
                        hnadsa.onInstalling();
                        break;
                    case 2006:
                        hnadsa.onDownloadFail(gVar);
                        break;
                    case 2007:
                        hnadsa.onDownloadPaused(e);
                        break;
                    case 2008:
                        break;
                    case 2009:
                        hnadsa.onDownloadWait(e);
                        break;
                    default:
                        switch (k) {
                            case 2011:
                                hnadsa.onInstalling();
                                break;
                            case 2013:
                                hnadsa.onInstallFail();
                                break;
                        }
                }
                return;
            }
            hnadsa.onInstallSuccess();
            return;
        }
        hnadsa.onStatusNone();
    }
}
