package com.byazt.bgu;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.gf.AdDownloadController;
import com.byazt.gf.AdDownloadEventConfig;
import com.byazt.gf.AdDownloadModel;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements com.byazt.js.st {
    public com.byazt.js.ix eb;
    public DownloadModel ix;
    public DownloadController k;
    public DownloadEventConfig l;
    public long st;

    public eb() {
    }

    @Override // com.byazt.js.st
    public List<String> ax() {
        return this.ix.getClickTrackUrl();
    }

    public boolean c() {
        if (x()) {
            return false;
        }
        if (!this.ix.isAd()) {
            return this.ix instanceof AdDownloadModel;
        }
        DownloadModel downloadModel = this.ix;
        return (downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(downloadModel.getLogExtra()) && (this.l instanceof AdDownloadEventConfig) && (this.k instanceof AdDownloadController);
    }

    @Override // com.byazt.js.st
    public int dm() {
        if (this.k.getDownloadMode() == 2) {
            return 2;
        }
        return this.ix.getFunnelType();
    }

    @Override // com.byazt.js.st
    public JSONObject e() {
        return this.l.getExtraJson();
    }

    @Override // com.byazt.js.st
    public String eb() {
        return this.ix.getPackageName();
    }

    @Override // com.byazt.js.st
    public Object ek() {
        return this.l.getExtraEventObject();
    }

    @Override // com.byazt.js.st
    public JSONObject f() {
        return this.ix.getDownloadSettings();
    }

    @Override // com.byazt.js.st
    public int g() {
        return this.l.getDownloadScene();
    }

    @Override // com.byazt.js.st
    public DownloadEventConfig i() {
        return this.l;
    }

    @Override // com.byazt.js.st
    public long ix() {
        return this.ix.getId();
    }

    @Override // com.byazt.js.st
    public boolean iy() {
        return this.k.enableNewActivity();
    }

    @Override // com.byazt.js.st
    public DownloadModel jf() {
        return this.ix;
    }

    @Override // com.byazt.js.st
    public String k() {
        return this.ix.getLogExtra();
    }

    @Override // com.byazt.js.st
    public boolean l() {
        return this.ix.isAd();
    }

    @Override // com.byazt.js.st
    public String lg() {
        return this.l.getRefer();
    }

    @Override // com.byazt.js.st
    public String m() {
        return this.l.getClickButtonTag();
    }

    @Override // com.byazt.js.st
    public JSONObject mi() {
        return this.ix.getExtra();
    }

    @Override // com.byazt.js.st
    public DownloadController p() {
        return this.k;
    }

    @Override // com.byazt.js.st
    public int q() {
        return 0;
    }

    @Override // com.byazt.js.st
    public String re() {
        if (this.ix.getDeepLink() != null) {
            return this.ix.getDeepLink().getOpenUrl();
        }
        return null;
    }

    @Override // com.byazt.js.st
    public long sl() {
        return this.ix.getExtraValue();
    }

    @Override // com.byazt.js.st
    public String st() {
        return this.ix.getDownloadUrl();
    }

    @Override // com.byazt.js.st
    public boolean t() {
        return this.l.isEnableV3Event();
    }

    @Override // com.byazt.js.st
    public JSONObject v() {
        return this.l.getParamsJson();
    }

    public boolean x() {
        DownloadModel downloadModel;
        if (this.st == 0 || (downloadModel = this.ix) == null || this.l == null || this.k == null) {
            return true;
        }
        return downloadModel.isAd() && this.st <= 0;
    }

    public eb(long j, @NonNull DownloadModel downloadModel, @NonNull DownloadEventConfig downloadEventConfig, @NonNull DownloadController downloadController) {
        this.st = j;
        this.ix = downloadModel;
        this.l = downloadEventConfig;
        this.k = downloadController;
    }
}
