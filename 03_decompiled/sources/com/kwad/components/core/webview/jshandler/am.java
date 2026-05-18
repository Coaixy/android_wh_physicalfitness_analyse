package com.kwad.components.core.webview.jshandler;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.igexin.assist.sdk.AssistPushConsts;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.br;
import com.opos.mobad.activity.VideoActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class am implements com.kwad.sdk.core.webview.c.a {
    private final com.kwad.sdk.core.webview.b ape;
    private int aqk = 0;
    private a aql;

    public interface a {
        void onAdShow();
    }

    public static final class b extends com.kwad.sdk.core.report.a implements com.kwad.sdk.core.b {
        private String ON;
        private String Qk;
        private int actionType;
        private AdTemplate adTemplate;
        private int aqm;

        public final int getActionType() {
            return this.actionType;
        }

        public final String oO() {
            return this.ON;
        }

        @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.actionType = jSONObject.optInt(VideoActivity.EXTRA_KEY_ACTION_TYPE);
            this.aqm = jSONObject.optInt("refreshType");
            this.Qk = jSONObject.optString(AssistPushConsts.MSG_TYPE_PAYLOAD);
            this.ON = jSONObject.optString("creativeId");
            try {
                if (jSONObject.has("adTemplate")) {
                    String string = jSONObject.getString("adTemplate");
                    if (this.adTemplate == null) {
                        this.adTemplate = new AdTemplate();
                    }
                    this.adTemplate.parseJson(new JSONObject(string));
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            }
            if (this.adTemplate == null && jSONObject.has("adCacheId")) {
                this.adTemplate = com.kwad.sdk.core.response.b.c.a(com.kwad.components.core.offline.a.f.a.a.bf(jSONObject.optInt("adCacheId")), this.ON);
            }
        }

        @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.ac.putValue(jSONObject, VideoActivity.EXTRA_KEY_ACTION_TYPE, this.actionType);
            com.kwad.sdk.utils.ac.putValue(jSONObject, AssistPushConsts.MSG_TYPE_PAYLOAD, this.Qk);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "refreshType", this.aqm);
            com.kwad.sdk.utils.ac.a(jSONObject, "adTemplate", this.adTemplate);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", this.ON);
            return jSONObject;
        }

        public final String yu() {
            return this.Qk;
        }
    }

    public am(com.kwad.sdk.core.webview.b bVar) {
        this.ape = bVar;
    }

    private AdTemplate c(@NonNull b bVar) {
        return bVar.adTemplate != null ? bVar.adTemplate : this.ape.dS(bVar.ON);
    }

    public void a(com.kwad.sdk.core.adlog.c.b bVar) {
    }

    public void b(boolean z, AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable com.kwad.sdk.core.adlog.c.b bVar) {
        com.kwad.components.core.t.b.wE().a(adTemplate, null, bVar);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "log";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }

    public final void a(a aVar) {
        this.aql = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        try {
            b bVar = new b();
            bVar.parseJson(new JSONObject(str));
            if (c(bVar) == null) {
                cVar.onError(-1, "native adTemplate is null");
            }
            a(bVar);
            cVar.b(null);
        } catch (JSONException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            cVar.onError(-1, e.getMessage());
        }
    }

    @SuppressLint({"SwitchIntDef"})
    public void a(@NonNull b bVar) {
        com.kwad.sdk.core.d.c.d("WebCardLogHandler", "handleH5Log actionType actionType" + bVar.actionType);
        if (bVar.actionType == 1) {
            com.kwad.sdk.core.adlog.c.b ea = new com.kwad.sdk.core.adlog.c.b().ea(bVar.Qk);
            a aVar = this.aql;
            if (aVar != null) {
                aVar.onAdShow();
            }
            if (bVar.adTemplate != null) {
                ea.dW(this.aqk);
                b(true, bVar.adTemplate, null, ea);
                return;
            }
            if (br.isNullString(bVar.oO())) {
                b(true, this.ape.getAdTemplate(), null, ea);
                return;
            }
            if (this.ape.Pk() != null) {
                for (AdTemplate adTemplate : this.ape.Pk()) {
                    if (br.isEquals(bVar.oO(), String.valueOf(com.kwad.sdk.core.response.b.e.eW(adTemplate)))) {
                        b(false, adTemplate, null, ea);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (bVar.actionType == 2) {
            com.kwad.sdk.widget.g gVar = this.ape.baX;
            com.kwad.sdk.core.adlog.c.b ea2 = new com.kwad.sdk.core.adlog.c.b().dW(this.aqk).ea(bVar.Qk);
            if (gVar != null) {
                ea2.f(gVar.getTouchCoords());
            }
            a(ea2);
            com.kwad.sdk.core.adlog.c.a(c(bVar), ea2, this.ape.mReportExtData);
            return;
        }
        if (bVar.actionType == 12006) {
            com.kwad.components.core.p.a.vK().f(c(bVar), bVar.aqm, this.aqk);
            return;
        }
        if (bVar.actionType == 140) {
            com.kwad.sdk.core.adlog.c.d(c(bVar), this.ape.mReportExtData, new com.kwad.sdk.core.adlog.c.b().ea(bVar.Qk));
        } else if (bVar.actionType == 141) {
            com.kwad.sdk.core.adlog.c.e(c(bVar), this.ape.mReportExtData, new com.kwad.sdk.core.adlog.c.b().ea(bVar.Qk));
        } else {
            com.kwad.sdk.core.adlog.c.a(c(bVar), bVar.actionType, this.ape.mReportExtData, bVar.Qk);
            com.kwad.components.core.webview.tachikoma.e.a.zz().bP(bVar.Qk);
        }
    }
}
