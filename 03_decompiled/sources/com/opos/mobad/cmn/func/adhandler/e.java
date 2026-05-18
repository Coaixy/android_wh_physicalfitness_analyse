package com.opos.mobad.cmn.func.adhandler;

import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.opos.mobad.cmn.func.adhandler.b;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.service.f.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.b f8127a;
    private String b;
    private AdItemData c;
    private MaterialData d;
    private int[] g;
    private boolean h;
    private long i = -1;
    private Map<String, String> e = new HashMap();
    private com.opos.mobad.service.f.b f = com.opos.mobad.service.f.c.a();

    public e(com.opos.mobad.b bVar, String str, AdItemData adItemData) {
        this.f8127a = bVar;
        this.b = str;
        this.c = adItemData;
        this.d = adItemData.i().get(0);
    }

    private e b() {
        String r = this.d.r();
        if (TextUtils.isEmpty(r)) {
            return this;
        }
        this.e.put("dlChannel", r);
        return this;
    }

    private e c() {
        this.e.put("jumpRet", "1");
        return this;
    }

    private e d() {
        this.e.put("jumpRet", "0");
        return this;
    }

    private e e() {
        this.e.put("jumpRet", "2");
        return this;
    }

    private e f() {
        com.opos.mobad.cmn.func.b.e.b(this.e);
        return this;
    }

    private e g() {
        com.opos.mobad.cmn.func.b.e.d(this.e);
        return this;
    }

    private e h() {
        com.opos.mobad.cmn.func.b.e.a(this.e);
        return this;
    }

    private e i() {
        com.opos.mobad.cmn.func.b.e.c(this.e);
        return this;
    }

    private e j() {
        com.opos.mobad.cmn.func.b.e.a(this.e, this.d);
        return this;
    }

    public e a(float f) {
        com.opos.mobad.cmn.func.b.a.a.a(this.e, f);
        return this;
    }

    private e d(int i) {
        d();
        this.e.put("rsCode", String.valueOf(i));
        return this;
    }

    public e a(int i) {
        com.opos.mobad.cmn.func.b.a.a.a(this.e, "viewVisibility", String.valueOf(i));
        return this;
    }

    public e b(float f) {
        com.opos.mobad.cmn.func.b.a.a.b(this.e, f);
        return this;
    }

    public e c(int i) {
        this.e.put("endTmType", String.valueOf(i));
        return this;
    }

    private e d(boolean z) {
        this.f.a(z ? "1" : "0");
        return this;
    }

    public e a(long j) {
        if (j <= 0) {
            return this;
        }
        com.opos.mobad.cmn.func.b.e.a(this.e, j, this.d.s());
        this.f.a(j);
        this.i = j;
        return this;
    }

    public e b(int i) {
        this.e.put("clientTemplateId", String.valueOf(i));
        return this;
    }

    public e c(boolean z) {
        Map<String, String> map;
        String str;
        if (z) {
            map = this.e;
            str = "2";
        } else {
            map = this.e;
            str = "1";
        }
        map.put("clickState", str);
        return this;
    }

    public e a(View view) {
        if (view == null) {
            return this;
        }
        com.opos.mobad.cmn.func.b.e.a(view, this.e);
        this.f.a(com.opos.cmn.an.h.f.a.b(this.f8127a.b(), view.getWidth()), com.opos.cmn.an.h.f.a.b(this.f8127a.b(), view.getHeight()));
        return this;
    }

    public e b(Map<String, String> map) {
        if (map.containsKey("nativeCoordinate")) {
            com.opos.mobad.cmn.func.b.a.a.a(this.e, "nativeCoordinate", map.get("nativeCoordinate"));
        }
        return this;
    }

    public e a(com.opos.mobad.cmn.func.b.a aVar, int[] iArr) {
        Map<String, String> map;
        String valueOf;
        String str;
        if (aVar == com.opos.mobad.cmn.func.b.a.SHAKE || aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_SHAKE) {
            this.f.a(b.a.SHAKE);
            this.f.b(iArr);
            com.opos.mobad.cmn.func.b.e.a(this.e, String.valueOf(this.d.d()), iArr);
            iArr = null;
        } else {
            if (aVar == com.opos.mobad.cmn.func.b.a.CLICK_BT || aVar == com.opos.mobad.cmn.func.b.a.LIGHT_INTERACTIVE || aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_INTERSTITIAL_RETAIN || aVar == com.opos.mobad.cmn.func.b.a.OUT_COUPONS) {
                this.f.a(b.a.BUTTON).a(iArr);
                if (aVar == com.opos.mobad.cmn.func.b.a.LIGHT_INTERACTIVE) {
                    map = this.e;
                    valueOf = String.valueOf(this.d.d());
                    str = "8";
                } else if (aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_INTERSTITIAL_RETAIN) {
                    map = this.e;
                    valueOf = String.valueOf(this.d.d());
                    str = "11";
                } else if (aVar == com.opos.mobad.cmn.func.b.a.OUT_COUPONS) {
                    map = this.e;
                    valueOf = String.valueOf(this.d.d());
                    str = "12";
                } else {
                    map = this.e;
                    valueOf = String.valueOf(this.d.d());
                    str = "1";
                }
            } else if (aVar == com.opos.mobad.cmn.func.b.a.NON_CLICK_BT) {
                this.f.a(b.a.EXTRA).a(iArr);
                map = this.e;
                valueOf = String.valueOf(this.d.G());
                str = "2";
            } else {
                str = "4";
                if (aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_CLICK_BT) {
                    this.f.a(b.a.FLOATLAYER_BUTTON).a(iArr);
                    map = this.e;
                    valueOf = String.valueOf(this.d.S());
                } else if (aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_NON_CLICK_BT) {
                    this.f.a(b.a.FLOATLAYER_EXTRA).a(iArr);
                    com.opos.mobad.cmn.func.b.e.a(this.e, "5", String.valueOf(this.d.T()));
                } else if (aVar == com.opos.mobad.cmn.func.b.a.VIDEO) {
                    this.f.a(b.a.VIDEO).a(iArr);
                    map = this.e;
                    valueOf = String.valueOf(this.d.H());
                    str = "3";
                } else if (aVar == com.opos.mobad.cmn.func.b.a.FORWARD) {
                    this.f.a(b.a.FORWARD);
                    com.opos.mobad.cmn.func.b.e.a(this.e, "9", String.valueOf(this.d.d()), "4");
                } else if (aVar == com.opos.mobad.cmn.func.b.a.TILT) {
                    this.f.a(b.a.TILT);
                    com.opos.mobad.cmn.func.b.e.a(this.e, "10", String.valueOf(this.d.d()), "5");
                }
            }
            com.opos.mobad.cmn.func.b.e.a(map, str, valueOf);
        }
        this.g = iArr;
        return this;
    }

    public e b(boolean z) {
        com.opos.mobad.cmn.func.b.e.b(this.e, z ? "1" : "2");
        return this;
    }

    private e a(b.EnumC0969b enumC0969b) {
        this.f.a(enumC0969b);
        return this;
    }

    private void b(b.e eVar) {
        MaterialData materialData = this.d;
        if (materialData != null && !TextUtils.isEmpty(materialData.ag())) {
            com.opos.mobad.cmn.func.b.a.a.a(this.e, "dpToken", this.d.ag());
            com.opos.mobad.cmn.func.adhandler.a.e eVar2 = eVar.f8120a.f;
            String str = eVar2 instanceof com.opos.mobad.cmn.func.adhandler.a.a.a ? ((com.opos.mobad.cmn.func.adhandler.a.a.a) eVar2).c : "";
            if (!TextUtils.isEmpty(str)) {
                com.opos.mobad.cmn.func.b.a.a.a(this.e, "dpRequestId", str);
            }
        }
        a(this, eVar);
        a(this, eVar.c);
        this.f.a(this.f8127a.b());
        this.e.put(NotificationCompat.CATEGORY_PROGRESS, String.valueOf(this.i));
        String str2 = this.e.get("evtType");
        com.opos.cmn.an.f.a.b("AdHandler_HandlerReporter", "report adClick " + eVar + ",evtType:" + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        str2.hashCode();
        switch (str2) {
            case "1":
                com.opos.mobad.cmn.func.b.e.a(this.f8127a, this.b, this.c, this.d, this.h, this.g, this.e);
                break;
            case "4":
                com.opos.mobad.cmn.func.b.e.b(this.f8127a, this.b, this.c, this.d, this.h, this.g, this.e);
                break;
            case "5":
                com.opos.mobad.cmn.func.b.e.c(this.f8127a, this.b, this.c, this.d, this.h, this.g, this.e);
                break;
            case "7":
                com.opos.mobad.cmn.func.b.e.a(this.f8127a, this.c, this.d, this.h, this.g, this.e);
                break;
            case "9":
                com.opos.mobad.cmn.func.b.e.d(this.f8127a, this.b, this.c, this.d, this.h, this.g, this.e);
                break;
            default:
                com.opos.cmn.an.f.a.a("", "report but error :" + str2);
                break;
        }
    }

    public e a(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f.a(list);
        }
        return this;
    }

    public e a(Map<String, String> map) {
        if (map.containsKey("template_interactive_mode")) {
            this.e.put("aInteractiveMode", map.get("template_interactive_mode"));
        }
        return this;
    }

    public e a(boolean z) {
        this.h = z;
        return this;
    }

    public com.opos.mobad.service.f.b a() {
        return this.f.a();
    }

    public void a(int i, String str) {
        com.opos.mobad.service.f.b a2;
        List<String> L;
        if (i == 101) {
            com.opos.mobad.cmn.func.b.e.b(this.f8127a, this.c, this.d);
            if (this.d.L() == null || this.d.L().size() <= 0) {
                return;
            }
            a2 = com.opos.mobad.service.f.c.a();
            L = this.d.L();
        } else if (i != 200) {
            if (i != 105) {
                if (i != 106) {
                    return;
                }
                com.opos.mobad.cmn.func.b.e.a(this.f8127a, this.c, this.d, str);
                return;
            } else {
                com.opos.mobad.cmn.func.b.e.c(this.f8127a, this.c, this.d);
                if (this.d.M() == null || this.d.M().size() <= 0) {
                    return;
                }
                a2 = com.opos.mobad.service.f.c.a();
                L = this.d.M();
            }
        } else {
            if (this.d.N() == null || this.d.N().size() <= 0) {
                return;
            }
            a2 = com.opos.mobad.service.f.c.a();
            L = this.d.N();
        }
        a2.a(L).a(this.f8127a.b());
    }

    public void a(b.e eVar) {
        b.c cVar;
        if (eVar == null || (cVar = eVar.b) == null) {
            com.opos.cmn.an.f.a.b("", "report but null");
        } else if (b.a(cVar.f8119a)) {
            b(eVar);
        } else {
            if (eVar.b.f8119a != 16) {
                return;
            }
            com.opos.mobad.cmn.func.b.e.a(this.f8127a, this.b, (eVar.c.b == 2 || this.c.L() == null) ? null : this.c.L().f8512a, eVar.c.b);
        }
    }

    private static void a(e eVar, b.c cVar) {
        b.EnumC0969b enumC0969b;
        int i = cVar.f8119a;
        if (i == 4 || i == 10) {
            enumC0969b = b.EnumC0969b.APP_HOME;
        } else if (i == 2 || i == 12) {
            enumC0969b = b.EnumC0969b.BROWSER;
        } else if (i == 3 || i == 13) {
            enumC0969b = b.EnumC0969b.WEB_VIEW;
        } else if (i == 5 || i == 9 || i == 20 || i == 11) {
            enumC0969b = b.EnumC0969b.DEEP_LINK;
        } else if (i == 7) {
            enumC0969b = b.EnumC0969b.DOWNLOADER;
        } else if (i == 1 || i == 18 || i == 17) {
            enumC0969b = b.EnumC0969b.MARKET;
        } else if (i == 6) {
            enumC0969b = b.EnumC0969b.INSTANT;
        } else {
            if (i != 8) {
                if (i == 19) {
                    enumC0969b = b.EnumC0969b.WECHAT_NATIVE_PAGE;
                }
                eVar.d(cVar.a());
            }
            enumC0969b = b.EnumC0969b.MINI_PROGRAM;
        }
        eVar.a(enumC0969b);
        eVar.d(cVar.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r6.c.f8119a != 10) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r6.a() != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0094, code lost:
    
        if (r0.a() != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.opos.mobad.cmn.func.adhandler.e r5, com.opos.mobad.cmn.func.adhandler.b.e r6) {
        /*
            java.lang.String r0 = "AdHandler_HandlerReporter"
            if (r6 == 0) goto La6
            com.opos.mobad.cmn.func.adhandler.b$c r1 = r6.b
            if (r1 != 0) goto La
            goto La6
        La:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "fillSTReportResult :"
            r1.append(r2)
            com.opos.mobad.cmn.func.adhandler.b$c r2 = r6.b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.opos.cmn.an.f.a.b(r0, r1)
            com.opos.mobad.cmn.func.adhandler.b$c r0 = r6.b
            int r1 = r0.f8119a
            r2 = 10
            switch(r1) {
                case 1: goto L4c;
                case 2: goto L5f;
                case 3: goto L5f;
                case 4: goto L42;
                case 5: goto L58;
                case 6: goto L5f;
                case 7: goto L46;
                case 8: goto L5f;
                case 9: goto L32;
                case 10: goto L42;
                case 11: goto L5f;
                case 12: goto L2a;
                case 13: goto L2a;
                case 14: goto L29;
                case 15: goto L29;
                case 16: goto L29;
                case 17: goto L4c;
                case 18: goto L4c;
                case 19: goto L5f;
                case 20: goto L32;
                default: goto L29;
            }
        L29:
            goto L62
        L2a:
            com.opos.mobad.cmn.func.adhandler.e r0 = r5.b()
            r0.i()
            goto L62
        L32:
            boolean r0 = r0.a()
            if (r0 == 0) goto L3c
        L38:
            r5.f()
            goto L62
        L3c:
            com.opos.mobad.cmn.func.adhandler.b$c r0 = r6.c
            int r0 = r0.f8119a
            if (r0 != r2) goto L38
        L42:
            r5.j()
            goto L62
        L46:
            boolean r0 = r6.b()
            if (r0 == 0) goto L54
        L4c:
            com.opos.mobad.cmn.func.adhandler.e r0 = r5.b()
            r0.g()
            goto L62
        L54:
            r5.h()
            goto L62
        L58:
            boolean r0 = r6.a()
            if (r0 == 0) goto L5f
            goto L38
        L5f:
            r5.g()
        L62:
            boolean r0 = r6.a()
            if (r0 == 0) goto L6c
        L68:
            r5.c()
            goto La5
        L6c:
            com.opos.mobad.cmn.func.adhandler.b$c r0 = r6.b
            int r1 = r0.f8119a
            r3 = 6
            if (r1 != r3) goto L7e
            int r3 = r0.b
            r4 = -3
            if (r3 != r4) goto L7e
            int r6 = r0.c
            r5.d(r6)
            goto La5
        L7e:
            r0 = 9
            if (r1 == r0) goto L8a
            com.opos.mobad.cmn.func.adhandler.b$c r0 = r6.c
            int r0 = r0.f8119a
            r1 = 20
            if (r0 != r1) goto L97
        L8a:
            com.opos.mobad.cmn.func.adhandler.b$c r0 = r6.c
            int r1 = r0.f8119a
            if (r1 != r2) goto L97
            boolean r0 = r0.a()
            if (r0 == 0) goto L97
            goto L68
        L97:
            com.opos.mobad.cmn.func.adhandler.b$c r6 = r6.b
            int r6 = r6.b
            r0 = -4
            if (r6 != r0) goto La2
            r5.e()
            goto La5
        La2:
            r5.d()
        La5:
            return
        La6:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r1 = "fillClickReportResult:"
            r5.append(r1)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.opos.cmn.an.f.a.b(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.adhandler.e.a(com.opos.mobad.cmn.func.adhandler.e, com.opos.mobad.cmn.func.adhandler.b$e):void");
    }
}
