package com.opos.mobad.model.a;

import android.content.Context;
import android.content.pm.Signature;
import com.opos.mobad.b.a.ac;
import com.opos.mobad.b.a.ag;
import com.opos.mobad.b.a.ak;
import com.opos.mobad.b.a.n;
import com.tencent.connect.common.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f implements com.opos.mobad.model.b.c {

    /* renamed from: a, reason: collision with root package name */
    private List<com.opos.mobad.b.a.f> f8485a;
    private Context b;
    private boolean c;

    public f(Context context) {
        if (context == null) {
            return;
        }
        this.b = context.getApplicationContext();
        com.opos.cmn.an.i.e.a(new Runnable() { // from class: com.opos.mobad.model.a.f.1
            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                fVar.f8485a = fVar.a(fVar.b);
            }
        });
    }

    private ag b(int i) {
        return i == 3 ? ag.SPLASH : i == 6 ? ag.HOT_SPLASH : ag.UNKNOWN;
    }

    private n c() {
        try {
            return com.opos.mobad.service.g.a.a(this.b);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("FetchAdProtocolParser", "getDevInfo:", th);
            return null;
        }
    }

    private ak d() {
        try {
            return new ak(638058496, Integer.valueOf(com.opos.mobad.cmn.func.b.i.b(this.b)));
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("FetchAdProtocolParser", "getWxInfo:", th);
            return null;
        }
    }

    private ac.b a(int i) {
        ac.b bVar = ac.b.UNKNOWN;
        switch (i) {
            case 1:
                return ac.b.BANNER;
            case 2:
                return ac.b.POP_WINDOW;
            case 3:
            case 6:
                return ac.b.SPLASH_SCREEN;
            case 4:
                return ac.b.RAW;
            case 5:
                return ac.b.REWARD_VIDEO;
            default:
                return bVar;
        }
    }

    private String b() {
        return String.format("%s%s", Constants.VIA_REPORT_TYPE_CHAT_VIDEO, this.c ? ", 30" : "");
    }

    @Override // com.opos.mobad.model.b.c
    public com.opos.mobad.model.c.d a(byte[] bArr) throws IOException {
        com.opos.mobad.b.a.d a2 = com.opos.mobad.b.a.d.c.a(bArr);
        if (a2 == null) {
            return null;
        }
        com.opos.cmn.an.f.a.a("FetchAdProtocolParser", "parseResponse = ", a2);
        return new com.opos.mobad.model.c.d(a2);
    }

    private List<com.opos.mobad.b.a.f> a() {
        List<com.opos.mobad.b.a.f> list = this.f8485a;
        if (list == null || list.size() <= 0) {
            this.f8485a = a(this.b);
        }
        return this.f8485a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.opos.mobad.b.a.f> a(Context context) {
        String str;
        ArrayList arrayList = null;
        if (context == null) {
            return null;
        }
        Signature[] a2 = com.opos.cmn.i.l.a(context);
        if (a2 != null && a2.length > 0) {
            arrayList = new ArrayList(a2.length);
            for (Signature signature : a2) {
                try {
                    str = com.opos.cmn.i.l.a("sha1", signature);
                } catch (Exception unused) {
                    str = "";
                }
                com.opos.cmn.an.f.a.a("FetchAdProtocolParser", "md5Sign=,sha1Sign=" + str + ",sha256Sign=");
                arrayList.add(new com.opos.mobad.b.a.f("", str, ""));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00fc  */
    @Override // com.opos.mobad.model.b.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] a(com.opos.mobad.b r13, com.opos.mobad.model.c.c r14) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.a.f.a(com.opos.mobad.b, com.opos.mobad.model.c.c):byte[]");
    }
}
