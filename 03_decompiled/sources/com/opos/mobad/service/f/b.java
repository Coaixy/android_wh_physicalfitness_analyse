package com.opos.mobad.service.f;

import android.content.Context;
import com.opos.cmn.biz.monitor.MonitorEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private a f8702a;
    private EnumC0969b b;
    private String c;
    private List<String> d;
    private int[] e;
    private long f = -1;
    private int g = 0;
    private int h = 0;
    private int[] i;

    /* renamed from: com.opos.mobad.service.f.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8703a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EnumC0969b.values().length];
            b = iArr;
            try {
                iArr[EnumC0969b.MARKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[EnumC0969b.WEB_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[EnumC0969b.BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EnumC0969b.INSTANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EnumC0969b.APP_HOME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EnumC0969b.DEEP_LINK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EnumC0969b.DOWNLOADER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[EnumC0969b.MINI_PROGRAM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[a.values().length];
            f8703a = iArr2;
            try {
                iArr2[a.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8703a[a.EXTRA.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8703a[a.FLOATLAYER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8703a[a.BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8703a[a.FLOATLAYER_BUTTON.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8703a[a.PENDANT.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8703a[a.SHAKE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8703a[a.FORWARD.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8703a[a.TILT.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public enum a {
        BUTTON,
        EXTRA,
        VIDEO,
        FLOATLAYER_BUTTON,
        FLOATLAYER_EXTRA,
        PENDANT,
        SHAKE,
        FORWARD,
        TILT
    }

    /* renamed from: com.opos.mobad.service.f.b$b, reason: collision with other inner class name */
    public enum EnumC0969b {
        APP_HOME,
        DEEP_LINK,
        WEB_VIEW,
        BROWSER,
        INSTANT,
        MARKET,
        DOWNLOADER,
        MINI_PROGRAM,
        WECHAT_NATIVE_PAGE
    }

    private MonitorEvent b() {
        MonitorEvent.d dVar;
        MonitorEvent.c cVar;
        MonitorEvent.b bVar = new MonitorEvent.b();
        a aVar = this.f8702a;
        if (aVar != null) {
            switch (AnonymousClass1.f8703a[aVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    bVar.a(MonitorEvent.a.EXTRA);
                    cVar = MonitorEvent.c.OTHER;
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    bVar.a(MonitorEvent.a.BTN);
                    cVar = MonitorEvent.c.CLICK_BUTTON;
                    break;
            }
            bVar.a(cVar);
        }
        EnumC0969b enumC0969b = this.b;
        if (enumC0969b != null) {
            switch (AnonymousClass1.b[enumC0969b.ordinal()]) {
                case 1:
                    dVar = MonitorEvent.d.APP_SHOP;
                    break;
                case 2:
                case 3:
                    dVar = MonitorEvent.d.WEB_URL;
                    break;
                case 4:
                    dVar = MonitorEvent.d.QA;
                    break;
                case 5:
                    dVar = MonitorEvent.d.APP_HOME;
                    break;
                case 6:
                    dVar = MonitorEvent.d.DEEP_LINK;
                    break;
                case 7:
                    dVar = MonitorEvent.d.DOWNLOADER;
                    break;
                case 8:
                    dVar = MonitorEvent.d.MINI_PROGRAM;
                    break;
            }
            bVar.a(dVar);
        }
        String str = this.c;
        if (str != null) {
            bVar.a(str);
        }
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 0) {
            bVar.a(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        long j = this.f;
        if (j >= 0) {
            bVar.a((int) j);
        }
        return bVar.a();
    }

    public b a() {
        return new b().a(this.f8702a).a(this.b).a(this.d).a(this.c).a(this.e).a(this.g, this.h).b(this.i);
    }

    public b a(int i, int i2) {
        this.g = i;
        this.h = i2;
        return this;
    }

    public b b(int[] iArr) {
        this.i = iArr;
        return this;
    }

    private String b(String str) {
        a aVar = a.SHAKE;
        a aVar2 = this.f8702a;
        String a2 = com.opos.mobad.service.f.a.a(str, "$itm$", aVar == aVar2 ? "2" : a.FORWARD == aVar2 ? "4" : a.TILT == aVar2 ? "6" : "1");
        int[] iArr = this.i;
        if (iArr != null && iArr.length == 3) {
            a2 = com.opos.mobad.service.f.a.a(com.opos.mobad.service.f.a.a(com.opos.mobad.service.f.a.a(a2, "$xma$", String.valueOf(iArr[0])), "$yma$", String.valueOf(this.i[1])), "$zma$", String.valueOf(this.i[2]));
        }
        return com.opos.mobad.service.f.a.a(com.opos.mobad.service.f.a.a(a2, "$acw$", String.valueOf(this.g)), "$ach$", String.valueOf(this.h));
    }

    public b a(long j) {
        this.f = j;
        return this;
    }

    public b a(a aVar) {
        this.f8702a = aVar;
        return this;
    }

    public b a(EnumC0969b enumC0969b) {
        this.b = enumC0969b;
        return this;
    }

    public b a(String str) {
        this.c = str;
        return this;
    }

    public b a(List<String> list) {
        this.d = list;
        return this;
    }

    public b a(int[] iArr) {
        this.e = iArr;
        return this;
    }

    public String a(Context context, String str) {
        return com.opos.cmn.biz.monitor.a.a().b(context.getApplicationContext(), b(str), b());
    }

    public void a(Context context) {
        List<String> list = this.d;
        if (list == null || list.size() <= 0) {
            com.opos.cmn.an.f.a.a("", "report with url null or length 0");
            return;
        }
        MonitorEvent b = b();
        ArrayList arrayList = new ArrayList(this.d.size());
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next()));
        }
        c.a(context, arrayList, b);
    }
}
