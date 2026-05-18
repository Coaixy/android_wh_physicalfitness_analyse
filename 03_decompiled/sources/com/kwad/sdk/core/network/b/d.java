package com.kwad.sdk.core.network.b;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.i;
import com.kwad.sdk.core.network.j;
import com.kwad.sdk.core.network.k;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements b {
    private static boolean aTG = true;
    public static double aTH = 1.0d;
    private static volatile boolean aTL = false;
    private static String aTM = "";
    private long aTI = -1;
    private long aTJ = -1;
    private long aTK = -1;
    private j aTN = new j();

    public d() {
        aTH = new Random().nextDouble();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: MA, reason: merged with bridge method [inline-methods] */
    public d Ms() {
        if (aC(this.aTN.aSR)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.aTI = elapsedRealtime;
            j jVar = this.aTN;
            jVar.aSL = elapsedRealtime - jVar.aSR;
            if (aC(jVar.aSJ)) {
                j jVar2 = this.aTN;
                jVar2.aSK = jVar2.aSL - jVar2.aSJ;
            }
            eW("info.request_create_cost:" + this.aTN.aSL);
            eW("info.requestAddParamsCost:" + this.aTN.aSK);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: MB, reason: merged with bridge method [inline-methods] */
    public d Mu() {
        if (aC(this.aTJ)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.aTK = elapsedRealtime;
            this.aTN.aSW = elapsedRealtime - this.aTJ;
            eW("info.response_parse_cost:" + this.aTN.aSW);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: MC, reason: merged with bridge method [inline-methods] */
    public d Mv() {
        if (aC(this.aTK)) {
            this.aTN.aTd = SystemClock.elapsedRealtime() - this.aTK;
            MD();
            eW("info.response_done_cost:" + this.aTN.aTd);
        }
        return this;
    }

    private void MD() {
        j jVar = this.aTN;
        if (jVar == null || jVar.aTc != 1 || aF(jVar.aTd)) {
            return;
        }
        this.aTN.aTd = -1L;
    }

    private d ME() {
        this.aTN.aTg = (int) com.kwad.sdk.ip.direct.a.QX();
        this.aTN.aTh = (int) com.kwad.sdk.ip.direct.a.QY();
        this.aTN.aTi = (int) com.kwad.sdk.ip.direct.a.QZ();
        return this;
    }

    private void MF() {
        i c = c(this.aTN);
        k kVar = (k) ServiceProvider.get(k.class);
        if (kVar != null) {
            kVar.a(c);
        }
        com.kwad.sdk.core.d.c.d("NetworkMonitorRecorder", "reportError" + c.toJson().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: Mx, reason: merged with bridge method [inline-methods] */
    public d Mp() {
        this.aTN.aSR = SystemClock.elapsedRealtime();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: My, reason: merged with bridge method [inline-methods] */
    public d Mq() {
        this.aTJ = SystemClock.elapsedRealtime();
        eW("this.responseReceiveTime:" + this.aTJ);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: Mz, reason: merged with bridge method [inline-methods] */
    public d Mr() {
        if (aC(this.aTI) && aC(this.aTJ)) {
            this.aTN.aSY = this.aTJ - this.aTI;
            eW("info.waiting_response_cost:" + this.aTN.aSY);
        }
        return this;
    }

    private static boolean aC(long j) {
        return j != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: aD, reason: merged with bridge method [inline-methods] */
    public d aB(long j) {
        this.aTN.aSX = j;
        eW("responseSize:" + j);
        return this;
    }

    private d aE(long j) {
        this.aTN.aSZ = j;
        eW("totalCost:" + j);
        return this;
    }

    private static boolean aF(long j) {
        return j >= 50;
    }

    private static boolean c(@NonNull i iVar) {
        if (TextUtils.isEmpty(iVar.url)) {
            return true;
        }
        String lowerCase = iVar.url.toLowerCase();
        return lowerCase.contains("beta") || lowerCase.contains("test") || lowerCase.contains("staging");
    }

    private static void eW(String str) {
        if (aTG) {
            com.kwad.sdk.core.d.c.d("NetworkMonitorRecorder", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: eX, reason: merged with bridge method [inline-methods] */
    public d eR(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.aTN.url = str;
        if (str.contains("?")) {
            String[] split = str.split("\\?");
            if (split.length > 0) {
                str = split[0];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            eW("url:" + str);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: eY, reason: merged with bridge method [inline-methods] */
    public d eS(String str) {
        try {
            this.aTN.host = Uri.parse(str).getHost();
            eW("host:" + this.aTN.host);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.e("NetworkMonitorRecorder", Log.getStackTraceString(e));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: eZ, reason: merged with bridge method [inline-methods] */
    public d eT(String str) {
        this.aTN.errorMsg = str;
        eW(str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: er, reason: merged with bridge method [inline-methods] */
    public d en(int i) {
        this.aTN.httpCode = i;
        eW("http_code:" + i);
        return this;
    }

    private d es(int i) {
        this.aTN.aTc = i;
        eW("hasData:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: et, reason: merged with bridge method [inline-methods] */
    public d ep(int i) {
        this.aTN.result = i;
        eW("result:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: fa, reason: merged with bridge method [inline-methods] */
    public d eU(String str) {
        this.aTN.aSH = str;
        eW("reqType:" + str);
        fc(com.kwad.sdk.ip.direct.a.QW());
        ME();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.b.b
    /* renamed from: fb, reason: merged with bridge method [inline-methods] */
    public d eV(String str) {
        this.aTN.aTb = str;
        eW("requestId:" + str);
        return this;
    }

    private d fc(String str) {
        this.aTN.aTe = str;
        return this;
    }

    @Override // com.kwad.sdk.core.network.b.b
    public final b Mt() {
        if (aC(this.aTN.aSR)) {
            this.aTN.aSJ = SystemClock.elapsedRealtime() - this.aTN.aSR;
            eW("info.request_prepare_cost:" + this.aTN.aSJ);
        }
        return this;
    }

    @Override // com.kwad.sdk.core.network.b.b
    public final /* synthetic */ b eo(int i) {
        return es(1);
    }

    @Override // com.kwad.sdk.core.network.b.b
    public final b eq(int i) {
        j jVar = this.aTN;
        jVar.aTf = i;
        if (i != 0) {
            jVar.aSI = 1;
        }
        return this;
    }

    @Override // com.kwad.sdk.core.network.b.b
    public final void report() {
        if (c((i) this.aTN)) {
            return;
        }
        if (this.aTN.httpCode != 200) {
            MF();
            return;
        }
        long elapsedRealtime = aC(this.aTN.aSR) ? SystemClock.elapsedRealtime() - this.aTN.aSR : -1L;
        aE(elapsedRealtime);
        if (elapsedRealtime > 30000 || elapsedRealtime <= -1) {
            return;
        }
        k kVar = (k) ServiceProvider.get(k.class);
        if (kVar != null) {
            kVar.a(this.aTN);
        }
        eW("report normal" + this.aTN.toString());
    }

    private static i c(j jVar) {
        i iVar = new i();
        iVar.errorMsg = jVar.errorMsg;
        iVar.host = jVar.host;
        iVar.httpCode = jVar.httpCode;
        iVar.aSH = jVar.aSH;
        iVar.url = jVar.url;
        iVar.aSI = jVar.aSI;
        return iVar;
    }
}
