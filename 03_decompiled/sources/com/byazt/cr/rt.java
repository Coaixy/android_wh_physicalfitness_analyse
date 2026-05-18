package com.byazt.cr;

import com.byazt.qc.SSWebView;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 1389})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class rt extends com.byazt.se.eb<JSONObject, JSONObject> {
    public String ix;
    public com.byazt.hv.mp l;
    public SSWebView st;

    public rt(SSWebView sSWebView, String str, com.byazt.hv.mp mpVar) {
        this.st = sSWebView;
        this.ix = str;
        this.l = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, SSWebView sSWebView, com.byazt.hv.mp mpVar) {
        iyVar.st("closeWebview", (com.byazt.se.eb<?, ?>) new rt(sSWebView, "closeWebview", mpVar));
        iyVar.st("makeVisible", (com.byazt.se.eb<?, ?>) new rt(sSWebView, "makeVisible", mpVar));
        iyVar.st("getCurrentVisibleState", (com.byazt.se.eb<?, ?>) new rt(sSWebView, "getCurrentVisibleState", mpVar));
        iyVar.st("changeSize", (com.byazt.se.eb<?, ?>) new rt(sSWebView, "changeSize", mpVar));
        iyVar.st("changeFrame", (com.byazt.se.eb<?, ?>) new rt(sSWebView, "changeFrame", mpVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ec, code lost:
    
        return r10;
     */
    @Override // com.byazt.se.eb
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject st(@androidx.annotation.NonNull org.json.JSONObject r9, @androidx.annotation.NonNull com.byazt.se.re r10) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cr.rt.st(org.json.JSONObject, com.byazt.se.re):org.json.JSONObject");
    }
}
