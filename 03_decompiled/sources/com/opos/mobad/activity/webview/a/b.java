package com.opos.mobad.activity.webview.a;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.opos.cmn.biz.web.c.b.c;
import com.opos.cmn.func.a.a.d;
import com.opos.mobad.ad.e;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.e.d;
import java.util.StringTokenizer;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b extends com.opos.cmn.biz.web.c.b.b {
    private com.opos.mobad.activity.webview.b.b e;

    public b(Context context, c cVar, com.opos.mobad.activity.webview.b.b bVar) {
        super(context, cVar);
        this.e = bVar;
    }

    @JavascriptInterface
    public void actionDownloader(String str, String str2, String str3, String str4, int i) {
        actionDownloader(str, str2, str3, str4, i, null);
    }

    @JavascriptInterface
    public void addCallableName(String str, String str2) {
        com.opos.mobad.activity.webview.b.b bVar = this.e;
        if (bVar == null) {
            return;
        }
        bVar.e(str, str2);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "addCallableFunc: key = " + str + ", funcName = " + str2);
    }

    @JavascriptInterface
    public void closeWebview() {
        if (this.b) {
            com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (b.this.e != null) {
                            b.this.e.c();
                        }
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public int getApiVer() {
        int a2 = com.opos.mobad.activity.webview.a.a.a.a();
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getApiVer=" + a2);
        return a2;
    }

    @JavascriptInterface
    public String getDownloaderStatus(String str, String str2) {
        String str3 = "";
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    str3 = bVar.b(str, str2);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getDownloaderStatus url=" + str + ",pkgName:" + str2 + ",downloadStatus:" + str3);
        return str3;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public String getDuId() {
        String str = "";
        if (this.b) {
            try {
                str = com.opos.mobad.service.d.a.a().h();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MixAdJsEngine", "", e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getDuId=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @JavascriptInterface
    public String getGps() {
        String str = "";
        if (this.b) {
            try {
                JSONObject jSONObject = new JSONObject();
                double[] dArr = {0.0d, 0.0d};
                e.a c = com.opos.mobad.service.e.b.n().c();
                if (c != null) {
                    dArr[0] = c.a();
                    dArr[1] = c.b();
                }
                jSONObject.put("lt", String.valueOf(dArr[0]));
                jSONObject.put("lg", String.valueOf(dArr[1]));
                str = jSONObject.toString();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getGps=" + str);
        return str;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public String getGuId() {
        String str = "";
        if (this.b) {
            try {
                str = com.opos.mobad.service.d.a.a().i();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MixAdJsEngine", "", e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getGuId=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public String getImei() {
        String str = "";
        if (this.b) {
            try {
                a.C0965a l = com.opos.mobad.service.d.a.a().l();
                if (l != null) {
                    str = l.f8685a;
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getImei=" + str);
        return str;
    }

    @JavascriptInterface
    public String getInstantSdkVer() {
        String str = "";
        if (this.b) {
            try {
                str = d.a().b();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getInstantSdkVer=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @JavascriptInterface
    public String getInstantVer() {
        String str = "";
        if (this.b) {
            try {
                str = d.a().d();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getInstantVer=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public boolean getOUIDStatus() {
        boolean k;
        if (this.b) {
            try {
                k = com.opos.mobad.service.d.a.a().k();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MixAdJsEngine", "", e);
            }
            com.opos.cmn.an.f.a.b("MixAdJsEngine", "getOUIDStatus=" + k);
            return k;
        }
        k = false;
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getOUIDStatus=" + k);
        return k;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public int getOri() {
        int i;
        if (this.b) {
            try {
                i = com.opos.cmn.an.h.f.a.i(this.f7383a);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
            com.opos.cmn.an.f.a.b("MixAdJsEngine", "getOri=" + i);
            return i;
        }
        i = 0;
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getOri=" + i);
        return i;
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public String getOuId() {
        String str = "";
        if (this.b) {
            try {
                str = com.opos.mobad.service.d.a.a().g();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MixAdJsEngine", "", e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getOuId=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @JavascriptInterface
    public String getPosId() {
        String str = "";
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    str = bVar.e();
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getPosId=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str;
    }

    @JavascriptInterface
    public String getSdkInfo() {
        String str = "";
        if (this.b) {
            try {
                JSONObject jSONObject = new JSONObject();
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                jSONObject.put("verName", bVar != null ? bVar.b() : "");
                com.opos.mobad.activity.webview.b.b bVar2 = this.e;
                jSONObject.put("verCode", bVar2 != null ? bVar2.a() : 0);
                str = jSONObject.toString();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "getSdkInfo=" + str);
        return str;
    }

    @JavascriptInterface
    public void goBackOrFinish() {
        com.opos.mobad.activity.webview.b.b bVar = this.e;
        if (bVar == null) {
            return;
        }
        bVar.d();
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "goBackOrFinish");
    }

    @Override // com.opos.cmn.biz.web.c.b.b
    @JavascriptInterface
    public String hasPkgListInstalled(String str) {
        String str2 = "";
        if (this.b) {
            try {
                if (!com.opos.cmn.an.d.a.a(str) && 2 <= str.length()) {
                    com.opos.cmn.an.f.a.b("MixAdJsEngine", "pkgList=" + str);
                    String substring = str.substring(1, str.length() - 1);
                    if (substring.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        StringTokenizer stringTokenizer = new StringTokenizer(substring, ",");
                        while (stringTokenizer.hasMoreTokens()) {
                            String nextToken = stringTokenizer.nextToken();
                            if (!com.opos.cmn.an.d.a.a(nextToken)) {
                                jSONObject.put(nextToken, com.opos.cmn.an.h.d.a.d(this.f7383a, nextToken));
                            }
                        }
                        str2 = jSONObject.toString();
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("hasPkgListInstalled = ");
        sb.append(str2 != null ? str2 : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return str2;
    }

    @JavascriptInterface
    public boolean isSupportSensorType(String str) {
        com.opos.mobad.activity.webview.b.b bVar = this.e;
        if (bVar == null) {
            return false;
        }
        return bVar.a(str);
    }

    @JavascriptInterface
    public boolean launchAppHomePage(String str) {
        return launchAppHomePage(str, null);
    }

    @JavascriptInterface
    public boolean launchAppPage(String str) {
        return launchAppPage(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean launchBrowserViewPage(java.lang.String r5) {
        /*
            r4 = this;
            boolean r0 = r4.b
            java.lang.String r1 = "MixAdJsEngine"
            if (r0 == 0) goto L13
            android.content.Context r0 = r4.f7383a     // Catch: java.lang.Exception -> Ld
            boolean r0 = com.opos.mobad.activity.webview.a.a.a.a(r0, r5)     // Catch: java.lang.Exception -> Ld
            goto L14
        Ld:
            r0 = move-exception
            java.lang.String r2 = ""
            com.opos.cmn.an.f.a.a(r1, r2, r0)
        L13:
            r0 = 0
        L14:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "launchBrowserViewPage url="
            r2.append(r3)
            if (r5 == 0) goto L21
            goto L23
        L21:
            java.lang.String r5 = "null"
        L23:
            r2.append(r5)
            java.lang.String r5 = ",result="
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = r2.toString()
            com.opos.cmn.an.f.a.b(r1, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.activity.webview.a.b.launchBrowserViewPage(java.lang.String):boolean");
    }

    @JavascriptInterface
    public void launchInstant(String str, String str2, String str3, String str4, String str5) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.a(str, str5);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchInstant instantUrl=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
    }

    @JavascriptInterface
    public void launchMarketDLPage(String str, String str2, String str3, String str4, boolean z) {
        launchMarketDLPage(str, str2, str3, str4, z, null);
    }

    @JavascriptInterface
    public void launchMarketDLPageForTrack(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        launchMarketDLPageForTrack(str, str2, str3, str4, str5, str6, z, null);
    }

    @JavascriptInterface
    public void launchMarketDeeplinkDLApk(String str, String str2) {
        launchMarketDeeplinkDLApk(str, str2, null);
    }

    @JavascriptInterface
    public void launchMarketDeeplinkDLApkForSafe(String str, String str2) {
        launchMarketDeeplinkDLApkForSafe(str, str2, null);
    }

    @JavascriptInterface
    public boolean openMiniProgram(String str, String str2) {
        return openMiniProgram(str, str2, null);
    }

    @JavascriptInterface
    public void removeCallableName(String str) {
        com.opos.mobad.activity.webview.b.b bVar = this.e;
        if (bVar == null) {
            return;
        }
        bVar.d(str);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "removeCallableFunc: key = " + str);
    }

    @JavascriptInterface
    public void request(final String str, final String str2) {
        if (this.b) {
            com.opos.cmn.an.j.b.a(new Runnable() { // from class: com.opos.mobad.activity.webview.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.opos.cmn.func.a.a.b.a().a(((com.opos.cmn.biz.web.c.b.a) b.this).f7383a, new d.a().b(str).a(str2.getBytes()).a("POST").a());
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.b("MixAdJsEngine", "request fail", e);
                    }
                }
            });
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "request url=" + str + ",data:" + str2);
    }

    public void a() {
        this.e = null;
    }

    @JavascriptInterface
    public void actionDownloader(String str, String str2, String str3, String str4, int i, String str5) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.a(str, str2, str3, str4, i, str5);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "actionDownloader=" + str + "," + str2 + "," + i + "," + str5);
    }

    @JavascriptInterface
    public boolean launchAppHomePage(String str, String str2) {
        boolean z = false;
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    z = bVar.c(str, str2);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchAppHomePage pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(z);
        sb.append(",");
        sb.append(str2);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return z;
    }

    @JavascriptInterface
    public boolean launchAppPage(String str, String str2) {
        boolean z = false;
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    z = bVar.d(str, str2);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchAppPage url=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(z);
        sb.append(",");
        sb.append(str2);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
        return z;
    }

    @JavascriptInterface
    public void launchMarketDLPage(String str, String str2, String str3, String str4, boolean z, String str5) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.a(str, z, str5);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchMarketDLPage pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",exchange=");
        sb.append(z);
        sb.append(",");
        sb.append(str5);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
    }

    @JavascriptInterface
    public void launchMarketDLPageForTrack(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.a(str, z, str5, str6, str7);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchMarketDLPage pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",exchange=");
        sb.append(z);
        sb.append(",trackContent=");
        sb.append(str5);
        sb.append(",trackReference=");
        sb.append(str6);
        sb.append(",");
        sb.append(str7);
        com.opos.cmn.an.f.a.b("MixAdJsEngine", sb.toString());
    }

    @JavascriptInterface
    public void launchMarketDeeplinkDLApk(String str, String str2, String str3) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.b(str, str2, str3);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "launchMarketDeeplinkDLApk url=" + str + ",pkgName:" + str2 + "," + str3);
    }

    @JavascriptInterface
    public void launchMarketDeeplinkDLApkForSafe(String str, String str2, String str3) {
        if (this.b) {
            try {
                com.opos.mobad.activity.webview.b.b bVar = this.e;
                if (bVar != null) {
                    bVar.c(str, str2, str3);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MixAdJsEngine", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "launchMarketDeeplinkDLApkForSafe url=" + str + ",pkgName:" + str2 + "," + str3);
    }

    @JavascriptInterface
    public boolean openMiniProgram(String str, String str2, String str3) {
        boolean a2;
        if (this.b) {
            try {
                a2 = this.e.a(str, str2, str3);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MixAdJsEngine", "", e);
            }
            com.opos.cmn.an.f.a.b("MixAdJsEngine", "openMiniProgram=" + str + "," + str2 + "," + a2 + "," + str3);
            return a2;
        }
        a2 = false;
        com.opos.cmn.an.f.a.b("MixAdJsEngine", "openMiniProgram=" + str + "," + str2 + "," + a2 + "," + str3);
        return a2;
    }
}
