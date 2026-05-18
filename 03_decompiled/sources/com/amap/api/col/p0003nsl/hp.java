package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioTrack;
import com.amap.api.navi.TTSPlayListener;
import com.autonavi.amap.navicore.AMapNaviCoreManager;
import com.google.android.exoplayer2.audio.AacUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hp implements AudioManager.OnAudioFocusChangeListener {
    private static final Object e = new Object();
    private static AudioTrack h = null;
    private static boolean m = false;
    private static int n;
    public String b;
    private AudioManager k;
    private Context l;
    private AudioFocusRequest o;
    private final String c = "TtsPlayer";
    private long d = 0;

    /* renamed from: a, reason: collision with root package name */
    public boolean f2731a = true;
    private boolean f = false;
    private boolean g = false;
    private final List<TTSPlayListener> i = new ArrayList();
    private BlockingQueue<byte[]> j = new LinkedBlockingQueue();

    public hp(Context context) {
        this.l = context;
        this.k = (AudioManager) context.getSystemService("audio");
        m = ga.a(this.l, "LISTEN_TO_VOICE_DURING_CALL", false);
        n = ga.a(this.l, "MUSIC_VOLUME_MODE", 0);
    }

    public static /* synthetic */ boolean e(hp hpVar) {
        hpVar.f = false;
        return false;
    }

    private static int j() {
        return m ? 0 : 3;
    }

    private static int k() {
        return n == 1 ? 2 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        AudioTrack audioTrack = h;
        if (audioTrack != null) {
            audioTrack.flush();
            h.release();
            h = null;
        }
    }

    private static void m() {
        Object obj = e;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.g) {
            try {
                this.g = false;
                hq.h = false;
                this.k.abandonAudioFocusRequest(this.o);
                Iterator<TTSPlayListener> it = this.i.iterator();
                while (it.hasNext()) {
                    it.next().onPlayEnd(this.b);
                }
                if (hs.e() || gs.x()) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("type", 3);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    AMapNaviCoreManager.recordTbtOptMsg(System.currentTimeMillis(), 5, 4, jSONObject.toString());
                }
            } catch (Exception e3) {
                nv.c(e3, "AliTTS", "abandonAudioFocus");
            }
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        if (i != -2 || m) {
            return;
        }
        d();
    }

    public class a extends qd {
        private boolean b;

        private a() {
            this.b = false;
        }

        private static void a(AudioTrack audioTrack) {
            if (audioTrack == null || audioTrack.getPlayState() == 3) {
                return;
            }
            audioTrack.play();
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            try {
                if (hp.h == null) {
                    AudioTrack unused = hp.h = hp.c(3);
                }
                a(hp.h);
                while (true) {
                    hp hpVar = hp.this;
                    if (!hpVar.f2731a) {
                        break;
                    }
                    byte[] bArr = (byte[]) hpVar.j.poll();
                    if (bArr != null) {
                        if (!hp.this.g) {
                            if (hp.this.b() != 0) {
                                if (this.b || hp.h == null) {
                                    hp.l();
                                    AudioTrack unused2 = hp.h = hp.c(3);
                                    a(hp.h);
                                    this.b = false;
                                }
                                hp.this.g = true;
                            } else if (hp.m) {
                                if (!this.b || hp.h == null) {
                                    hp.l();
                                    AudioTrack unused3 = hp.h = hp.c(0);
                                    a(hp.h);
                                    this.b = true;
                                }
                                hp.this.g = true;
                            } else {
                                hp.this.g = false;
                                hp.this.d();
                            }
                        }
                        if (hp.this.g && hp.h != null) {
                            hp.h.write(bArr, 0, bArr.length);
                            hp.this.d = System.currentTimeMillis();
                        }
                    } else {
                        if (System.currentTimeMillis() - hp.this.d > 300) {
                            hp.this.n();
                        }
                        if (hq.h) {
                            continue;
                        } else {
                            synchronized (hp.e) {
                                try {
                                    hp.e.wait();
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }

        public /* synthetic */ a(hp hpVar, byte b) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AudioTrack c(int i) {
        return new AudioTrack(i, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 4, 2, AudioTrack.getMinBufferSize(AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 4, 2), 1);
    }

    public final void d() {
        this.f2731a = false;
        AudioTrack audioTrack = h;
        if (audioTrack != null && audioTrack.getState() != 0) {
            h.stop();
        }
        this.j.clear();
        n();
        m();
    }

    public final void e() {
        d();
        l();
        this.i.clear();
    }

    public final int b() {
        try {
            AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(k());
            this.o = null;
            if (n == 1) {
                builder.setAudioAttributes(new AudioAttributes.Builder().setUsage(12).setContentType(2).build());
            }
            AudioFocusRequest build = builder.setWillPauseWhenDucked(true).setOnAudioFocusChangeListener(this).build();
            this.o = build;
            return this.k.requestAudioFocus(build);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final void c() {
        this.f2731a = true;
        AudioTrack audioTrack = h;
        if (audioTrack != null && audioTrack.getPlayState() != 3) {
            h.play();
        }
        if (!this.f) {
            qc.a().b(new a(this, (byte) 0));
            this.f = true;
        }
        hq.h = true;
        if (hs.e() || gs.x()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 2);
                jSONObject.put("text", this.b);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            AMapNaviCoreManager.recordTbtOptMsg(System.currentTimeMillis(), 5, 4, jSONObject.toString());
        }
        Iterator<TTSPlayListener> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onPlayStart(this.b);
        }
    }

    public final void a(boolean z) {
        Context context = this.l;
        if (context != null) {
            m = z;
            ga.k(context, z);
        }
    }

    public final void a(int i) {
        Context context = this.l;
        if (context != null) {
            n = i;
            ga.d(context, i);
        }
    }

    public static boolean a() {
        return m;
    }

    public final void a(byte[] bArr) {
        this.j.add(bArr);
        m();
    }

    public final void a(TTSPlayListener tTSPlayListener) {
        if (tTSPlayListener == null || this.i.contains(tTSPlayListener)) {
            return;
        }
        this.i.add(tTSPlayListener);
    }

    public final void b(TTSPlayListener tTSPlayListener) {
        this.i.remove(tTSPlayListener);
    }
}
