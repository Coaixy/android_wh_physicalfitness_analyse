package com.opos.mobad.model.b.a;

import com.baidu.mobads.sdk.api.SplashAd;
import com.opos.mobad.model.b.c;
import com.opos.mobad.model.c.d;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements com.opos.mobad.model.b.b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.b f8503a;
    private c b;

    public a(com.opos.mobad.b bVar, c cVar) {
        this.f8503a = bVar.c();
        this.b = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0137, code lost:
    
        if (r8 != null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0178 A[Catch: Exception -> 0x0025, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0025, blocks: (B:3:0x0011, B:5:0x001f, B:8:0x0028, B:10:0x002e, B:11:0x0031, B:14:0x008c, B:15:0x0098, B:54:0x0178, B:74:0x0197, B:75:0x019a, B:60:0x017c, B:18:0x00c8, B:20:0x00d4, B:22:0x00e9, B:24:0x00f8, B:26:0x00fc, B:28:0x0102, B:29:0x0108, B:31:0x010c, B:33:0x0126, B:35:0x012c, B:38:0x012f, B:40:0x0133, B:45:0x013c, B:47:0x0149, B:50:0x0150), top: B:2:0x0011, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.opos.mobad.model.c.d b(java.lang.String r8, com.opos.mobad.model.c.c r9, com.opos.mobad.model.e.d r10) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.b.a.a.b(java.lang.String, com.opos.mobad.model.c.c, com.opos.mobad.model.e.d):com.opos.mobad.model.c.d");
    }

    @Override // com.opos.mobad.model.b.b
    public d a(String str, com.opos.mobad.model.c.c cVar, com.opos.mobad.model.e.d dVar) {
        com.opos.cmn.an.f.a.b("FetchAdEngine", "fetchAd start=" + System.currentTimeMillis());
        d bVar = new com.opos.mobad.model.c.b(-1, "unknown error.");
        if (!com.opos.cmn.an.d.a.a(str) && cVar != null) {
            try {
                if (com.opos.cmn.an.h.c.a.d(this.f8503a.b())) {
                    bVar = b(str, cVar, dVar);
                    com.opos.cmn.an.f.a.a("FetchAdEngine", "fetchAd fetchAdResponse=", bVar);
                } else {
                    bVar = new com.opos.mobad.model.c.b(10100, "no net.");
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("FetchAdEngine", SplashAd.KEY_FETCHAD, e);
            }
        }
        com.opos.cmn.an.f.a.b("FetchAdEngine", "fetchAd end=" + System.currentTimeMillis());
        return bVar;
    }

    private String a(List<String> list) {
        return list == null ? com.opos.mobad.model.utils.c.a() : com.opos.mobad.model.utils.c.b();
    }

    private byte[] a(com.opos.mobad.model.c.c cVar) {
        byte[] bArr;
        c cVar2;
        com.opos.cmn.an.f.a.b("FetchAdEngine", "prepareReqData parser:", this.b, "request:", cVar);
        com.opos.mobad.b bVar = this.f8503a;
        if (bVar != null && (cVar2 = this.b) != null && cVar != null) {
            try {
                bArr = cVar2.a(bVar, cVar);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("FetchAdEngine", "", (Throwable) e);
            }
            com.opos.cmn.an.f.a.b("FetchAdEngine", "prepareReqData result:", bArr);
            return bArr;
        }
        bArr = null;
        com.opos.cmn.an.f.a.b("FetchAdEngine", "prepareReqData result:", bArr);
        return bArr;
    }
}
