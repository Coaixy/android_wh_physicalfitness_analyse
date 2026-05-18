package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.idst.nui.CommonUtils;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.INativeTtsCallback;
import com.alibaba.idst.nui.NativeNui;
import com.amap.api.navi.SimpleNaviListener;
import com.amap.api.navi.TTSPlayListener;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ho extends SimpleNaviListener {

    /* renamed from: a, reason: collision with root package name */
    private static ho f2727a;
    private Context b;
    private NativeNui c;
    private hp d;
    private boolean h;
    private boolean e = false;
    private boolean f = true;
    private volatile boolean g = false;
    private LinkedBlockingQueue<String> i = new LinkedBlockingQueue<>();

    private ho(Context context) {
        this.h = true;
        this.b = context.getApplicationContext();
        this.d = new hp(this.b);
        this.h = fz.b(context, "tts_new_able", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            String p = mj.p(this.b);
            if (TextUtils.isEmpty(p)) {
                return;
            }
            String GetVersion = this.c.GetVersion();
            if (!TextUtils.equals(GetVersion, fz.b(this.b, "tts_version", (String) null))) {
                System.currentTimeMillis();
                if (CommonUtils.copyAssetsData(this.b)) {
                    fz.a(this.b, "tts_version", GetVersion);
                }
            }
            int tts_initialize = this.c.tts_initialize(new INativeTtsCallback() { // from class: com.amap.api.col.3nsl.ho.2
                @Override // com.alibaba.idst.nui.INativeTtsCallback
                public final void onTtsDataCallback(String str, int i, byte[] bArr) {
                    if (bArr == null || bArr.length <= 0 || ho.this.g) {
                        return;
                    }
                    ho.this.d.a(bArr);
                }

                @Override // com.alibaba.idst.nui.INativeTtsCallback
                public final void onTtsEventCallback(INativeTtsCallback.TtsEvent ttsEvent, String str, int i) {
                    if (ttsEvent == INativeTtsCallback.TtsEvent.TTS_EVENT_START) {
                        ho.this.d.c();
                    } else {
                        if (ttsEvent == INativeTtsCallback.TtsEvent.TTS_EVENT_END || ttsEvent == INativeTtsCallback.TtsEvent.TTS_EVENT_CANCEL) {
                            return;
                        }
                        INativeTtsCallback.TtsEvent ttsEvent2 = INativeTtsCallback.TtsEvent.TTS_EVENT_ERROR;
                    }
                }

                @Override // com.alibaba.idst.nui.INativeTtsCallback
                public final void onTtsVolCallback(int i) {
                }
            }, a(p), Constants.LogLevel.LOG_LEVEL_ERROR, false);
            if (tts_initialize != 0) {
                this.c.getparamTts(a.hnadst);
                if (140900 == tts_initialize || 140902 == tts_initialize) {
                    fz.a(this.b, "tts_version", (String) null);
                    return;
                }
                return;
            }
            if (this.g) {
                return;
            }
            this.c.setparamTts("debug_level", "4");
            this.c.setparamTts("mode_type", "0");
            this.c.setparamTts("volume", "2.6");
            this.c.setparamTts("encode_type", "pcm");
            this.e = true;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amap.api.col.3nsl.ho.3
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (ho.class) {
                        try {
                            if (ho.this.g) {
                                return;
                            }
                            while (true) {
                                String str = (String) ho.this.i.poll();
                                if (str == null) {
                                    return;
                                } else {
                                    ho.this.c.startTts("1", "101", str);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void g() {
        NativeNui nativeNui;
        if (this.e && (nativeNui = this.c) != null) {
            nativeNui.cancelTts("");
        }
        this.d.d();
    }

    @Override // com.amap.api.navi.SimpleNaviListener, com.amap.api.navi.AMapNaviListener
    public void onArriveDestination() {
        try {
            hq.b(this.b);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.SimpleNaviListener, com.amap.api.navi.AMapNaviListener
    public void onEndEmulatorNavi() {
        try {
            hq.b(this.b);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.navi.SimpleNaviListener, com.amap.api.navi.AMapNaviListener
    public void onGetNavigationText(int i, String str) {
        if (this.f || i == 4) {
            if (5 == i) {
                g();
                return;
            }
            if (TextUtils.isEmpty(str.trim()) || !this.e || this.c == null) {
                return;
            }
            if (!hq.b(this.b)) {
                this.d.b = str;
                if (str.contains("少走")) {
                    str = "<speak>" + str.replace("少走", "<phoneme alphabet=\"py\" ph=\"shao3\">少</phoneme>走") + "</speak>";
                }
                if (this.c.startTts("1", "101", str) == 140001) {
                    this.i.add(str);
                }
            }
            hq.d++;
        }
    }

    public static synchronized ho a(Context context) {
        ho hoVar;
        synchronized (ho.class) {
            try {
                if (f2727a == null) {
                    f2727a = new ho(context);
                }
                hoVar = f2727a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hoVar;
    }

    public final void b() {
        this.f = true;
    }

    public final void c() {
        this.f = false;
        g();
    }

    public final synchronized void d() {
        try {
            this.d.e();
            this.g = true;
            fz.a(this.b, "tts_compose_count", hq.d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final boolean e() {
        if (this.d != null) {
            return hp.a();
        }
        return false;
    }

    public final void b(TTSPlayListener tTSPlayListener) {
        this.d.b(tTSPlayListener);
    }

    public final void a() {
        if (this.e) {
            this.g = false;
        } else if (this.h) {
            this.g = false;
            hq.a(this.b);
            this.c = new NativeNui(Constants.ModeType.MODE_TTS);
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.ho.1
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    ho.this.f();
                }
            });
        }
    }

    private String a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", "wss://nls-gateway-inner.aliyuncs.com:443/ws/v1");
            jSONObject.put(ms.c("IYWtfaWQ="), ms.c(hq.f2733a));
            jSONObject.put(ms.c("MYWtfc2VjcmV0"), ms.c(hq.b));
            jSONObject.put(ms.c("MYXBwX2tleQ=="), ms.c("MMWFkM2JmOGE="));
            jSONObject.put(ms.c("Mc2RrX2NvZGU="), ms.c("QbnVpX3Nka19pbmM="));
            jSONObject.put(ms.c("IdG9rZW4="), ms.c("SODY5NWE1NzI3NGEzNGY1NjljNDE5MmQyN2QyMjllZmU="));
            if (ot.f3062a == 1) {
                jSONObject.put("targetHost", ot.b);
            }
            jSONObject.put("device_id", str);
            jSONObject.put("workspace", CommonUtils.getModelPath(this.b));
            jSONObject.put("mode_type", "0");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public final void a(TTSPlayListener tTSPlayListener) {
        this.d.a(tTSPlayListener);
    }

    public final void a(boolean z) {
        hp hpVar = this.d;
        if (hpVar != null) {
            hpVar.a(z);
        }
    }

    public final void a(int i) {
        hp hpVar = this.d;
        if (hpVar != null) {
            hpVar.a(i);
        }
    }
}
