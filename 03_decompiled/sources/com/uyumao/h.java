package com.uyumao;

import android.content.BroadcastReceiver;
import android.content.Context;
import java.io.File;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public long f11585a = 0;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11586a;
        public final /* synthetic */ JSONObject b;

        public a(h hVar, Context context, JSONObject jSONObject) {
            this.f11586a = context;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(this.f11586a.getCacheDir().getPath() + File.separator + "net_change");
            StringBuilder sb = new StringBuilder();
            sb.append(this.b.toString());
            sb.append("\n");
            e.a(file, sb.toString().getBytes(), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0102 A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #2 {all -> 0x011a, blocks: (B:3:0x0002, B:5:0x000c, B:9:0x0015, B:11:0x0032, B:13:0x0038, B:15:0x003e, B:18:0x004a, B:35:0x0102, B:41:0x0117, B:49:0x00fc, B:52:0x0067, B:54:0x006d, B:56:0x0073, B:57:0x0080, B:59:0x0086, B:61:0x008c, B:63:0x0092, B:66:0x009e, B:37:0x0105), top: B:2:0x0002, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceive(android.content.Context r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uyumao.h.onReceive(android.content.Context, android.content.Intent):void");
    }
}
