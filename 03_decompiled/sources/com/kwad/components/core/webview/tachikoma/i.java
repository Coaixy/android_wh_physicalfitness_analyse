package com.kwad.components.core.webview.tachikoma;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.t.k;
import com.kwad.components.core.video.m;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.aa;
import com.kwad.components.core.webview.jshandler.ab;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.ar;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.aw;
import com.kwad.components.core.webview.jshandler.ay;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.bd;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.b.s;
import com.kwad.components.core.webview.tachikoma.b.t;
import com.kwad.components.core.webview.tachikoma.b.v;
import com.kwad.components.core.webview.tachikoma.b.x;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.z;
import com.kwad.components.core.webview.tachikoma.d.e;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.OfflineHostProvider;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.tk.ITkOfflineCompo;
import com.kwad.components.offline.api.tk.TKDownloadListener;
import com.kwad.components.offline.api.tk.TkLoggerReporter;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.components.offline.api.tk.model.report.TKPerformMsg;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.l;
import com.kwad.sdk.components.n;
import com.kwad.sdk.components.o;
import com.kwad.sdk.components.q;
import com.kwad.sdk.components.r;
import com.kwad.sdk.components.s;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.export.proxy.AdHttpBodyBuilder;
import com.kwad.sdk.export.proxy.AdHttpFormDataBuilder;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.y;
import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import com.obs.services.internal.utils.Mimetypes;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i implements com.kwad.components.core.e.e.f, com.kwad.components.core.innerEc.a.g, q, com.kwad.sdk.core.view.c, com.kwad.sdk.core.webview.d.a.a {
    private static Map<Integer, WeakReference<com.kwad.components.core.webview.tachikoma.d.e>> asl = new HashMap();
    private final z An;
    protected long BK;
    private long JD;
    private StyleTemplate aki;
    private long alf;
    private long alg;
    private aw anW;
    private com.kwad.sdk.core.download.d anX;

    @Nullable
    private WeakReference<Activity> arR;
    private com.kwad.components.core.webview.tachikoma.d.e arS;
    protected j arT;
    private com.kwad.sdk.core.webview.c.g arU;
    private com.kwad.components.core.offline.a.f.c arV;
    private Future<?> arW;
    private t arX;
    private p arY;
    private ay arZ;
    private com.kwad.components.core.webview.tachikoma.a.e asA;
    private KsAdWebView.b asB;
    private a asC;
    private r asD;
    private com.kwad.sdk.components.k asE;
    private final Runnable asF;
    private final Runnable asG;
    private bc asa;
    private com.kwad.sdk.core.view.e asb;
    private TextView asc;
    private boolean asd;
    private boolean ase;
    private boolean asf;
    private boolean asg;
    private boolean ash;
    private int asi;
    private long asj;
    private Map<String, Object> ask;
    private int asm;
    private int asn;
    private boolean aso;
    private String asp;
    private String asq;
    private boolean asr;
    protected com.kwad.sdk.core.webview.e ass;
    private o ast;
    private int asu;
    private long asv;
    private long asw;
    private long asx;
    private long asy;
    private long asz;
    private az eZ;
    private final m jL;

    @NonNull
    private AdResultData mAdResultData;
    protected final Context mContext;

    public interface a {
        void onFailed();

        void onSuccess();
    }

    public i(Context context) {
        this(context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bI(String str) {
        c(TKRenderFailReason.TK_FILE_LOAD_ERROR);
        bK(str);
    }

    private static StyleTemplate bJ(String str) {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return null;
    }

    private void bK(String str) {
        f(this.arT.getTkTemplateId(), str);
        StyleTemplate yY = yY();
        if (yY == null) {
            return;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asi).setRenderState(4).setErrorReason(str).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(yY.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bL(String str) {
        com.kwad.sdk.core.d.c.d("TKLoadController", "logTkRenderFail : " + str + ", templateId = " + this.arT.getTkTemplateId());
        g(this.arT.getTkTemplateId(), str);
        if (!this.asf || this.asg) {
            return;
        }
        this.asg = true;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asi).setRenderState(2).setErrorReason(str).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(this.aki.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.kwad.sdk.components.j bf(final AdTemplate adTemplate) {
        final com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(adTemplate);
        dVar.qe();
        return new com.kwad.sdk.components.j() { // from class: com.kwad.components.core.webview.tachikoma.i.6
            @Override // com.kwad.sdk.components.j
            public final void a(final com.kwad.sdk.components.i iVar) {
                dVar.b(new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.webview.tachikoma.i.6.1
                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadFailed() {
                        iVar.onDownloadFailed();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadFinished() {
                        iVar.onDownloadFinished();
                    }

                    @Override // com.kwad.sdk.core.download.a.a, com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadStarted() {
                        iVar.onDownloadStarted();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onIdle() {
                        iVar.onIdle();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onInstalled() {
                        iVar.onInstalled();
                    }

                    @Override // com.kwad.sdk.core.download.a.a
                    public final void onPaused(int i) {
                        long j;
                        long j2;
                        AdTemplate adTemplate2 = i.this.ass.getAdTemplate();
                        if (adTemplate2 != null) {
                            j = com.kwad.sdk.core.response.b.e.eM(adTemplate2).totalBytes;
                            j2 = com.kwad.sdk.core.response.b.e.eM(adTemplate2).soFarBytes;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        iVar.onPaused(i, j, j2);
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onProgressUpdate(int i) {
                        long j;
                        long j2;
                        AdTemplate adTemplate2 = i.this.ass.getAdTemplate();
                        if (adTemplate2 != null) {
                            j = com.kwad.sdk.core.response.b.e.eM(adTemplate2).totalBytes;
                            j2 = com.kwad.sdk.core.response.b.e.eM(adTemplate2).soFarBytes;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        iVar.onProgressUpdate(i, j, j2);
                    }
                });
            }

            @Override // com.kwad.sdk.components.j
            public final void cancelDownload() {
                com.kwad.sdk.core.download.a.eu(com.kwad.sdk.core.response.b.e.eP(adTemplate));
            }

            @Override // com.kwad.sdk.components.j
            public final void installApp() {
                dVar.qj();
            }

            @Override // com.kwad.sdk.components.j
            public final void openApp() {
                dVar.qh();
            }

            @Override // com.kwad.sdk.components.j
            public final void pauseDownload() {
                dVar.ql();
            }

            @Override // com.kwad.sdk.components.j
            public final void resumeDownload() {
                dVar.qm();
            }

            @Override // com.kwad.sdk.components.j
            public final void setCustomReportParam(String str) {
                try {
                    dVar.e(new JSONObject(str));
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }

            @Override // com.kwad.sdk.components.j
            public final void startDownload() {
                dVar.qk();
            }

            @Override // com.kwad.sdk.components.j
            public final void stopDownload() {
                dVar.ql();
            }
        };
    }

    private static boolean isLocalDebugEnable() {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity yM() {
        WeakReference<Activity> weakReference = this.arR;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.arR.get();
    }

    private void yN() {
        StyleTemplate yY = yY();
        if (yY == null) {
            bI("no template");
            return;
        }
        int b = b(yY);
        this.asu = b;
        try {
            t a2 = com.kwad.components.core.t.k.a(Integer.valueOf(b));
            if (a2 != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.asj = elapsedRealtime;
                this.asy = elapsedRealtime;
                a(a2);
                return;
            }
            if (com.kwad.components.core.webview.tachikoma.e.b.zD().cc(this.asu)) {
                yW();
            } else {
                this.asv = SystemClock.elapsedRealtime();
                com.kwad.components.core.webview.tachikoma.e.b.zD().a(this.asu, new com.kwad.components.core.webview.tachikoma.f.f() { // from class: com.kwad.components.core.webview.tachikoma.i.12
                    @Override // com.kwad.components.core.webview.tachikoma.f.f
                    public final void zn() {
                        i.this.d(TKRenderFailReason.RENDER_ERROR);
                        i.this.bL(TKPerformMsg.ERROR_REASON.KSAD_TK_RENDER_FAIL);
                    }

                    @Override // com.kwad.components.core.webview.tachikoma.f.f
                    public final void zo() {
                        k.a b2 = com.kwad.components.core.t.k.b(Integer.valueOf(i.this.asu));
                        t wQ = b2.wQ();
                        i.this.alf = b2.wM();
                        i.this.alg = b2.wO();
                        i.this.JD = b2.wN();
                        i.this.asw = b2.wP();
                        i.this.asj = SystemClock.elapsedRealtime();
                        i iVar = i.this;
                        iVar.asy = iVar.asj;
                        i.this.yO();
                        i.this.a(wQ);
                    }
                });
            }
        } catch (Exception e) {
            c(TKRenderFailReason.RENDER_ERROR);
            bL(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yO() {
        long j = this.asv;
        long j2 = this.asw;
        if (j >= j2) {
            this.alf = 0L;
            this.alg = 0L;
            this.JD = 0L;
            this.asx = 0L;
            return;
        }
        long j3 = this.alg;
        long j4 = this.alf;
        if (j >= j3 + j4) {
            this.alf = 0L;
            this.alg = 0L;
            this.JD = 0L;
            this.asx = j2 - j;
            this.asj = j2;
            return;
        }
        if (j3 >= j && j >= this.JD) {
            this.JD = j;
        } else if (j3 + j4 > j) {
            this.alf = (j3 + j4) - this.JD;
            this.alg = 0L;
            this.JD = 0L;
        }
    }

    private static String yP() {
        ai.a aVar = new ai.a();
        aVar.screenOrientation = !as.isOrientationPortrait() ? 1 : 0;
        return aVar.toJson().toString();
    }

    private String yQ() {
        ae.a aVar = new ae.a();
        j jVar = this.arT;
        if (jVar != null) {
            jVar.a(aVar);
        } else {
            aVar.width = this.ass.ads.getWidth();
            aVar.height = this.ass.ads.getHeight();
        }
        return aVar.toJson().toString();
    }

    private void yR() {
        yZ();
        this.arT.aB();
        yS();
        a("setCloseAction", (String) null, new com.kwad.components.core.webview.tachikoma.a.b() { // from class: com.kwad.components.core.webview.tachikoma.i.23
            @Override // com.kwad.components.core.webview.tachikoma.a.b
            public final void c(WebCloseStatus webCloseStatus) {
                j jVar = i.this.arT;
                if (jVar != null) {
                    jVar.a(webCloseStatus);
                }
            }
        });
        a("setAdOutClickCallback", (String) null, new com.kwad.components.core.webview.tachikoma.a.c() { // from class: com.kwad.components.core.webview.tachikoma.i.34
            @Override // com.kwad.components.core.webview.tachikoma.a.c
            public final void b(a.C0741a c0741a) {
                j jVar = i.this.arT;
                if (jVar != null) {
                    jVar.a(c0741a);
                }
            }
        });
        a("setUpdatePositionCallback", (String) null, new com.kwad.components.core.webview.tachikoma.a.f() { // from class: com.kwad.components.core.webview.tachikoma.i.43
            @Override // com.kwad.components.core.webview.tachikoma.a.f
            public final void a(al.a aVar) {
                i.this.b(aVar);
            }
        });
        a("setCancelDownloadCallback", (String) null, new com.kwad.components.core.webview.tachikoma.a.d() { // from class: com.kwad.components.core.webview.tachikoma.i.44
            @Override // com.kwad.components.core.webview.tachikoma.a.d
            public final AdTemplate zp() {
                return i.this.za();
            }
        });
    }

    private void yS() {
        com.kwad.components.core.e.d.d dVar = za() != null ? new com.kwad.components.core.e.d.d(za()) : null;
        this.asA = new com.kwad.components.core.webview.tachikoma.a.e(dVar, this.ass, this.ast);
        a("setClickAction", (String) null, new com.kwad.components.core.webview.tachikoma.a.a(yL(), dVar, this, true));
    }

    private boolean yT() {
        try {
            boolean z = (this.asq.equals("tk_feed_tk_card") && com.kwad.sdk.core.config.e.KD()) || this.asq.equals("tk_draw_card");
            this.asr = z;
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    private void yV() {
        this.asf = false;
        this.asg = false;
        this.asd = false;
        this.ase = false;
        this.ash = false;
        this.JD = 0L;
        this.alg = 0L;
        this.alf = 0L;
        this.asj = 0L;
    }

    private void yW() {
        if (isLocalDebugEnable()) {
            this.asm = 2000;
            this.asn = 3000;
        }
        by.runOnUiThreadDelay(this.asF, this.asm);
        int i = this.asn;
        if (i > 0) {
            by.runOnUiThreadDelay(this.asG, i);
        }
        this.arW = GlobalThreadPools.NT().submit(new bi() { // from class: com.kwad.components.core.webview.tachikoma.i.45
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                i.this.JD = SystemClock.elapsedRealtime();
                com.kwad.sdk.core.d.c.d("TKLoadController", "开始读取模板 id: " + i.this.arT.getTkTemplateId());
                i.this.a(new TKDownloadListener() { // from class: com.kwad.components.core.webview.tachikoma.i.45.1
                    @Override // com.kwad.components.offline.api.tk.TKDownloadListener
                    public final void onFailed(String str) {
                        i.this.bI(str);
                    }

                    @Override // com.kwad.components.offline.api.tk.TKDownloadListener
                    public final void onSuccess(@NonNull StyleTemplate styleTemplate) {
                        i.this.c(styleTemplate);
                    }
                });
            }
        });
    }

    private static boolean yX() {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return false;
    }

    private StyleTemplate yY() {
        AdMatrixInfo.MatrixTemplate s;
        String tkTemplateId = this.arT.getTkTemplateId();
        StyleTemplate styleTemplate = this.aki;
        if (styleTemplate != null) {
            tkTemplateId = styleTemplate.templateId;
        }
        StyleTemplate bJ = bJ(tkTemplateId);
        if (bJ != null) {
            return bJ;
        }
        if (!isLocalDebugEnable()) {
            StyleTemplate styleTemplate2 = this.aki;
            if (styleTemplate2 != null) {
                return styleTemplate2;
            }
            AdTemplate za = za();
            if (za == null || (s = com.kwad.sdk.core.response.b.b.s(za, this.arT.getTkTemplateId())) == null) {
                return null;
            }
            com.kwad.components.core.offline.a.f.c cVar = this.arV;
            if (cVar != null) {
                return cVar.checkStyleTemplateById(this.mContext, s.templateId, s.templateMd5, s.templateUrl, (int) s.templateVersionCode);
            }
            StyleTemplate styleTemplate3 = new StyleTemplate();
            styleTemplate3.templateId = s.templateId;
            styleTemplate3.templateMd5 = s.templateMd5;
            styleTemplate3.templateUrl = s.templateUrl;
            styleTemplate3.templateVersionCode = (int) s.templateVersionCode;
            styleTemplate3.tkSouce = 0;
            return styleTemplate3;
        }
        StyleTemplate styleTemplate4 = new StyleTemplate();
        styleTemplate4.templateId = tkTemplateId;
        styleTemplate4.templateVersion = "1.0.4";
        styleTemplate4.templateVersionCode = 104;
        if (yX()) {
            styleTemplate4.templateUrl = "http://" + OfflineHostProvider.getApi().env().localIpAddress() + ":24680/" + tkTemplateId + ".104.coverage.zip";
        } else {
            styleTemplate4.templateUrl = "http://" + OfflineHostProvider.getApi().env().localIpAddress() + ":24680/" + tkTemplateId + ".104.zip";
        }
        return styleTemplate4;
    }

    private void yZ() {
        this.ass.a(!as.VD() ? 1 : 0, this.arT.getTouchCoordsView(), this.arT.getTKContainer(), this.arT.getTkTemplateId());
    }

    private int zb() {
        String tkTemplateId = this.arT.getTkTemplateId();
        int i = yY() != null ? yY().templateVersionCode : 0;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tkTemplateId);
        stringBuffer.append("#");
        stringBuffer.append(i);
        return com.kwad.sdk.core.config.e.cP(stringBuffer.toString());
    }

    private void zc() {
        StyleTemplate yY = yY();
        if (yY == null) {
            return;
        }
        this.asi = yY.tkSouce;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asi).setRenderState(-1).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(yY.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    private void zd() {
        if (this.asf) {
            return;
        }
        this.asf = true;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asi).setRenderState(0).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(this.aki.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    private void ze() {
        StringBuilder sb = new StringBuilder("logTkRenderSuccess, templateId = ");
        sb.append(this.arT.getTkTemplateId());
        sb.append(":");
        StyleTemplate styleTemplate = this.aki;
        sb.append(styleTemplate != null ? styleTemplate.templateVersionCode : 0);
        com.kwad.sdk.core.d.c.d("TKLoadController", sb.toString());
        if (!this.asf || this.asg) {
            return;
        }
        this.asg = true;
        long elapsedRealtime = this.asj > 0 ? SystemClock.elapsedRealtime() - this.asj : 0L;
        com.kwad.sdk.core.d.c.d("TKLoadController", "render time, templateId = " + this.arT.getTkTemplateId() + " init:" + this.alf + " load:" + (this.alg - this.JD) + " render:" + elapsedRealtime);
        if (this.asr) {
            this.asz = SystemClock.elapsedRealtime() - this.asy;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asi).setRenderState(1).setRenderTime(elapsedRealtime).setTemplateId(this.arT.getTkTemplateId()).setLoadTime(this.alg - this.JD).setInitTime(this.alf).setRegisterEndTime(this.asx).setGetViewEndTime(this.asz).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(this.aki.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    private int zf() {
        return this.asr ? 1 : 0;
    }

    private long zg() {
        if (zf() == 1) {
            return com.kwad.sdk.core.config.e.KE().longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        com.kwad.sdk.core.d.c.d("TKLoadController", "logTkRenderFail : timeout, templateId = " + this.arT.getTkTemplateId());
        StyleTemplate yY = yY();
        if (yY == null) {
            return;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asi).setRenderState(3).setErrorReason("timeout").setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(yY.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    private Map<String, Object> zi() {
        if (this.ask == null) {
            HashMap hashMap = new HashMap();
            this.ask = hashMap;
            hashMap.put("TKVersion", "6.2.2");
            this.ask.put("SDKVersion", BuildConfig.VERSION_NAME);
            this.ask.put("sdkType", 1);
        }
        return this.ask;
    }

    private void zj() {
        if (this.arV == null || this.arX == null) {
            return;
        }
        File file = new File(new File(this.arV.getJsBaseDir(this.mContext, this.arT.getTkTemplateId())), "kcov.json");
        if (file.exists()) {
            try {
                String Y = y.Y(file);
                if (TextUtils.isEmpty(Y)) {
                    return;
                }
                com.kwad.sdk.core.d.c.d("TKLoadController", "kcov.json:" + Y);
                JSONObject jSONObject = new JSONObject(Y);
                final String string = jSONObject.getString("gitHeadCommit");
                final String string2 = jSONObject.getString("coverageApi");
                final String string3 = jSONObject.getString("coverageTaskId");
                final String string4 = jSONObject.getString("currentBranch");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                    StringBuilder sb = new StringBuilder("尝试获取覆盖率统计... ");
                    sb.append(this.aki);
                    com.kwad.sdk.core.d.c.d("TKLoadController", sb.toString() != null ? this.aki.templateId : "");
                    Object execute = this.arX.execute("JSON.stringify(this.__coverage__)");
                    if (execute instanceof String) {
                        final String str = (String) execute;
                        com.kwad.sdk.utils.i.execute(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.41
                            @Override // java.lang.Runnable
                            public final void run() {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("coverage_task_id", Integer.valueOf(string3));
                                    jSONObject2.put(com.umeng.analytics.pro.aw.m, "");
                                    jSONObject2.put("timestamp", System.currentTimeMillis() / 1000);
                                    jSONObject2.put("branch_name", string4);
                                    jSONObject2.put("version", BuildConfig.VERSION_NAME);
                                    jSONObject2.put("tk_version", String.valueOf(i.this.aki.templateVersionCode));
                                    jSONObject2.put("tk_template_ids", i.this.aki.templateId);
                                } catch (JSONException e) {
                                    com.kwad.sdk.core.d.c.printStackTrace(e);
                                }
                                com.kwad.sdk.core.network.c doPost = com.kwad.sdk.g.EF().doPost(string2 + "/analysis/add/pkg/info", (Map<String, String>) null, jSONObject2);
                                if (doPost.LZ()) {
                                    com.kwad.sdk.core.d.c.d("TKLoadController", "上传TK覆盖率pkg完成:" + doPost.aSk);
                                } else {
                                    com.kwad.sdk.core.d.c.d("TKLoadController", "上传覆盖率pkg失败");
                                }
                                com.kwad.sdk.core.network.c doPost2 = com.kwad.sdk.g.EF().doPost(string2 + "/attachment/ec", (Map<String, String>) null, new AdHttpBodyBuilder() { // from class: com.kwad.components.core.webview.tachikoma.i.41.1
                                    @Override // com.kwad.sdk.export.proxy.AdHttpBodyBuilder
                                    public final void buildFormData(AdHttpFormDataBuilder adHttpFormDataBuilder) {
                                        adHttpFormDataBuilder.addFormDataPart(SerializeConstants.TASK_ID, string3);
                                        adHttpFormDataBuilder.addFormDataPart("os_build_model", Build.MODEL);
                                        adHttpFormDataBuilder.addFormDataPart("os_build_serial", "unknown");
                                        adHttpFormDataBuilder.addFormDataPart("os_build_brand", Build.BRAND);
                                        adHttpFormDataBuilder.addFormDataPart("app_version", BuildConfig.VERSION_NAME);
                                        adHttpFormDataBuilder.addFormDataPart("git_head_commit", string);
                                        adHttpFormDataBuilder.addFormDataPart("execute_type", "manual_qa");
                                        adHttpFormDataBuilder.addFormDataPart("uid", "");
                                        adHttpFormDataBuilder.addFormDataPart("did", bf.getDeviceId());
                                        adHttpFormDataBuilder.addFormDataPart("execute_user", "");
                                        adHttpFormDataBuilder.addFormDataPart("url_type", "transform");
                                        try {
                                            adHttpFormDataBuilder.addFormDataPart("file", UUID.randomUUID().toString() + ".json", Mimetypes.MIMETYPE_OCTET_STREAM, str.getBytes("UTF-8"));
                                        } catch (UnsupportedEncodingException e2) {
                                            com.kwad.sdk.core.d.c.printStackTrace(e2);
                                        }
                                    }
                                });
                                if (!doPost2.LZ()) {
                                    com.kwad.sdk.core.d.c.d("TKLoadController", "上传TK覆盖率失败");
                                    return;
                                }
                                com.kwad.sdk.core.d.c.d("TKLoadController", "上传TK覆盖率完成:" + doPost2.aSk);
                            }
                        });
                        return;
                    }
                    return;
                }
                com.kwad.sdk.core.d.c.d("TKLoadController", "kcov.json数据不合法，缺少关键字段gitHeadCommit | coverageApi | coverageTaskId | currentBranch");
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    public void a(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.e.d.d dVar, t tVar, ViewGroup viewGroup) {
    }

    @Override // com.kwad.sdk.components.q
    public final void callJS(String str) {
        t tVar = this.arX;
        if (tVar != null) {
            tVar.a(str, null, null);
        }
    }

    @Override // com.kwad.components.core.e.e.f
    public void dismiss() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yA();
        }
    }

    public void dj() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yB();
        }
    }

    public void dk() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yA();
        }
    }

    public void f(String str, String str2) {
    }

    public void g(String str, String str2) {
    }

    public final String getTkTemplateId() {
        j jVar = this.arT;
        if (jVar == null) {
            return null;
        }
        return jVar.getTkTemplateId();
    }

    public void kQ() {
        if (this.arR != null) {
            this.arR = null;
        }
        com.kwad.sdk.core.view.e eVar = this.asb;
        if (eVar != null) {
            eVar.getWindowFocusChangeHelper().b(this);
            this.asb = null;
        }
        Future<?> future = this.arW;
        if (future != null) {
            future.cancel(true);
        }
        by.c(this.asF);
        by.c(this.asG);
        com.kwad.components.core.e.e.g.qw().b(this);
        com.kwad.components.core.innerEc.a.h.rj().b(this);
        if (this.anX != null) {
            com.kwad.sdk.core.download.b.Lt().a(this.anX);
        }
        com.kwad.components.core.webview.tachikoma.d.e eVar2 = this.arS;
        if (eVar2 != null) {
            eVar2.dismiss();
        }
        if (com.kwad.components.core.a.oF.booleanValue()) {
            zj();
        }
        com.kwad.components.core.offline.a.f.c cVar = this.arV;
        if (cVar != null) {
            cVar.onDestroy();
        }
        final t tVar = this.arX;
        if (tVar != null) {
            this.arX = null;
            if (this.asr) {
                com.kwad.components.core.t.k.c(Integer.valueOf(this.asu));
            } else {
                by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.40
                    @Override // java.lang.Runnable
                    public final void run() {
                        t tVar2 = tVar;
                        if (tVar2 != null) {
                            tVar2.onDestroy();
                        }
                    }
                });
            }
        }
    }

    public boolean pl() {
        return false;
    }

    @Override // com.kwad.components.core.e.e.f
    public void show() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yB();
        }
    }

    public final com.kwad.sdk.core.webview.b yL() {
        return this.ass;
    }

    public final boolean yU() {
        return this.asr;
    }

    public final AdTemplate za() {
        return this.ass.getAdTemplate();
    }

    public final o zk() {
        return this.ast;
    }

    public final void zl() {
        com.kwad.sdk.core.d.c.d("TKLoadController", "judgeTKRenderResult tkHasTimeout： " + this.ase);
        if (this.ase) {
            com.kwad.sdk.core.d.c.d("TKLoadController", "judgeTKRenderResult: " + this.arT.getTkTemplateId());
            c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            return;
        }
        by.c(this.asG);
        ze();
        if (this.arT != null) {
            by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.42
                @Override // java.lang.Runnable
                public final void run() {
                    i.this.arT.az();
                }
            });
            com.kwad.components.core.webview.tachikoma.e.c.zF().c(this.arT.getTkTemplateId(), this.alg - this.JD, this.alf, this.asj > 0 ? SystemClock.elapsedRealtime() - this.asj : 0L);
        }
    }

    public i(Context context, boolean z) {
        this.asd = false;
        this.ase = false;
        this.asf = false;
        this.asg = false;
        this.ash = false;
        this.asi = 0;
        this.BK = -1L;
        this.asm = 1000;
        this.asn = 0;
        this.aso = true;
        this.ass = new com.kwad.sdk.core.webview.e();
        this.asB = new KsAdWebView.b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onFailed() {
                if (i.this.anW != null) {
                    i.this.anW.onFailed();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onSuccess() {
                if (i.this.anW != null) {
                    i.this.anW.onSuccess();
                }
            }
        };
        this.asC = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onFailed() {
                i.this.c(TKRenderFailReason.RENDER_ERROR);
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行失败");
            }

            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onSuccess() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行成功");
            }
        };
        this.asD = new r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.r
            public final void a(l lVar) {
                StyleTemplate styleTemplate;
                Activity yM = i.this.yM();
                if (yM == null) {
                    com.kwad.sdk.core.c.b.LQ();
                    yM = com.kwad.sdk.core.c.b.getCurrentActivity();
                }
                if (yM == null || yM.isFinishing()) {
                    lVar.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = lVar.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(lVar.getStyleTemplate()));
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.c.printStackTrace(th);
                        lVar.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                e.b bVar = new e.b();
                bVar.a(i.this.mAdResultData);
                bVar.c(lVar);
                if (styleTemplate != null) {
                    bVar.a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.a(new k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.k
                        public final o a(Object... objArr) {
                            if (i.this.arX != null) {
                                return i.this.arX.a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                com.kwad.components.core.webview.tachikoma.d.e b = com.kwad.components.core.webview.tachikoma.d.e.b(bVar);
                b.show(yM.getFragmentManager(), "");
                i.asl.put(Integer.valueOf(lVar.getDialogId()), new WeakReference(b));
            }

            @Override // com.kwad.sdk.components.r
            public final void b(l lVar) {
                WeakReference weakReference = (WeakReference) i.asl.get(Integer.valueOf(lVar.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((com.kwad.components.core.webview.tachikoma.d.e) weakReference.get()).dismiss();
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
            
                if (r0 != com.kwad.sdk.core.c.b.getCurrentActivity()) goto L6;
             */
            @Override // com.kwad.sdk.components.r
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void a(com.kwad.sdk.components.n r8) {
                /*
                    r7 = this;
                    com.kwad.components.core.webview.tachikoma.i r0 = com.kwad.components.core.webview.tachikoma.i.this
                    android.app.Activity r0 = com.kwad.components.core.webview.tachikoma.i.f(r0)
                    if (r0 == 0) goto L11
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r1 = com.kwad.sdk.core.c.b.getCurrentActivity()
                    if (r0 == r1) goto L18
                L11:
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r0 = com.kwad.sdk.core.c.b.getCurrentActivity()
                L18:
                    r1 = 0
                    if (r0 != 0) goto L21
                    java.lang.String r0 = "no host activity"
                    r8.callbackPageStatus(r1, r0)
                    return
                L21:
                    android.content.Intent r2 = r8.getIntent()
                    java.lang.String r3 = r8.getTemplateString()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    java.lang.Class<com.kwad.sdk.api.proxy.app.FeedDownloadActivity> r4 = com.kwad.sdk.api.proxy.app.FeedDownloadActivity.class
                    if (r3 == 0) goto L62
                    java.lang.String r3 = r8.getViewKey()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto L3c
                    goto L62
                L3c:
                    java.lang.String r3 = r8.getClassName()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Lb9
                    java.lang.String r3 = r8.getClassName()     // Catch: java.lang.ClassNotFoundException -> L59
                    java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L59
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                    goto Lb9
                L59:
                    r0 = move-exception
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                L62:
                    java.lang.Class<com.kwad.components.core.s.a.a> r3 = com.kwad.components.core.s.a.a.class
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    int r3 = com.kwad.components.core.s.a.a.wv()
                    java.lang.String r5 = "native_intent"
                    com.kwad.components.core.s.a.a.a(r3, r5, r8)
                    com.kwad.components.core.webview.tachikoma.i r5 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r5 = com.kwad.components.core.webview.tachikoma.i.g(r5)
                    if (r5 == 0) goto L8b
                    com.kwad.components.core.c.f r5 = com.kwad.components.core.c.f.oE()
                    com.kwad.components.core.webview.tachikoma.i r6 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r6 = com.kwad.components.core.webview.tachikoma.i.g(r6)
                    int r5 = r5.l(r6)
                    java.lang.String r6 = "ad_result_cache_idx"
                    r2.putExtra(r6, r5)
                L8b:
                    java.lang.String r5 = r8.getTemplateString()
                    boolean r5 = android.text.TextUtils.isEmpty(r5)
                    if (r5 != 0) goto L9f
                    java.lang.String r5 = "tk_style_template"
                    java.lang.String r6 = r8.getTemplateString()
                    r2.putExtra(r5, r6)
                    goto Lad
                L9f:
                    java.lang.String r5 = r8.getViewKey()
                    com.kwad.components.core.webview.tachikoma.i$4$2 r6 = new com.kwad.components.core.webview.tachikoma.i$4$2
                    r6.<init>()
                    java.lang.String r5 = "tk_view_holder"
                    com.kwad.components.core.s.a.a.a(r3, r5, r6)
                Lad:
                    java.lang.String r5 = "tk_id"
                    r2.putExtra(r5, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                Lb9:
                    java.lang.String r3 = r8.getUrl()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Le5
                    java.lang.String r3 = r8.getUrl()
                    android.net.Uri r3 = android.net.Uri.parse(r3)
                    r2.setData(r3)
                    java.lang.String r3 = "adCacheId"
                    int r3 = r2.getIntExtra(r3, r1)
                    if (r3 <= 0) goto Le5
                    com.kwad.sdk.core.response.model.AdResultData r3 = com.kwad.components.core.offline.a.f.a.a.bf(r3)
                    com.kwad.sdk.core.response.model.AdTemplate r3 = com.kwad.sdk.core.response.b.c.r(r3)
                    com.kwad.components.core.proxy.launchdialog.e r4 = com.kwad.components.core.proxy.launchdialog.e.vI()
                    r4.aW(r3)
                Le5:
                    r0.startActivity(r2)     // Catch: java.lang.Throwable -> Lee
                    r0 = 1
                    r2 = 0
                    r8.callbackPageStatus(r0, r2)     // Catch: java.lang.Throwable -> Lee
                    return
                Lee:
                    r0 = move-exception
                    com.kwad.sdk.core.d.c.printStackTraceOnly(r0)
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.webview.tachikoma.i.AnonymousClass4.a(com.kwad.sdk.components.n):void");
            }
        };
        this.asE = new com.kwad.sdk.components.k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bM(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return i.this.bf(adTemplate);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                    return null;
                }
            }

            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bX(int i) {
                return i.this.bf(com.kwad.sdk.core.response.b.c.r(com.kwad.components.core.offline.a.f.a.a.bf(i)));
            }
        };
        this.asF = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + i.this.arT.getTkTemplateId());
                i.this.zh();
                i.a(i.this, true);
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.asG = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                i.b(i.this, true);
                com.kwad.sdk.core.d.c.d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + i.this.arT.getTkTemplateId());
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.jL = new m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            private void e(double d) {
                i.this.An.atW = false;
                i.this.An.aiB = false;
                i.this.An.qT = (int) ((d / 1000.0d) + 0.5d);
                kl();
            }

            private void kl() {
                if (i.this.arY == null || i.this.An == null) {
                    return;
                }
                i.this.arY.a(i.this.An);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                i.this.An.aiB = true;
                i.this.An.atW = false;
                i.this.An.qT = com.kwad.sdk.core.response.b.a.N(com.kwad.sdk.core.response.b.e.eM(i.this.za()));
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                i.this.An.atW = true;
                i.this.An.aiB = false;
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j, long j2) {
                e(j2);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                e(0.0d);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPreparing() {
                e(0.0d);
            }
        };
        this.mContext = context;
        this.BK = -1L;
        this.asm = 1000;
        this.aso = z;
        this.An = new z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Throwable th) {
        com.kwad.sdk.core.d.c.d("TKLoadController", "logTkRenderFail : " + th + ", templateId = " + this.arT.getTkTemplateId());
        String tkTemplateId = this.arT.getTkTemplateId();
        StringBuilder sb = new StringBuilder("error:");
        sb.append(th.toString());
        g(tkTemplateId, sb.toString());
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asi).setRenderState(3).setErrorReason(th.toString()).setTemplateId(this.arT.getTkTemplateId()).setVersionCode(String.valueOf(this.aki.templateVersionCode)).setTKPublishType(zb()).setRenderType(zf()).setRenderIdleTime(zg()).toJson());
    }

    @Override // com.kwad.sdk.core.view.c
    public final void i(View view, boolean z) {
        ay ayVar;
        FrameLayout tKContainer = this.arT.getTKContainer();
        if (tKContainer == null || !tKContainer.equals(view) || (ayVar = this.arZ) == null) {
            return;
        }
        ayVar.bl(z);
    }

    public static /* synthetic */ boolean c(i iVar, boolean z) {
        iVar.ash = true;
        return true;
    }

    private void d(StyleTemplate styleTemplate) {
        if (com.kwad.components.core.a.oF.booleanValue() && this.arT.getTKContainer() != null) {
            if (this.asc == null) {
                TextView textView = new TextView(this.mContext);
                this.asc = textView;
                textView.setTextSize(12.0f);
                this.asc.setTextColor(SupportMenu.CATEGORY_MASK);
                this.arT.getTKContainer().addView(this.asc);
            }
            this.asc.setText(styleTemplate.templateId + PPSLabelView.Code + styleTemplate.templateVersionCode);
            this.asc.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final StyleTemplate styleTemplate) {
        com.kwad.sdk.utils.l.b("", "renderType_tk", styleTemplate.templateId, styleTemplate.templateUrl);
        com.kwad.sdk.core.d.c.d("TKLoadController", "读取完毕，总耗时" + (SystemClock.elapsedRealtime() - this.JD) + ", 读取成功" + styleTemplate.templateId);
        if (this.asd) {
            return;
        }
        com.kwad.sdk.core.d.c.d("TKLoadController", "没有超时");
        by.c(this.asF);
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.i.46
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                i iVar = i.this;
                iVar.a(styleTemplate, iVar.asC);
            }
        });
        ViewParent tKContainer = this.arT.getTKContainer();
        if (tKContainer instanceof com.kwad.sdk.core.view.e) {
            com.kwad.sdk.core.view.e eVar = (com.kwad.sdk.core.view.e) tKContainer;
            this.asb = eVar;
            eVar.getWindowFocusChangeHelper().a(this);
        }
    }

    public static /* synthetic */ boolean b(i iVar, boolean z) {
        iVar.ase = true;
        return true;
    }

    private static int b(StyleTemplate styleTemplate) {
        if (styleTemplate == null) {
            return 0;
        }
        return (styleTemplate.templateId + PPSLabelView.Code + styleTemplate.templateVersionCode).hashCode();
    }

    private void b(StyleTemplate styleTemplate, final a aVar) {
        com.kwad.sdk.core.d.c.w("TKLoadController", "registerTKViewNew start center1: ");
        zd();
        this.alg = SystemClock.elapsedRealtime();
        t a2 = this.arV.a(this.mContext, styleTemplate.templateId, styleTemplate.templateVersionCode, styleTemplate.tkSouce, this.aso);
        com.kwad.components.core.offline.a.f.a.a.a(this.mAdResultData.hashCode(), this.mAdResultData);
        a2.a(this.asD);
        a2.a(this.asE);
        if (this.aki != null) {
            zi().put("styleTemplate", this.aki.toJson().toString());
        }
        zi().put("appId", ServiceProvider.getAppId());
        zi().put("isDebug", com.kwad.components.core.a.oF);
        zi().put("newRenderType", Boolean.valueOf(this.asr));
        a2.setCustomEnv(zi());
        this.arX = a2;
        com.kwad.sdk.core.d.c.w("TKLoadController", "registerTKViewNew center1: ");
        com.kwad.sdk.core.c.b.LQ();
        Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
        if (currentActivity != null) {
            ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView();
            zi().put("isImmersiveMode", Boolean.valueOf(com.kwad.sdk.c.a.a.K(viewGroup) && com.kwad.sdk.c.a.a.bz(currentActivity) == viewGroup.getHeight()));
        }
        a2.setCustomEnv(zi());
        com.kwad.sdk.core.webview.c.g gVar = this.arU;
        if (gVar != null) {
            a2.b(gVar);
        }
        this.alf = SystemClock.elapsedRealtime() - this.alg;
        this.asj = SystemClock.elapsedRealtime();
        c(a2);
        File file = new File(this.arV.getJsBaseDir(this.mContext, this.arT.getTkTemplateId()));
        a2.a(styleTemplate.jsStr, file.getAbsolutePath() + "/", new s() { // from class: com.kwad.components.core.webview.tachikoma.i.2
            @Override // com.kwad.sdk.components.s
            public final void onFailed(Throwable th) {
                com.kwad.sdk.core.d.c.w("TKLoadController", "registerTKViewNew onFailed: " + th.getMessage());
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onFailed();
                }
                i.this.m(th);
            }

            @Override // com.kwad.sdk.components.s
            public final void onSuccess() {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onSuccess();
                }
            }
        });
        com.kwad.sdk.core.d.c.w("TKLoadController", "registerTKViewNew end: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final TKRenderFailReason tKRenderFailReason) {
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.i.10
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (i.this.ash) {
                    return;
                }
                i.c(i.this, true);
                i.this.arT.a(tKRenderFailReason);
                com.kwad.components.core.e.e.g.qw().b(i.this);
                com.kwad.components.core.innerEc.a.h.rj().b(i.this);
                com.kwad.components.core.webview.tachikoma.e.c.zF().u(i.this.asp, i.this.asq);
            }
        });
    }

    private void c(StyleTemplate styleTemplate, final a aVar) {
        com.kwad.sdk.core.d.c.w("TKLoadController", "renderTKView start: ");
        zd();
        this.alg = SystemClock.elapsedRealtime();
        t a2 = this.arV.a(this.mContext, styleTemplate.templateId, styleTemplate.templateVersionCode, styleTemplate.tkSouce, this.aso);
        com.kwad.components.core.offline.a.f.a.a.a(a2.getUniqId(), this.mAdResultData);
        a2.a(this.asD);
        a2.a(this.asE);
        AdResultData adResultData = this.mAdResultData;
        if (adResultData != null && com.kwad.sdk.core.response.b.c.r(adResultData).mAdScene != null) {
            zi().put("adStyle", Integer.valueOf(com.kwad.sdk.core.response.b.c.r(this.mAdResultData).mAdScene.getAdStyle()));
            zi().put("adScene", com.kwad.sdk.core.response.b.c.r(this.mAdResultData).mAdScene.toJson().toString());
        }
        if (this.aki != null) {
            zi().put("styleTemplate", this.aki.toJson().toString());
        }
        zi().put("adCacheId", Integer.valueOf(a2.getUniqId()));
        zi().put("appId", ServiceProvider.getAppId());
        zi().put("isDebug", com.kwad.components.core.a.oF);
        zi().put("newRenderType", Boolean.valueOf(this.asr));
        a2.setCustomEnv(zi());
        this.arX = a2;
        com.kwad.sdk.core.c.b.LQ();
        Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
        if (currentActivity != null) {
            ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView();
            zi().put("isImmersiveMode", Boolean.valueOf(com.kwad.sdk.c.a.a.K(viewGroup) && com.kwad.sdk.c.a.a.bz(currentActivity) == viewGroup.getHeight()));
        }
        a2.setCustomEnv(zi());
        com.kwad.sdk.core.webview.c.g gVar = this.arU;
        if (gVar != null) {
            a2.b(gVar);
        }
        this.alf = SystemClock.elapsedRealtime() - this.alg;
        this.asj = SystemClock.elapsedRealtime();
        yZ();
        com.kwad.sdk.core.d.c.w("TKLoadController", "renderTKView center1: ");
        b(a2);
        File file = new File(this.arV.getJsBaseDir(this.mContext, this.arT.getTkTemplateId()));
        a2.a(styleTemplate.jsStr, file.getAbsolutePath() + "/", new s() { // from class: com.kwad.components.core.webview.tachikoma.i.3
            @Override // com.kwad.sdk.components.s
            public final void onFailed(Throwable th) {
                com.kwad.sdk.core.d.c.w("TKLoadController", "renderTKView onFailed: " + th.getMessage());
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onFailed();
                }
                i.this.m(th);
            }

            @Override // com.kwad.sdk.components.s
            public final void onSuccess() {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onSuccess();
                }
            }
        });
        FrameLayout tKContainer = this.arT.getTKContainer();
        if (tKContainer != null && this.aso) {
            View view = a2.getView();
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            tKContainer.addView(view);
            d(styleTemplate);
        }
        com.kwad.sdk.core.d.c.w("TKLoadController", "renderTKView end: ");
    }

    public static /* synthetic */ boolean a(i iVar, boolean z) {
        iVar.asd = true;
        return true;
    }

    public final void a(StyleTemplate styleTemplate) {
        this.aki = styleTemplate;
    }

    public void a(@Nullable Activity activity, AdResultData adResultData, j jVar) {
        this.arR = new WeakReference<>(activity);
        this.mAdResultData = adResultData;
        this.ass.a(adResultData);
        this.arT = jVar;
        this.asp = jVar.getTkTemplateId();
        this.asq = this.arT.getTKReaderScene();
        yV();
        FrameLayout tKContainer = this.arT.getTKContainer();
        if (tKContainer != null) {
            tKContainer.removeAllViews();
        }
        if (!com.kwad.sdk.core.config.e.JH()) {
            c(TKRenderFailReason.SWITCH_CLOSE);
            return;
        }
        this.arV = (com.kwad.components.core.offline.a.f.c) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.f.c.class);
        zc();
        com.kwad.sdk.core.d.c.d("TKLoadController", "bind mTKPlugin: " + this.arV);
        if (TextUtils.isEmpty(this.asp)) {
            com.kwad.sdk.commercial.d.a.m(za(), this.asq);
        }
        if (this.arV != null) {
            if (yT()) {
                yN();
                return;
            } else {
                yW();
                return;
            }
        }
        c(TKRenderFailReason.PLUGIN_NOT_READY);
        f(this.asp, TKPerformMsg.ERROR_REASON.KSAD_TK_OFFLINE_FAILED);
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asi).setRenderState(4).setErrorReason(TKPerformMsg.ERROR_REASON.KSAD_TK_OFFLINE_FAILED).setTemplateId(this.asp).toJson());
    }

    public i(long j, Context context) {
        this.asd = false;
        this.ase = false;
        this.asf = false;
        this.asg = false;
        this.ash = false;
        this.asi = 0;
        this.BK = -1L;
        this.asm = 1000;
        this.asn = 0;
        this.aso = true;
        this.ass = new com.kwad.sdk.core.webview.e();
        this.asB = new KsAdWebView.b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onFailed() {
                if (i.this.anW != null) {
                    i.this.anW.onFailed();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onSuccess() {
                if (i.this.anW != null) {
                    i.this.anW.onSuccess();
                }
            }
        };
        this.asC = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onFailed() {
                i.this.c(TKRenderFailReason.RENDER_ERROR);
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行失败");
            }

            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onSuccess() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行成功");
            }
        };
        this.asD = new r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.r
            public final void a(l lVar) {
                StyleTemplate styleTemplate;
                Activity yM = i.this.yM();
                if (yM == null) {
                    com.kwad.sdk.core.c.b.LQ();
                    yM = com.kwad.sdk.core.c.b.getCurrentActivity();
                }
                if (yM == null || yM.isFinishing()) {
                    lVar.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = lVar.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(lVar.getStyleTemplate()));
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.c.printStackTrace(th);
                        lVar.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                e.b bVar = new e.b();
                bVar.a(i.this.mAdResultData);
                bVar.c(lVar);
                if (styleTemplate != null) {
                    bVar.a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.a(new k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.k
                        public final o a(Object... objArr) {
                            if (i.this.arX != null) {
                                return i.this.arX.a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                com.kwad.components.core.webview.tachikoma.d.e b = com.kwad.components.core.webview.tachikoma.d.e.b(bVar);
                b.show(yM.getFragmentManager(), "");
                i.asl.put(Integer.valueOf(lVar.getDialogId()), new WeakReference(b));
            }

            @Override // com.kwad.sdk.components.r
            public final void b(l lVar) {
                WeakReference weakReference = (WeakReference) i.asl.get(Integer.valueOf(lVar.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((com.kwad.components.core.webview.tachikoma.d.e) weakReference.get()).dismiss();
            }

            @Override // com.kwad.sdk.components.r
            public final void a(n nVar) {
                /*
                    this = this;
                    com.kwad.components.core.webview.tachikoma.i r0 = com.kwad.components.core.webview.tachikoma.i.this
                    android.app.Activity r0 = com.kwad.components.core.webview.tachikoma.i.f(r0)
                    if (r0 == 0) goto L11
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r1 = com.kwad.sdk.core.c.b.getCurrentActivity()
                    if (r0 == r1) goto L18
                L11:
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r0 = com.kwad.sdk.core.c.b.getCurrentActivity()
                L18:
                    r1 = 0
                    if (r0 != 0) goto L21
                    java.lang.String r0 = "no host activity"
                    r8.callbackPageStatus(r1, r0)
                    return
                L21:
                    android.content.Intent r2 = r8.getIntent()
                    java.lang.String r3 = r8.getTemplateString()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    java.lang.Class<com.kwad.sdk.api.proxy.app.FeedDownloadActivity> r4 = com.kwad.sdk.api.proxy.app.FeedDownloadActivity.class
                    if (r3 == 0) goto L62
                    java.lang.String r3 = r8.getViewKey()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto L3c
                    goto L62
                L3c:
                    java.lang.String r3 = r8.getClassName()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Lb9
                    java.lang.String r3 = r8.getClassName()     // Catch: java.lang.ClassNotFoundException -> L59
                    java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L59
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                    goto Lb9
                L59:
                    r0 = move-exception
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                L62:
                    java.lang.Class<com.kwad.components.core.s.a.a> r3 = com.kwad.components.core.s.a.a.class
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    int r3 = com.kwad.components.core.s.a.a.wv()
                    java.lang.String r5 = "native_intent"
                    com.kwad.components.core.s.a.a.a(r3, r5, r8)
                    com.kwad.components.core.webview.tachikoma.i r5 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r5 = com.kwad.components.core.webview.tachikoma.i.g(r5)
                    if (r5 == 0) goto L8b
                    com.kwad.components.core.c.f r5 = com.kwad.components.core.c.f.oE()
                    com.kwad.components.core.webview.tachikoma.i r6 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r6 = com.kwad.components.core.webview.tachikoma.i.g(r6)
                    int r5 = r5.l(r6)
                    java.lang.String r6 = "ad_result_cache_idx"
                    r2.putExtra(r6, r5)
                L8b:
                    java.lang.String r5 = r8.getTemplateString()
                    boolean r5 = android.text.TextUtils.isEmpty(r5)
                    if (r5 != 0) goto L9f
                    java.lang.String r5 = "tk_style_template"
                    java.lang.String r6 = r8.getTemplateString()
                    r2.putExtra(r5, r6)
                    goto Lad
                L9f:
                    java.lang.String r5 = r8.getViewKey()
                    com.kwad.components.core.webview.tachikoma.i$4$2 r6 = new com.kwad.components.core.webview.tachikoma.i$4$2
                    r6.<init>()
                    java.lang.String r5 = "tk_view_holder"
                    com.kwad.components.core.s.a.a.a(r3, r5, r6)
                Lad:
                    java.lang.String r5 = "tk_id"
                    r2.putExtra(r5, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                Lb9:
                    java.lang.String r3 = r8.getUrl()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Le5
                    java.lang.String r3 = r8.getUrl()
                    android.net.Uri r3 = android.net.Uri.parse(r3)
                    r2.setData(r3)
                    java.lang.String r3 = "adCacheId"
                    int r3 = r2.getIntExtra(r3, r1)
                    if (r3 <= 0) goto Le5
                    com.kwad.sdk.core.response.model.AdResultData r3 = com.kwad.components.core.offline.a.f.a.a.bf(r3)
                    com.kwad.sdk.core.response.model.AdTemplate r3 = com.kwad.sdk.core.response.b.c.r(r3)
                    com.kwad.components.core.proxy.launchdialog.e r4 = com.kwad.components.core.proxy.launchdialog.e.vI()
                    r4.aW(r3)
                Le5:
                    r0.startActivity(r2)     // Catch: java.lang.Throwable -> Lee
                    r0 = 1
                    r2 = 0
                    r8.callbackPageStatus(r0, r2)     // Catch: java.lang.Throwable -> Lee
                    return
                Lee:
                    r0 = move-exception
                    com.kwad.sdk.core.d.c.printStackTraceOnly(r0)
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.webview.tachikoma.i.AnonymousClass4.a(com.kwad.sdk.components.n):void");
            }
        };
        this.asE = new com.kwad.sdk.components.k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bM(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return i.this.bf(adTemplate);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                    return null;
                }
            }

            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bX(int i) {
                return i.this.bf(com.kwad.sdk.core.response.b.c.r(com.kwad.components.core.offline.a.f.a.a.bf(i)));
            }
        };
        this.asF = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + i.this.arT.getTkTemplateId());
                i.this.zh();
                i.a(i.this, true);
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.asG = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                i.b(i.this, true);
                com.kwad.sdk.core.d.c.d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + i.this.arT.getTkTemplateId());
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.jL = new m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            private void e(double d) {
                i.this.An.atW = false;
                i.this.An.aiB = false;
                i.this.An.qT = (int) ((d / 1000.0d) + 0.5d);
                kl();
            }

            private void kl() {
                if (i.this.arY == null || i.this.An == null) {
                    return;
                }
                i.this.arY.a(i.this.An);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                i.this.An.aiB = true;
                i.this.An.atW = false;
                i.this.An.qT = com.kwad.sdk.core.response.b.a.N(com.kwad.sdk.core.response.b.e.eM(i.this.za()));
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                i.this.An.atW = true;
                i.this.An.aiB = false;
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j2, long j22) {
                e(j22);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                e(0.0d);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPreparing() {
                e(0.0d);
            }
        };
        this.mContext = context;
        this.BK = j;
        this.An = new z();
    }

    private void b(t tVar) {
        com.kwad.components.core.e.d.d dVar = za() != null ? new com.kwad.components.core.e.d.d(za()) : null;
        this.arT.a(tVar, this.ass);
        a(tVar, new com.kwad.components.core.webview.jshandler.q());
        a(tVar, new com.kwad.components.core.webview.jshandler.r());
        com.kwad.components.core.webview.tachikoma.b.s sVar = new com.kwad.components.core.webview.tachikoma.b.s();
        sVar.a(new s.a() { // from class: com.kwad.components.core.webview.tachikoma.i.11
            @Override // com.kwad.components.core.webview.tachikoma.b.s.a
            public final void a(com.kwad.components.core.webview.tachikoma.c.t tVar2) {
                if (TextUtils.isEmpty(tVar2.message)) {
                    return;
                }
                com.kwad.sdk.utils.ae.d(i.this.mContext, tVar2.message, 0L);
            }
        });
        a(tVar, sVar);
        a(tVar, c(this.ass));
        a(tVar, new com.kwad.components.core.webview.jshandler.n(this.ass));
        a(tVar, new com.kwad.components.core.webview.jshandler.o(this.ass));
        a(tVar, new com.kwad.sdk.core.webview.d.a());
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.f());
        a(tVar, new x());
        if (pl()) {
            com.kwad.components.core.webview.jshandler.z zVar = new com.kwad.components.core.webview.jshandler.z(this.ass, dVar, this);
            if (!this.asp.equals(com.kwad.sdk.core.response.b.b.dB(this.ass.getAdTemplate()))) {
                com.kwad.components.core.e.e.g.qw().a(this);
            }
            a(tVar, zVar);
        } else {
            a(tVar, new ac(this.ass, dVar, this, (byte) 0));
        }
        com.kwad.components.core.innerEc.a.h.rj().a(this);
        a(tVar, new ab(this.ass));
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.k());
        a(tVar, new af(this.ass));
        a(tVar, new ai(this.ass));
        a(tVar, new ar(this.mContext, za()));
        ae aeVar = new ae(this.ass);
        aeVar.a(new ae.c() { // from class: com.kwad.components.core.webview.tachikoma.i.13
            @Override // com.kwad.components.core.webview.jshandler.ae.c
            public final void c(ae.a aVar) {
                i.this.arT.a(aVar);
            }
        });
        a(tVar, aeVar);
        a(tVar, new bd(this.ass, new bd.a() { // from class: com.kwad.components.core.webview.tachikoma.i.14
            @Override // com.kwad.components.core.webview.jshandler.bd.a
            public final void f(AdTemplate adTemplate) {
                try {
                    i.this.ass.Pk().remove(0);
                    i.this.ass.Pk().add(adTemplate);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(adTemplate);
                    AdResultData adResultData = new AdResultData();
                    adResultData.setAdTemplateList(arrayList);
                    adResultData.llsid = adTemplate.llsid;
                    i.this.mAdResultData = adResultData;
                    i iVar = i.this;
                    iVar.arT.f(com.kwad.sdk.core.response.b.c.r(iVar.mAdResultData));
                    if (i.this.arX != null) {
                        com.kwad.components.core.offline.a.f.a.a.a(i.this.arX.getUniqId(), i.this.mAdResultData);
                    }
                    i.this.asa.setApkDownloadHelper(new com.kwad.components.core.e.d.d(adTemplate));
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }
        }));
        a(tVar, new al(this.ass, new al.b() { // from class: com.kwad.components.core.webview.tachikoma.i.15
            @Override // com.kwad.components.core.webview.jshandler.al.b
            public final void a(al.a aVar) {
                i.this.b(aVar);
            }
        }));
        a(tVar, new com.kwad.components.core.webview.jshandler.as(new as.b() { // from class: com.kwad.components.core.webview.tachikoma.i.16
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar) {
                if (aVar.status == 1) {
                    i.this.zl();
                } else {
                    i.this.c(TKRenderFailReason.RENDER_ERROR);
                    i.this.bL(aVar.errorMsg);
                }
            }
        }));
        az azVar = new az();
        this.eZ = azVar;
        a(tVar, azVar);
        this.arT.a(this.eZ);
        ay ayVar = new ay();
        this.arZ = ayVar;
        a(tVar, ayVar);
        bc bcVar = new bc(this.ass, dVar);
        this.asa = bcVar;
        a(tVar, bcVar);
        p pVar = new p();
        this.arY = pVar;
        a(tVar, pVar);
        this.arT.a(this.arY);
        a(tVar, new com.kwad.components.core.webview.jshandler.a(new a.b() { // from class: com.kwad.components.core.webview.tachikoma.i.17
            @Override // com.kwad.components.core.webview.jshandler.a.b
            public final void c(a.C0741a c0741a) {
                i.this.arT.a(c0741a);
            }
        }));
        if (za() != null && com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(za()))) {
            final com.kwad.components.core.webview.tachikoma.b.l lVar = new com.kwad.components.core.webview.tachikoma.b.l();
            a(tVar, lVar);
            this.anX = new com.kwad.sdk.core.download.d(za()) { // from class: com.kwad.components.core.webview.tachikoma.i.18
                @Override // com.kwad.sdk.core.download.d, com.kwad.sdk.core.download.c
                public final void b(String str, String str2, com.kwad.sdk.core.download.e eVar) {
                    super.b(str, str2, eVar);
                    com.kwad.components.core.webview.tachikoma.c.b bVar = new com.kwad.components.core.webview.tachikoma.c.b();
                    bVar.atD = 1;
                    lVar.a(bVar);
                }
            };
            com.kwad.sdk.core.download.b.Lt().a(this.anX, za());
        }
        com.kwad.components.core.webview.tachikoma.b.t tVar2 = new com.kwad.components.core.webview.tachikoma.b.t();
        tVar2.a(new t.a() { // from class: com.kwad.components.core.webview.tachikoma.i.19
            @Override // com.kwad.components.core.webview.tachikoma.b.t.a
            public final void b(u uVar) {
                i.this.arT.a(uVar);
            }
        });
        a(tVar, tVar2);
        v vVar = new v();
        vVar.a(new v.a() { // from class: com.kwad.components.core.webview.tachikoma.i.20
            @Override // com.kwad.components.core.webview.tachikoma.b.v.a
            public final void b(com.kwad.components.core.webview.tachikoma.c.n nVar) {
                i.this.arT.a(nVar);
            }
        });
        a(tVar, vVar);
        com.kwad.components.core.webview.tachikoma.b.o oVar = new com.kwad.components.core.webview.tachikoma.b.o();
        a(tVar, oVar);
        this.arT.a(oVar);
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.r() { // from class: com.kwad.components.core.webview.tachikoma.i.21
            @Override // com.kwad.components.core.webview.tachikoma.b.r
            public final void a(com.kwad.components.core.webview.tachikoma.c.s sVar2) {
                super.a(sVar2);
                Activity yM = i.this.yM();
                if (yM == null) {
                    com.kwad.sdk.core.c.b.LQ();
                    yM = com.kwad.sdk.core.c.b.getCurrentActivity();
                }
                if (yM == null || yM.isFinishing()) {
                    return;
                }
                if (i.this.arS != null) {
                    i.this.arS.dismiss();
                }
                e.b bVar = new e.b();
                bVar.a(i.this.mAdResultData);
                bVar.bN(sVar2.templateId);
                i.this.arS = com.kwad.components.core.webview.tachikoma.d.e.b(bVar);
                i.this.arS.show(yM.getFragmentManager(), "");
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.c() { // from class: com.kwad.components.core.webview.tachikoma.i.22
            @Override // com.kwad.components.core.webview.tachikoma.b.c
            public final void ko() {
                super.ko();
                if (i.this.arS != null) {
                    i.this.arS.dismiss();
                }
                j jVar = i.this.arT;
                if (jVar != null) {
                    jVar.aA();
                }
            }
        });
        a(tVar, new aa(new com.kwad.sdk.core.webview.d.a.b() { // from class: com.kwad.components.core.webview.tachikoma.i.24
            @Override // com.kwad.sdk.core.webview.d.a.b
            public final void b(WebCloseStatus webCloseStatus) {
                i.this.arT.a(webCloseStatus);
            }
        }));
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.d() { // from class: com.kwad.components.core.webview.tachikoma.i.25
            @Override // com.kwad.components.core.webview.tachikoma.b.d
            public final void a(com.kwad.components.core.webview.tachikoma.c.g gVar) {
                int i = gVar.aoJ;
                AdTemplate a2 = i >= 0 ? com.kwad.sdk.core.response.b.c.a(com.kwad.components.core.offline.a.f.a.a.bf(i), gVar.ON) : null;
                if (a2 == null) {
                    a2 = i.this.za();
                }
                com.kwad.components.core.p.a.vK().a(gVar.actionType, a2, gVar.Qk);
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.j() { // from class: com.kwad.components.core.webview.tachikoma.i.26
            @Override // com.kwad.components.core.webview.tachikoma.b.j
            public final void a(com.kwad.components.core.webview.tachikoma.c.o oVar2) {
                super.a(oVar2);
                AdWebViewActivityProxy.launch(i.this.mContext, new AdWebViewActivityProxy.a.C0726a().aW(oVar2.title).aX(oVar2.url).aS(!oVar2.atP).q(i.this.mAdResultData).tZ());
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.a(za()));
        a(tVar, new com.kwad.components.core.webview.tachikoma.a(za()));
        a(this.ass, dVar, tVar, this.arT.getTKContainer());
        a(tVar, new com.kwad.components.core.webview.jshandler.a.f(this.mContext));
        a(tVar, new com.kwad.components.core.webview.jshandler.a.d(this.mContext));
        a(tVar, new com.kwad.components.core.webview.jshandler.a.a());
        a(tVar, new com.kwad.components.core.webview.jshandler.a.e(this.mContext));
        aw awVar = new aw();
        this.anW = awVar;
        a(tVar, awVar);
        a(tVar, new com.kwad.components.core.webview.jshandler.c(this.ass));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(com.kwad.sdk.components.t tVar) {
        try {
            com.kwad.sdk.core.d.c.d("TKLoadController", "renderTKTemplate start tachikomaContext: " + tVar);
            if (this.aki == null) {
                this.aki = yY();
            }
        } catch (Exception e) {
            com.kwad.components.core.t.k.c(Integer.valueOf(this.asu));
            c(TKRenderFailReason.RENDER_ERROR);
            bL(e.getMessage());
            ServiceProvider.reportSdkCaughtException(e);
        }
        if (tVar == null) {
            return;
        }
        this.arX = tVar;
        zd();
        int hashCode = this.mAdResultData.hashCode();
        com.kwad.components.core.offline.a.f.a.a.a(hashCode, this.mAdResultData);
        this.mAdResultData.mAdCacheId = hashCode;
        com.kwad.sdk.core.d.c.d("TKLoadController", "renderTKTemplate tachikomaContext is not null");
        o a2 = tVar.a(this.arT.getRegisterViewKey(), new af.a(this.mAdResultData).toJson().toString(), yQ(), yP());
        com.kwad.sdk.core.d.c.d("TKLoadController", "renderTKTemplate itkView: " + a2);
        this.ast = a2;
        yR();
        View view = a2.getView();
        com.kwad.sdk.core.d.c.d("TKLoadController", "renderTKTemplate itkView getView: " + view);
        if (view != null) {
            FrameLayout tKContainer = this.arT.getTKContainer();
            if (tKContainer != 0 && this.aso) {
                if (tKContainer instanceof com.kwad.sdk.core.view.e) {
                    com.kwad.sdk.core.view.e eVar = (com.kwad.sdk.core.view.e) tKContainer;
                    this.asb = eVar;
                    eVar.getWindowFocusChangeHelper().a(this);
                }
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                tKContainer.addView(view);
            }
            d(yY());
            zl();
            return;
        }
        com.kwad.components.core.t.k.c(Integer.valueOf(this.asu));
        c(TKRenderFailReason.RENDER_ERROR);
        bL(TKPerformMsg.ERROR_REASON.KSAD_TK_RENDER_FAIL);
        com.kwad.sdk.core.d.c.d("TKLoadController", "renderTKTemplate start end: ");
    }

    public i(Context context, int i, int i2) {
        this.asd = false;
        this.ase = false;
        this.asf = false;
        this.asg = false;
        this.ash = false;
        this.asi = 0;
        this.BK = -1L;
        this.asm = 1000;
        this.asn = 0;
        this.aso = true;
        this.ass = new com.kwad.sdk.core.webview.e();
        this.asB = new KsAdWebView.b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onFailed() {
                if (i.this.anW != null) {
                    i.this.anW.onFailed();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onSuccess() {
                if (i.this.anW != null) {
                    i.this.anW.onSuccess();
                }
            }
        };
        this.asC = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onFailed() {
                i.this.c(TKRenderFailReason.RENDER_ERROR);
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行失败");
            }

            @Override // com.kwad.components.core.webview.tachikoma.i.a
            public final void onSuccess() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "JS执行成功");
            }
        };
        this.asD = new r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.r
            public final void a(l lVar) {
                StyleTemplate styleTemplate;
                Activity yM = i.this.yM();
                if (yM == null) {
                    com.kwad.sdk.core.c.b.LQ();
                    yM = com.kwad.sdk.core.c.b.getCurrentActivity();
                }
                if (yM == null || yM.isFinishing()) {
                    lVar.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = lVar.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(lVar.getStyleTemplate()));
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.c.printStackTrace(th);
                        lVar.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                e.b bVar = new e.b();
                bVar.a(i.this.mAdResultData);
                bVar.c(lVar);
                if (styleTemplate != null) {
                    bVar.a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.a(new k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.k
                        public final o a(Object... objArr) {
                            if (i.this.arX != null) {
                                return i.this.arX.a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                com.kwad.components.core.webview.tachikoma.d.e b = com.kwad.components.core.webview.tachikoma.d.e.b(bVar);
                b.show(yM.getFragmentManager(), "");
                i.asl.put(Integer.valueOf(lVar.getDialogId()), new WeakReference(b));
            }

            @Override // com.kwad.sdk.components.r
            public final void b(l lVar) {
                WeakReference weakReference = (WeakReference) i.asl.get(Integer.valueOf(lVar.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((com.kwad.components.core.webview.tachikoma.d.e) weakReference.get()).dismiss();
            }

            @Override // com.kwad.sdk.components.r
            public final void a(n nVar) {
                /*
                    this = this;
                    com.kwad.components.core.webview.tachikoma.i r0 = com.kwad.components.core.webview.tachikoma.i.this
                    android.app.Activity r0 = com.kwad.components.core.webview.tachikoma.i.f(r0)
                    if (r0 == 0) goto L11
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r1 = com.kwad.sdk.core.c.b.getCurrentActivity()
                    if (r0 == r1) goto L18
                L11:
                    com.kwad.sdk.core.c.b.LQ()
                    android.app.Activity r0 = com.kwad.sdk.core.c.b.getCurrentActivity()
                L18:
                    r1 = 0
                    if (r0 != 0) goto L21
                    java.lang.String r0 = "no host activity"
                    r8.callbackPageStatus(r1, r0)
                    return
                L21:
                    android.content.Intent r2 = r8.getIntent()
                    java.lang.String r3 = r8.getTemplateString()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    java.lang.Class<com.kwad.sdk.api.proxy.app.FeedDownloadActivity> r4 = com.kwad.sdk.api.proxy.app.FeedDownloadActivity.class
                    if (r3 == 0) goto L62
                    java.lang.String r3 = r8.getViewKey()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto L3c
                    goto L62
                L3c:
                    java.lang.String r3 = r8.getClassName()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Lb9
                    java.lang.String r3 = r8.getClassName()     // Catch: java.lang.ClassNotFoundException -> L59
                    java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L59
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                    goto Lb9
                L59:
                    r0 = move-exception
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                L62:
                    java.lang.Class<com.kwad.components.core.s.a.a> r3 = com.kwad.components.core.s.a.a.class
                    com.kwad.sdk.service.c.putComponentProxy(r4, r3)
                    int r3 = com.kwad.components.core.s.a.a.wv()
                    java.lang.String r5 = "native_intent"
                    com.kwad.components.core.s.a.a.a(r3, r5, r8)
                    com.kwad.components.core.webview.tachikoma.i r5 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r5 = com.kwad.components.core.webview.tachikoma.i.g(r5)
                    if (r5 == 0) goto L8b
                    com.kwad.components.core.c.f r5 = com.kwad.components.core.c.f.oE()
                    com.kwad.components.core.webview.tachikoma.i r6 = com.kwad.components.core.webview.tachikoma.i.this
                    com.kwad.sdk.core.response.model.AdResultData r6 = com.kwad.components.core.webview.tachikoma.i.g(r6)
                    int r5 = r5.l(r6)
                    java.lang.String r6 = "ad_result_cache_idx"
                    r2.putExtra(r6, r5)
                L8b:
                    java.lang.String r5 = r8.getTemplateString()
                    boolean r5 = android.text.TextUtils.isEmpty(r5)
                    if (r5 != 0) goto L9f
                    java.lang.String r5 = "tk_style_template"
                    java.lang.String r6 = r8.getTemplateString()
                    r2.putExtra(r5, r6)
                    goto Lad
                L9f:
                    java.lang.String r5 = r8.getViewKey()
                    com.kwad.components.core.webview.tachikoma.i$4$2 r6 = new com.kwad.components.core.webview.tachikoma.i$4$2
                    r6.<init>()
                    java.lang.String r5 = "tk_view_holder"
                    com.kwad.components.core.s.a.a.a(r3, r5, r6)
                Lad:
                    java.lang.String r5 = "tk_id"
                    r2.putExtra(r5, r3)
                    com.kwad.components.core.webview.tachikoma.i r3 = com.kwad.components.core.webview.tachikoma.i.this
                    android.content.Context r3 = r3.mContext
                    r2.setClass(r3, r4)
                Lb9:
                    java.lang.String r3 = r8.getUrl()
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto Le5
                    java.lang.String r3 = r8.getUrl()
                    android.net.Uri r3 = android.net.Uri.parse(r3)
                    r2.setData(r3)
                    java.lang.String r3 = "adCacheId"
                    int r3 = r2.getIntExtra(r3, r1)
                    if (r3 <= 0) goto Le5
                    com.kwad.sdk.core.response.model.AdResultData r3 = com.kwad.components.core.offline.a.f.a.a.bf(r3)
                    com.kwad.sdk.core.response.model.AdTemplate r3 = com.kwad.sdk.core.response.b.c.r(r3)
                    com.kwad.components.core.proxy.launchdialog.e r4 = com.kwad.components.core.proxy.launchdialog.e.vI()
                    r4.aW(r3)
                Le5:
                    r0.startActivity(r2)     // Catch: java.lang.Throwable -> Lee
                    r0 = 1
                    r2 = 0
                    r8.callbackPageStatus(r0, r2)     // Catch: java.lang.Throwable -> Lee
                    return
                Lee:
                    r0 = move-exception
                    com.kwad.sdk.core.d.c.printStackTraceOnly(r0)
                    java.lang.String r0 = r0.getMessage()
                    r8.callbackPageStatus(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.webview.tachikoma.i.AnonymousClass4.a(com.kwad.sdk.components.n):void");
            }
        };
        this.asE = new com.kwad.sdk.components.k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bM(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return i.this.bf(adTemplate);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                    return null;
                }
            }

            @Override // com.kwad.sdk.components.k
            public final com.kwad.sdk.components.j bX(int i3) {
                return i.this.bf(com.kwad.sdk.core.response.b.c.r(com.kwad.components.core.offline.a.f.a.a.bf(i3)));
            }
        };
        this.asF = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + i.this.arT.getTkTemplateId());
                i.this.zh();
                i.a(i.this, true);
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.asG = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                i.b(i.this, true);
                com.kwad.sdk.core.d.c.d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + i.this.arT.getTkTemplateId());
                i.this.c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.jL = new m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            private void e(double d) {
                i.this.An.atW = false;
                i.this.An.aiB = false;
                i.this.An.qT = (int) ((d / 1000.0d) + 0.5d);
                kl();
            }

            private void kl() {
                if (i.this.arY == null || i.this.An == null) {
                    return;
                }
                i.this.arY.a(i.this.An);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                i.this.An.aiB = true;
                i.this.An.atW = false;
                i.this.An.qT = com.kwad.sdk.core.response.b.a.N(com.kwad.sdk.core.response.b.e.eM(i.this.za()));
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i3, int i22) {
                i.this.An.atW = true;
                i.this.An.aiB = false;
                kl();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j2, long j22) {
                e(j22);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                e(0.0d);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPreparing() {
                e(0.0d);
            }
        };
        this.mContext = context;
        this.asm = i;
        this.An = new z();
        this.asn = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final TKRenderFailReason tKRenderFailReason) {
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.i.9
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (i.this.ash) {
                    return;
                }
                i.c(i.this, true);
                i.this.arT.a(tKRenderFailReason);
                com.kwad.components.core.e.e.g.qw().b(i.this);
                com.kwad.components.core.innerEc.a.h.rj().b(i.this);
                com.kwad.components.core.webview.tachikoma.e.c.zF().u(i.this.asp, i.this.asq);
                com.kwad.components.core.webview.tachikoma.e.b.zD().b(i.this.asu, i.this.asp, i.this.asq);
            }
        });
    }

    private void c(final com.kwad.sdk.components.t tVar) {
        com.kwad.components.core.e.d.d dVar = za() != null ? new com.kwad.components.core.e.d.d(za()) : null;
        this.arT.a(tVar, this.ass);
        a(tVar, new com.kwad.components.core.webview.jshandler.q());
        a(tVar, new com.kwad.components.core.webview.jshandler.r());
        com.kwad.components.core.webview.tachikoma.b.s sVar = new com.kwad.components.core.webview.tachikoma.b.s();
        sVar.a(new s.a() { // from class: com.kwad.components.core.webview.tachikoma.i.27
            @Override // com.kwad.components.core.webview.tachikoma.b.s.a
            public final void a(com.kwad.components.core.webview.tachikoma.c.t tVar2) {
                if (TextUtils.isEmpty(tVar2.message)) {
                    return;
                }
                com.kwad.sdk.utils.ae.d(i.this.mContext, tVar2.message, 0L);
            }
        });
        a(tVar, sVar);
        a(tVar, c(this.ass));
        a(tVar, new com.kwad.sdk.core.webview.d.a());
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.f());
        a(tVar, new x());
        if (pl()) {
            com.kwad.components.core.webview.jshandler.z zVar = new com.kwad.components.core.webview.jshandler.z(this.ass, dVar, this);
            if (!this.asp.equals(com.kwad.sdk.core.response.b.b.dB(this.ass.getAdTemplate()))) {
                com.kwad.components.core.e.e.g.qw().a(this);
            }
            a(tVar, zVar);
        } else {
            a(tVar, new ac(this.ass, dVar, this, (byte) 0));
        }
        a(tVar, new ab(this.ass));
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.k());
        a(tVar, new ar(this.mContext, za()));
        a(tVar, new bd(this.ass, new bd.a() { // from class: com.kwad.components.core.webview.tachikoma.i.28
            @Override // com.kwad.components.core.webview.jshandler.bd.a
            public final void f(AdTemplate adTemplate) {
                try {
                    i.this.ass.Pk().remove(0);
                    i.this.ass.Pk().add(adTemplate);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(adTemplate);
                    AdResultData adResultData = new AdResultData();
                    adResultData.setAdTemplateList(arrayList);
                    adResultData.llsid = adTemplate.llsid;
                    i.this.mAdResultData = adResultData;
                    i iVar = i.this;
                    iVar.arT.f(com.kwad.sdk.core.response.b.c.r(iVar.mAdResultData));
                    if (i.this.arX != null) {
                        com.kwad.components.core.offline.a.f.a.a.a(i.this.arX.getUniqId(), i.this.mAdResultData);
                    }
                    i.this.asa.setApkDownloadHelper(new com.kwad.components.core.e.d.d(adTemplate));
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }
        }));
        a(tVar, new com.kwad.components.core.webview.jshandler.as(new as.b() { // from class: com.kwad.components.core.webview.tachikoma.i.29
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar) {
                if (aVar.status != 2 || !i.this.asr) {
                    if (aVar.status == 0) {
                        i.this.c(TKRenderFailReason.RENDER_ERROR);
                        i.this.bL(aVar.errorMsg);
                        return;
                    }
                    return;
                }
                try {
                    i.this.asw = SystemClock.elapsedRealtime();
                    i iVar = i.this;
                    iVar.asy = iVar.asw;
                    i iVar2 = i.this;
                    iVar2.asx = iVar2.asw - i.this.asj;
                    com.kwad.sdk.core.d.c.d("WebCardPageStatusHandler", "registerTKContext");
                    com.kwad.components.core.t.k.a(Integer.valueOf(i.this.asu), tVar, i.this.alf, i.this.JD, i.this.alg, i.this.asw);
                    i.this.a(tVar);
                    com.kwad.components.core.webview.tachikoma.e.b.zD().ce(i.this.asu);
                } catch (Exception e) {
                    com.kwad.components.core.t.k.c(Integer.valueOf(i.this.asu));
                    i.this.c(TKRenderFailReason.RENDER_ERROR);
                    i.this.bL(e.getMessage());
                }
            }
        }));
        ay ayVar = new ay();
        this.arZ = ayVar;
        a(tVar, ayVar);
        p pVar = new p();
        this.arY = pVar;
        a(tVar, pVar);
        this.arT.a(this.arY);
        if (za() != null && com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(za()))) {
            final com.kwad.components.core.webview.tachikoma.b.l lVar = new com.kwad.components.core.webview.tachikoma.b.l();
            a(tVar, lVar);
            this.anX = new com.kwad.sdk.core.download.d(za()) { // from class: com.kwad.components.core.webview.tachikoma.i.30
                @Override // com.kwad.sdk.core.download.d, com.kwad.sdk.core.download.c
                public final void b(String str, String str2, com.kwad.sdk.core.download.e eVar) {
                    super.b(str, str2, eVar);
                    com.kwad.components.core.webview.tachikoma.c.b bVar = new com.kwad.components.core.webview.tachikoma.c.b();
                    bVar.atD = 1;
                    lVar.a(bVar);
                }
            };
            com.kwad.sdk.core.download.b.Lt().a(this.anX, za());
        }
        com.kwad.components.core.webview.tachikoma.b.t tVar2 = new com.kwad.components.core.webview.tachikoma.b.t();
        tVar2.a(new t.a() { // from class: com.kwad.components.core.webview.tachikoma.i.31
            @Override // com.kwad.components.core.webview.tachikoma.b.t.a
            public final void b(u uVar) {
                i.this.arT.a(uVar);
            }
        });
        a(tVar, tVar2);
        v vVar = new v();
        vVar.a(new v.a() { // from class: com.kwad.components.core.webview.tachikoma.i.32
            @Override // com.kwad.components.core.webview.tachikoma.b.v.a
            public final void b(com.kwad.components.core.webview.tachikoma.c.n nVar) {
                i.this.arT.a(nVar);
            }
        });
        a(tVar, vVar);
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.r() { // from class: com.kwad.components.core.webview.tachikoma.i.33
            @Override // com.kwad.components.core.webview.tachikoma.b.r
            public final void a(com.kwad.components.core.webview.tachikoma.c.s sVar2) {
                super.a(sVar2);
                Activity yM = i.this.yM();
                if (yM == null) {
                    com.kwad.sdk.core.c.b.LQ();
                    yM = com.kwad.sdk.core.c.b.getCurrentActivity();
                }
                if (yM == null || yM.isFinishing()) {
                    return;
                }
                if (i.this.arS != null) {
                    i.this.arS.dismiss();
                }
                e.b bVar = new e.b();
                bVar.a(i.this.mAdResultData);
                bVar.bN(sVar2.templateId);
                i.this.arS = com.kwad.components.core.webview.tachikoma.d.e.b(bVar);
                i.this.arS.show(yM.getFragmentManager(), "");
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.c() { // from class: com.kwad.components.core.webview.tachikoma.i.35
            @Override // com.kwad.components.core.webview.tachikoma.b.c
            public final void ko() {
                super.ko();
                if (i.this.arS != null) {
                    i.this.arS.dismiss();
                }
                j jVar = i.this.arT;
                if (jVar != null) {
                    jVar.aA();
                }
            }
        });
        a(tVar, new aa(new com.kwad.sdk.core.webview.d.a.b() { // from class: com.kwad.components.core.webview.tachikoma.i.36
            @Override // com.kwad.sdk.core.webview.d.a.b
            public final void b(WebCloseStatus webCloseStatus) {
                i.this.arT.a(webCloseStatus);
            }
        }));
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.d() { // from class: com.kwad.components.core.webview.tachikoma.i.37
            @Override // com.kwad.components.core.webview.tachikoma.b.d
            public final void a(com.kwad.components.core.webview.tachikoma.c.g gVar) {
                int i = gVar.aoJ;
                AdTemplate a2 = i >= 0 ? com.kwad.sdk.core.response.b.c.a(com.kwad.components.core.offline.a.f.a.a.bf(i), gVar.ON) : null;
                if (a2 == null) {
                    a2 = i.this.za();
                }
                com.kwad.components.core.p.a.vK().a(gVar.actionType, a2, gVar.Qk);
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.j() { // from class: com.kwad.components.core.webview.tachikoma.i.38
            @Override // com.kwad.components.core.webview.tachikoma.b.j
            public final void a(com.kwad.components.core.webview.tachikoma.c.o oVar) {
                super.a(oVar);
                AdWebViewActivityProxy.launch(i.this.mContext, new AdWebViewActivityProxy.a.C0726a().aW(oVar.title).aX(oVar.url).aS(!oVar.atP).q(i.this.mAdResultData).tZ());
            }
        });
        a(tVar, new com.kwad.components.core.webview.tachikoma.b.a(za()));
        a(tVar, new com.kwad.components.core.webview.tachikoma.a(za()));
        a(this.ass, dVar, tVar, this.arT.getTKContainer());
        a(tVar, new com.kwad.components.core.webview.jshandler.a.f(this.mContext));
        a(tVar, new com.kwad.components.core.webview.jshandler.a.d(this.mContext));
        a(tVar, new com.kwad.components.core.webview.jshandler.a.a());
        a(tVar, new com.kwad.components.core.webview.jshandler.a.e(this.mContext));
        aw awVar = new aw();
        this.anW = awVar;
        a(tVar, awVar);
    }

    public final Object a(String str, String str2, com.kwad.sdk.components.m mVar) {
        o oVar = this.ast;
        if (oVar != null) {
            return oVar.b(str, str2, mVar);
        }
        return null;
    }

    public final void a(com.kwad.sdk.core.webview.c.g gVar) {
        this.arU = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TKDownloadListener tKDownloadListener) {
        StyleTemplate yY = yY();
        if (yY == null) {
            tKDownloadListener.onFailed("no template");
            return;
        }
        if (!isLocalDebugEnable()) {
            String o = h.yJ().o(yY.templateId, yY.templateVersionCode);
            if (!TextUtils.isEmpty(o) && !isLocalDebugEnable()) {
                yY.jsStr = o;
                yY.tkSouce = 4;
                com.kwad.sdk.core.d.c.d("TKLoadController", "使用TK模板缓存");
                tKDownloadListener.onSuccess(yY);
                return;
            }
        }
        this.arV.loadTkFileByTemplateId(this.mContext, yY.templateId, yY.templateMd5, yY.templateUrl, yY.templateVersionCode, tKDownloadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(StyleTemplate styleTemplate, a aVar) {
        this.aki = styleTemplate;
        com.kwad.sdk.core.d.c.w("TKLoadController", "addTKView mTKPlugin.getState(): " + this.arV.getState());
        if (this.arV.getState() == ITkOfflineCompo.TKState.SO_FAIL) {
            bK(TKPerformMsg.ERROR_REASON.KSAD_TK_SO_FAIL);
            if (aVar != null) {
                aVar.onFailed();
                return;
            }
            return;
        }
        com.kwad.sdk.core.d.c.w("TKLoadController", "addTKView TextUtils.isEmpty(styleTemplate.jsStr) " + TextUtils.isEmpty(styleTemplate.jsStr));
        if (TextUtils.isEmpty(styleTemplate.jsStr)) {
            bL(TKPerformMsg.ERROR_REASON.KSAD_TK_NO_TEMPLATE);
            if (aVar != null) {
                aVar.onFailed();
                return;
            }
            return;
        }
        try {
            com.kwad.sdk.core.d.c.w("TKLoadController", "addTKView isReuseTKContext: " + this.asr);
            if (this.asr) {
                b(styleTemplate, aVar);
            } else {
                c(styleTemplate, aVar);
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
            m(th);
            if (aVar != null) {
                aVar.onFailed();
            }
        }
    }

    private static void a(com.kwad.sdk.components.t tVar, com.kwad.sdk.core.webview.c.a aVar) {
        tVar.c(aVar);
    }

    public final void a(String str, Object obj) {
        zi().put(str, obj);
    }

    @Override // com.kwad.sdk.core.webview.d.a.a
    public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
        j jVar = this.arT;
        if (jVar != null) {
            jVar.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(al.a aVar) {
        FrameLayout tKContainer = this.arT.getTKContainer();
        if (tKContainer != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tKContainer.getLayoutParams();
            layoutParams.height = com.kwad.sdk.c.a.a.a(this.mContext, aVar.height);
            layoutParams.leftMargin = com.kwad.sdk.c.a.a.a(this.mContext, aVar.leftMargin);
            layoutParams.rightMargin = com.kwad.sdk.c.a.a.a(this.mContext, aVar.rightMargin);
            layoutParams.bottomMargin = com.kwad.sdk.c.a.a.a(this.mContext, aVar.bottomMargin);
            layoutParams.width = -1;
            tKContainer.setLayoutParams(layoutParams);
        }
    }

    public am c(com.kwad.sdk.core.webview.b bVar) {
        return new am(bVar);
    }
}
