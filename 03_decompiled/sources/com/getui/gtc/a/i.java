package com.getui.gtc.a;

import android.text.TextUtils;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.dim.Caller;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final String f4653a;
    private final String b;
    private final String c;
    private final boolean d;

    public i() {
        this.f4653a = null;
        this.b = null;
        this.c = null;
        this.d = true;
    }

    private static String a() {
        try {
            String string = CommonUtil.getAppInfoForSelf(GtcProvider.context()).metaData.getString("GTC_HW_LS");
            return !TextUtils.isEmpty(string) ? string : "https://b-qj.gepush.com/doslogcenter/json/hwscene/v1/label";
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.a(th);
            return "https://b-qj.gepush.com/doslogcenter/json/hwscene/v1/label";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f0 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:2:0x0000, B:50:0x003c, B:6:0x0045, B:8:0x0052, B:35:0x00e2, B:14:0x00fc, B:15:0x0101, B:19:0x010b, B:21:0x011d, B:27:0x0120, B:24:0x011a, B:10:0x00f0, B:40:0x00df, B:41:0x004d, B:18:0x0107, B:31:0x0056, B:33:0x0076, B:34:0x007f, B:37:0x007d), top: B:1:0x0000, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.i.run():void");
    }

    public i(Caller caller, String str, String str2) {
        this.f4653a = caller != null ? caller.name() : "";
        this.b = str;
        this.c = str2;
        this.d = false;
    }
}
