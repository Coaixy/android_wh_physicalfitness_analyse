package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.igexin.push.g.s;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    private Context f3149a;
    private WeakReference<IAMapDelegate> b;
    private HandlerThread c;
    private Handler d;
    private a e;
    private final Runnable f = new Runnable() { // from class: com.amap.api.col.3nsl.w.1
        @Override // java.lang.Runnable
        public final void run() {
            if (w.this.e == null) {
                w wVar = w.this;
                wVar.e = new a(wVar.f3149a, w.this);
            }
            dw.a().a(w.this.e);
        }
    };
    private final Runnable g = new Runnable() { // from class: com.amap.api.col.3nsl.w.2
        @Override // java.lang.Runnable
        public final void run() {
            IAMapDelegate iAMapDelegate = (IAMapDelegate) w.this.b.get();
            if (iAMapDelegate != null) {
                iAMapDelegate.setTerrainAuth(false);
            }
            de.a(w.this.f3149a);
        }
    };

    public static class a extends qd {

        /* renamed from: a, reason: collision with root package name */
        private Context f3152a;
        private w b;
        private b c;

        public a(Context context, w wVar) {
            this.f3152a = context;
            this.b = wVar;
            this.c = new b(context, "");
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            try {
                c d = this.c.d();
                if (d == null) {
                    this.b.a(30000L);
                } else {
                    if (d.d) {
                        return;
                    }
                    this.b.c();
                }
            } catch (lw e) {
                e.printStackTrace();
                this.b.a(30000L);
            }
        }
    }

    public static class b extends lx<String, c> {
        private boolean f;

        public b(Context context, String str) {
            super(context, str);
            ((lx) this).d = "/rest/feedback/terrain";
            this.isPostFlag = false;
            this.f = true;
        }

        private static c b(byte[] bArr) throws lw {
            String str;
            try {
                str = new String(bArr, s.b);
            } catch (Exception e) {
                e.printStackTrace();
                str = null;
            }
            if (str == null || "".equals(str)) {
                return null;
            }
            return b(str);
        }

        @Override // com.amap.api.col.p0003nsl.lx
        public final /* synthetic */ c a(String str) throws lw {
            return b(str);
        }

        @Override // com.amap.api.col.p0003nsl.lx
        public final String c() {
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getIPV6URL() {
            return dy.a(getURL());
        }

        @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
        public final Map<String, String> getParams() {
            Hashtable hashtable = new Hashtable(16);
            hashtable.put("key", mf.f(((lx) this).c));
            if (this.f) {
                hashtable.put("pname", "3dmap");
            }
            String a2 = mi.a();
            String a3 = mi.a(((lx) this).c, a2, ms.b(hashtable));
            hashtable.put("ts", a2);
            hashtable.put("scode", a3);
            return hashtable;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getURL() {
            return "http://restsdk.amap.com" + ((lx) this).d;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final boolean isSupportIPV6() {
            return true;
        }

        @Override // com.amap.api.col.p0003nsl.lx
        public final /* synthetic */ c a(byte[] bArr) throws lw {
            return b(bArr);
        }

        private static c b(String str) throws lw {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("info");
                String optString2 = jSONObject.optString("infocode");
                String optString3 = jSONObject.optString("status");
                boolean z = false;
                z = false;
                c cVar = new c(z ? (byte) 1 : (byte) 0);
                cVar.f3153a = optString;
                cVar.b = optString2;
                cVar.c = optString3;
                if (!TextUtils.isEmpty(optString2) && TextUtils.equals(optString2, "10000")) {
                    z = true;
                }
                cVar.d = z;
                return cVar;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public w(Context context, IAMapDelegate iAMapDelegate) {
        this.f3149a = context.getApplicationContext();
        this.b = new WeakReference<>(iAMapDelegate);
        b();
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public String f3153a;
        public String b;
        public String c;
        public boolean d;

        private c() {
            this.d = false;
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    private void b() {
        if (this.c == null) {
            HandlerThread handlerThread = new HandlerThread("terrain_auth");
            this.c = handlerThread;
            handlerThread.start();
            this.d = new Handler(this.c.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Handler handler = this.d;
        if (handler != null) {
            handler.postDelayed(this.g, 1000L);
        }
    }

    public final void a(long j) {
        Handler handler = this.d;
        if (handler != null) {
            handler.postDelayed(this.f, j);
        }
    }

    public final void a() {
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.c = null;
        }
    }
}
