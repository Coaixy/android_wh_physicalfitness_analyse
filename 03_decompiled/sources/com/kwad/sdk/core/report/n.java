package com.kwad.sdk.core.report;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.PageInfo;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class n extends e {
    public String Oa;
    public String Ob;
    public long Od;
    public String Qk;
    public long aRb;
    public long aUE;
    public JSONObject aUF;
    public JSONObject aUG;
    public long aUH;
    public long aUI;
    public long aUJ;
    public long aUK;
    public long aUL;
    public long aUN;
    public URLPackage aUO;
    public String aUP;
    public JSONArray aUQ;
    public JSONArray aUR;
    public a aUS;
    public int aUT;
    public int aUU;
    public int aUV;
    public int aUW;
    public String aUX;
    public int aUY;
    public int aUZ;
    public String aVA;
    public String aVB;
    public String aVC;
    public String aVD;
    public String aVF;
    public String aVG;
    public int aVH;
    public long aVK;
    public long aVL;
    public String aVM;
    public String aVa;
    public JSONObject aVb;
    public JSONArray aVc;
    public int aVd;
    public int aVe;
    public int aVf;
    public JSONArray aVh;
    public boolean aVi;
    public String aVj;
    public long aVm;
    public int aVn;
    public String aVo;
    public long aVp;
    public long aVq;
    public long aVr;
    public long aVs;
    public String aVt;
    public int aVu;
    public JSONArray aVv;
    public long aVw;
    public long aVx;
    public JSONArray aVy;
    public String aVz;
    public long actionType;
    public transient SceneImpl adScene;
    public String aiK;
    public long aiR;
    public long aiS;
    public long aiT;
    public long aoQ;
    public int aqm;
    public long authorId;
    public long blockDuration;
    public long clickTime;
    public int contentSourceType;
    public long creativeId;
    public long downloadDuration;
    public String entryPageSource;
    public int errorCode;
    public String errorMsg;
    public long llsid;

    @Nullable
    public transient AdTemplate mAdTemplate;
    public int pageType;
    public long photoId;
    public long posId;
    public long position;
    public String sdkApiVersion;
    public int sdkType;
    public String sessionId;
    public long timestamp;
    public String trace;
    public URLPackage urlPackage;
    public int adStyle = -1;
    public int contentType = 0;
    public int realShowType = 0;
    public long aUM = -1;
    public int aLN = 0;
    public long aVg = 0;
    public int aVk = 0;
    public int aVl = -1;
    public int aVE = 0;
    public int aVI = BuildConfig.VERSION_CODE;
    public String sdkVersion = BuildConfig.VERSION_NAME;
    public String aVJ = BuildConfig.VERSION_NAME;

    @KsJson
    public static final class a extends com.kwad.sdk.core.response.a.a {
        public int aVN;
        public int aVO;

        public static a MX() {
            a aVar = new a();
            aVar.aVN = b.aVN;
            aVar.aVO = b.aVO;
            return aVar;
        }
    }

    public static class b {
        public static int aVN;
        public static int aVO;
    }

    public n(long j) {
        this.sdkApiVersion = ServiceProvider.get(com.kwad.sdk.service.a.f.class) == null ? "" : ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion();
        this.sdkType = 1;
        this.aVM = "";
        this.actionType = j;
    }

    private void cE(@Nullable AdTemplate adTemplate) {
        SceneImpl sceneImpl;
        try {
            this.aUU = 3;
            s sVar = (s) ServiceProvider.get(s.class);
            if (sVar != null) {
                this.aVk = sVar.Ae();
            }
            this.actionId = UUID.randomUUID().toString();
            this.timestamp = System.currentTimeMillis();
            this.sessionId = t.Nc();
            try {
                this.Od = t.Nd();
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            }
            this.aUE = t.Ne();
            SceneImpl sceneImpl2 = this.adScene;
            if (sceneImpl2 != null) {
                this.posId = sceneImpl2.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
                this.adStyle = this.adScene.getAdStyle();
            } else if (adTemplate != null && (sceneImpl = adTemplate.mAdScene) != null) {
                this.adScene = sceneImpl;
                this.posId = sceneImpl.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
                this.adStyle = this.adScene.getAdStyle();
            }
            if (adTemplate != null) {
                this.position = adTemplate.getShowPosition() + 1;
                this.aUH = adTemplate.getServerPosition() + 1;
                this.llsid = com.kwad.sdk.core.response.b.e.eJ(adTemplate);
                String eK = com.kwad.sdk.core.response.b.e.eK(adTemplate);
                if (!TextUtils.isEmpty(eK)) {
                    try {
                        this.aUF = new JSONObject(eK);
                    } catch (Exception e2) {
                        com.kwad.sdk.core.d.c.printStackTraceOnly(e2);
                    }
                }
                String eL = com.kwad.sdk.core.response.b.e.eL(adTemplate);
                if (!TextUtils.isEmpty(eL)) {
                    try {
                        this.aUG = new JSONObject(eL);
                    } catch (Exception e3) {
                        com.kwad.sdk.core.d.c.printStackTraceOnly(e3);
                    }
                }
                this.posId = com.kwad.sdk.core.response.b.e.eF(adTemplate);
                this.contentType = com.kwad.sdk.core.response.b.e.eI(adTemplate);
                this.realShowType = adTemplate.realShowType;
                this.photoId = com.kwad.sdk.core.response.b.e.eS(adTemplate);
                if (this.realShowType == 2) {
                    AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
                    this.creativeId = eM.adBaseInfo.creativeId;
                    this.aUI = com.kwad.sdk.core.response.b.a.N(eM) * 1000;
                    this.authorId = eM.advertiserInfo.userId;
                }
                this.aUT = adTemplate.mMediaPlayerType;
                this.aUV = adTemplate.mIsLeftSlipStatus;
                this.aUW = adTemplate.mPhotoResponseType;
                PageInfo pageInfo = adTemplate.mPageInfo;
                if (pageInfo != null) {
                    this.pageType = pageInfo.pageType;
                }
                this.contentSourceType = com.kwad.sdk.core.response.b.e.eT(adTemplate);
            }
            this.aUS = a.MX();
            if (this.adScene == null && adTemplate != null) {
                this.adScene = adTemplate.mAdScene;
            }
            SceneImpl sceneImpl3 = this.adScene;
            if (sceneImpl3 != null) {
                this.posId = sceneImpl3.getPosId();
                this.urlPackage = this.adScene.getUrlPackage();
            }
        } catch (Exception e4) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e4);
        }
    }

    public final n MV() {
        cE(this.mAdTemplate);
        return this;
    }

    public final void MW() {
        com.kwad.sdk.service.a.j jVar = (com.kwad.sdk.service.a.j) ServiceProvider.get(com.kwad.sdk.service.a.j.class);
        this.aVd = jVar.wf() ? 1 : 0;
        this.aVe = jVar.wg();
        this.aVf = jVar.wh();
    }

    @Override // com.kwad.sdk.core.report.e, com.kwad.sdk.core.response.a.a
    public void afterParseJson(@Nullable JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.aUU = 3;
        this.adStyle = jSONObject.optInt("adStyle", -1);
        this.aUZ = jSONObject.optInt("num");
        this.aUY = jSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        this.aVg = jSONObject.optLong("timeSpend");
        this.aVw = jSONObject.optLong("loadingDuration");
        this.aVx = jSONObject.optLong("loadingDurationLimt");
        this.aVl = jSONObject.optInt("playerTypeInfo", -1);
        if (jSONObject.has("actionId")) {
            this.actionId = jSONObject.optString("actionId");
        }
    }

    @Override // com.kwad.sdk.core.report.e, com.kwad.sdk.core.response.a.a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        ac.putValue(jSONObject, "actionId", this.actionId);
        int i = this.adStyle;
        if (i > 0) {
            ac.putValue(jSONObject, "adStyle", i);
        }
        int i2 = this.aUZ;
        if (i2 > 0) {
            ac.putValue(jSONObject, "num", i2);
        }
        int i3 = this.aUY;
        if (i3 != 0) {
            ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.STATE_LABEL, i3);
        }
        long j = this.aVg;
        if (j > 0) {
            ac.putValue(jSONObject, "timeSpend", j);
        }
        long j2 = this.aVw;
        if (j2 > 0) {
            ac.putValue(jSONObject, "loadingDuration", j2);
        }
        long j3 = this.aVx;
        if (j3 > 0) {
            ac.putValue(jSONObject, "loadingDurationLimt", j3);
        }
        ac.putValue(jSONObject, "playerTypeInfo", this.aVl);
    }

    @Override // com.kwad.sdk.core.response.a.a
    @NonNull
    public String toString() {
        if (TextUtils.isEmpty(this.aVM)) {
            return super.toString();
        }
        return "ReportAction{actionJSONString=" + this.aVM + '}';
    }

    public n(long j, @Nullable AdTemplate adTemplate) {
        this.sdkApiVersion = ServiceProvider.get(com.kwad.sdk.service.a.f.class) == null ? "" : ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion();
        this.sdkType = 1;
        this.aVM = "";
        this.actionType = j;
        this.mAdTemplate = adTemplate;
    }

    public n(long j, @Nullable AdTemplate adTemplate, String str) {
        this.sdkApiVersion = ServiceProvider.get(com.kwad.sdk.service.a.f.class) == null ? "" : ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion();
        this.sdkType = 1;
        this.aVM = "";
        this.actionType = j;
        this.mAdTemplate = adTemplate;
        this.Qk = str;
    }

    public n(String str, String str2, boolean z) {
        String apiVersion;
        if (ServiceProvider.get(com.kwad.sdk.service.a.f.class) != null) {
            apiVersion = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion();
        } else {
            apiVersion = "";
        }
        this.sdkApiVersion = apiVersion;
        this.sdkType = 1;
        this.actionId = str;
        this.aVM = str2;
    }
}
