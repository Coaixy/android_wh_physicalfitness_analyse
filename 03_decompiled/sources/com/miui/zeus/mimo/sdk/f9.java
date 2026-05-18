package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.hihonor.adsdk.base.ErrorCode;
import com.miui.zeus.comp.videoplayer.PlayState;
import com.miui.zeus.comp.zeusplayer.xiaomiplayer.ZeusMediaXiaoMiPlayer;
import java.util.ArrayList;
import java.util.Map;
import org.videolan.libvlc.IVLCVout;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;
import org.videolan.libvlc.MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f9 extends z8 implements IVLCVout.Callback, IVLCVout.OnNewVideoLayoutListener, MediaPlayer.EventListener {
    public static boolean R = false;
    public boolean B;
    public boolean C;
    public boolean D;
    public long F;
    public long G;
    public int I;
    public String J;
    public boolean L;
    public Context f;
    public Media g;
    public Media h;
    public LibVLC i;
    public LibVLC j;
    public MediaPlayer k;
    public MediaPlayer l;
    public Uri n;
    public String o;
    public ArrayList<String> y;
    public boolean z;
    public int s = 0;
    public long w = -1;
    public long x = -1;
    public long q = -1;
    public long r = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int p = -1;
    public float E = -1.0f;
    public String A = null;
    public boolean H = false;
    public boolean K = false;
    public boolean M = false;
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public long Q = -1;
    public Surface m = null;

    public static class a implements g9 {

        /* renamed from: a, reason: collision with root package name */
        public int f6715a = 0;

        @Override // com.miui.zeus.mimo.sdk.g9
        public int a() {
            return this.f6715a;
        }
    }

    public f9(Context context) {
        this.f = context;
    }

    public void a(float f, float f2) {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            float f3 = f + f2;
            mediaPlayer.setVolume((int) ((100.0f * f3) / 2.0f));
            this.E = f3 / 2.0f;
        }
    }

    public final void b() {
        int i = 0;
        while (this.M && R) {
            if (i > 8) {
                this.M = false;
            }
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
            i++;
        }
        h();
    }

    public long c() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer == null) {
            return 0L;
        }
        long j = this.x;
        return j >= 0 ? j : mediaPlayer.getTime();
    }

    public long d() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            this.w = mediaPlayer.getLength();
        }
        return this.w;
    }

    public boolean e() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            return mediaPlayer.isLooping();
        }
        return false;
    }

    public boolean f() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer == null || this.K) {
            return false;
        }
        return mediaPlayer.isPlaying();
    }

    public void finalize() {
        if (this.k != null && !this.K) {
            h();
            a();
            this.m = null;
            this.f = null;
        }
        this.M = false;
    }

    public void g() {
        Media media;
        Media media2;
        String d;
        this.M = true;
        if (!this.K && !this.O && this.k != null) {
            h();
        }
        LibVLC libVLC = new LibVLC(this.f, this.y);
        this.i = libVLC;
        MediaPlayer mediaPlayer = new MediaPlayer(libVLC);
        this.k = mediaPlayer;
        mediaPlayer.setEventListener((MediaPlayer.EventListener) this);
        int i = this.s;
        if (i == 1) {
            media = new Media(this.i, this.n);
        } else if (i == 2) {
            media = new Media(this.i, this.o);
        } else if (i != 3) {
            return;
        } else {
            media = new Media(this.i, this.p, this.q, this.r);
        }
        this.g = media;
        this.g.addOption(ijiami_1011.s.s.s.d(new byte[]{92, 93, 0, 77, Ascii.DC4, 87, 19, 14, Ascii.US, 83, 86, 5, 14, 90, 11, 94, 94, 10, 81, 85}, "f3e9c8"));
        this.g.addOption(ijiami_1011.s.s.s.d(new byte[]{14, 4, 90, 91, 83, Ascii.RS, 2, 4, 81, 88, 94, 8, 83, 95, 5, 7, 6, 3}, "4b3763"));
        if (this.C) {
            media2 = this.g;
            d = ijiami_1011.s.s.s.d(new byte[]{88, 80, 95, 85, 81, 1, 92, 4, 68, 83, 88, 2, 7, 80, Ascii.FS, 80, 88, 14}, "b3014b");
        } else {
            media2 = this.g;
            d = ijiami_1011.s.s.s.d(new byte[]{2, 0, 94, 93, 7, 7, 92, 8, 87, 84, 94, 7, 91, 12, 85, 92, 1, 59, 11, 11, 91, Ascii.FS, 86, 10, 84}, "8c19bd");
        }
        media2.addOption(d);
        this.k.setMedia(this.g);
        if (this.m != null) {
            this.k.getVLCVout().setVideoSurface(this.m, null);
            this.k.getVLCVout().addCallback(this);
            this.k.getVLCVout().attachViews(this);
            this.k.setSurface(true);
        }
        this.k.play();
    }

    public final synchronized void h() {
        boolean z;
        int i = 0;
        while (true) {
            z = this.O;
            if ((z || this.P || this.l != null) && i < 1000) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
                i += 10;
            }
        }
        if (z) {
            MediaPlayer mediaPlayer = this.k;
            if (mediaPlayer != null) {
                if (mediaPlayer.getVLCVout().areViewsAttached()) {
                    this.k.getVLCVout().removeCallback(this);
                    this.k.getVLCVout().detachViews();
                }
                this.k.setEventListener((MediaPlayer.EventListener) null);
                this.k.release();
                this.k = null;
            }
            Media media = this.g;
            if (media != null) {
                media.release();
                this.g = null;
            }
            LibVLC libVLC = this.i;
            if (libVLC != null) {
                libVLC.release();
                this.i = null;
            }
            b(200002, 0);
        } else {
            this.O = true;
            this.l = this.k;
            this.h = this.g;
            this.j = this.i;
            this.k = null;
            this.g = null;
            this.i = null;
            i();
        }
    }

    public final void i() {
        MediaPlayer mediaPlayer = this.l;
        if (mediaPlayer != null) {
            mediaPlayer.setEventListener((MediaPlayer.EventListener) null);
            this.l.release();
        }
        Media media = this.h;
        if (media != null) {
            media.release();
            this.h = null;
        }
        LibVLC libVLC = this.j;
        if (libVLC != null) {
            libVLC.release();
            this.j = null;
        }
        this.O = false;
        MediaPlayer mediaPlayer2 = this.l;
        if (mediaPlayer2 != null) {
            if (mediaPlayer2.getVLCVout().areViewsAttached()) {
                this.l.getVLCVout().detachViews();
            }
            this.l.getVLCVout().removeCallback(this);
            this.l = null;
        }
        b(200002, 0);
    }

    public void j() {
        if (this.k != null) {
            if (this.L) {
                this.L = false;
                a(0L);
            }
            this.k.play();
            if (this.D) {
                this.D = false;
                a(c());
            }
        }
    }

    @Override // org.videolan.libvlc.VLCEvent.Listener
    public void onEvent(MediaPlayer.Event event) {
        int i;
        int i2;
        int i3;
        Uri uri;
        a9 a9Var;
        int i4;
        Uri uri2;
        Uri uri3;
        MediaPlayer.Event event2 = event;
        int i5 = event2.type;
        if (i5 == 259) {
            float buffering = event2.getBuffering();
            if (buffering == 100.0f) {
                if (this.N) {
                    this.N = false;
                    i3 = 702;
                    b(i3, 0);
                }
                return;
            }
            if (!this.N && f()) {
                this.N = true;
                b(701, 0);
            }
            Uri uri4 = this.n;
            if (uri4 == null || !uri4.getScheme().startsWith(ijiami_1011.s.s.s.d(new byte[]{10, 17, Ascii.DC2, 72}, "bef8f4"))) {
                return;
            }
            i = (int) buffering;
            i2 = ErrorCode.d.hnadse;
            b(i2, i);
            return;
        }
        if (i5 == 260) {
            this.P = true;
            for (int i6 = 0; this.O && i6 < 1000; i6 += 5) {
                try {
                    Thread.sleep(5L);
                } catch (Exception unused) {
                }
            }
            this.P = false;
            return;
        }
        if (i5 == 273) {
            this.w = event2.getLengthChanged();
            return;
        }
        if (i5 == 274) {
            event2.getVoutCount();
            return;
        }
        if (i5 != 4096) {
            if (i5 == 4097) {
                a(200003, 0);
                return;
            }
            switch (i5) {
                case 265:
                    long d = d();
                    long c = c();
                    if ((d > 0 && d - c <= 3000) || (uri = this.n) == null || !uri.getScheme().startsWith(ijiami_1011.s.s.s.d(new byte[]{9, 67, 16, 69}, "a7d532"))) {
                        a9Var = this.b;
                        if (a9Var == null) {
                        }
                        ZeusMediaXiaoMiPlayer.g gVar = (ZeusMediaXiaoMiPlayer.g) a9Var;
                        ZeusMediaXiaoMiPlayer.this.updateState(PlayState.ENDED);
                        ZeusMediaXiaoMiPlayer.this.notifyOnFinished();
                        break;
                    }
                    a(1, -10105);
                    break;
                case 266:
                    a(1, event2.getErrorCode());
                    break;
                case 267:
                    event2.getTimeChanged();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (this.x >= 0 && currentTimeMillis - this.Q > 80) {
                        this.x = -1L;
                        break;
                    }
                    break;
                case 268:
                    event2.getPositionChanged();
                    break;
                case 269:
                    event2.getSeekable();
                    break;
                case 270:
                    event2.getPausable();
                    break;
                default:
                    switch (i5) {
                        case 276:
                        case 277:
                        case 278:
                            int esChangedType = event2.getEsChangedType();
                            int esChangedID = event2.getEsChangedID();
                            if (esChangedType == 1) {
                                i4 = ErrorCode.d.hnadsj;
                            } else if (esChangedType == 2) {
                                i4 = ErrorCode.d.hnadsk;
                            }
                            b(i4, esChangedID);
                            break;
                        default:
                            switch (i5) {
                                case 286:
                                    i3 = 100001;
                                    break;
                                case 287:
                                    this.t = event2.getVideoWidth();
                                    this.u = event2.getVideoHeight();
                                    this.v = event2.getVideoSarNum();
                                    event2.getVideoSarDen();
                                    int i7 = this.t;
                                    int i8 = this.u;
                                    e9 e9Var = this.c;
                                    if (e9Var != null) {
                                        ZeusMediaXiaoMiPlayer.this.notifyOnVideoSizeChanged(i7, i8);
                                        break;
                                    }
                                    break;
                                case 288:
                                    b(ErrorCode.d.hnadsc, 0);
                                    break;
                                case 289:
                                    a(IMediaPlayer.MEDIA_ERROR_UNSUPPORTED, 0);
                                    break;
                                case 290:
                                    this.M = false;
                                    d9 d9Var = this.f7002a;
                                    if (d9Var != null) {
                                        ZeusMediaXiaoMiPlayer.a aVar = (ZeusMediaXiaoMiPlayer.a) d9Var;
                                        ZeusMediaXiaoMiPlayer.this.mIsPrepared = true;
                                        ZeusMediaXiaoMiPlayer zeusMediaXiaoMiPlayer = ZeusMediaXiaoMiPlayer.this;
                                        if (zeusMediaXiaoMiPlayer.mPlayWhenReady) {
                                            zeusMediaXiaoMiPlayer.updateState(PlayState.PLAYING);
                                            ZeusMediaXiaoMiPlayer.this.asyncCall(new k(aVar));
                                        } else {
                                            zeusMediaXiaoMiPlayer.updateState(PlayState.PAUSED);
                                        }
                                        ZeusMediaXiaoMiPlayer.this.notifyOnPrepared();
                                        break;
                                    }
                                    break;
                                case 291:
                                    event2.getSubtitleText();
                                    event2.getSubtitleStart();
                                    event2.getSubtitleDuration();
                                    break;
                                case 292:
                                    b(ErrorCode.d.hnadsg, event2.getSubtitleLoadStatus());
                                    break;
                                case 293:
                                    float f = this.E;
                                    if (f != -1.0f) {
                                        a(f, f);
                                        break;
                                    }
                                    break;
                                case 294:
                                    event2.getCacheChanged();
                                    break;
                                case 295:
                                    long d2 = d();
                                    long c2 = c();
                                    if ((d2 > 0 && d2 - c2 <= 3000) || (uri2 = this.n) == null || !uri2.getScheme().startsWith(ijiami_1011.s.s.s.d(new byte[]{89, 17, 69, 66}, "1e12d0"))) {
                                        this.L = true;
                                        a9Var = this.b;
                                        if (a9Var == null) {
                                        }
                                        ZeusMediaXiaoMiPlayer.g gVar2 = (ZeusMediaXiaoMiPlayer.g) a9Var;
                                        ZeusMediaXiaoMiPlayer.this.updateState(PlayState.ENDED);
                                        ZeusMediaXiaoMiPlayer.this.notifyOnFinished();
                                        break;
                                    }
                                    a(1, -10105);
                                    break;
                                case 296:
                                    if (f()) {
                                        a(c());
                                        break;
                                    } else {
                                        this.D = true;
                                        break;
                                    }
                                case 297:
                                    long d3 = d();
                                    long c3 = c();
                                    if (d3 > 0 && (d3 - c3 <= 3000 || (uri3 = this.n) == null || !uri3.getScheme().startsWith(ijiami_1011.s.s.s.d(new byte[]{93, 76, 77, 19}, "589c23")) || e())) {
                                        b(ErrorCode.d.hnadsi, 0);
                                        break;
                                    }
                                    a(1, -10105);
                                    break;
                                default:
                                    switch (i5) {
                                        case 299:
                                            i = event2.getSnapShot();
                                            i2 = 100008;
                                            break;
                                        case 300:
                                            i3 = 100009;
                                            break;
                                        case 301:
                                            i3 = 100010;
                                            break;
                                    }
                                    b(i2, i);
                                    break;
                            }
                    }
            }
        }
        i3 = 200001;
        b(i3, 0);
    }

    @Override // org.videolan.libvlc.IVLCVout.OnNewVideoLayoutListener
    public void onNewVideoLayout(IVLCVout iVLCVout, int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // org.videolan.libvlc.IVLCVout.Callback
    public void onSurfacesCreated(IVLCVout iVLCVout) {
    }

    @Override // org.videolan.libvlc.IVLCVout.Callback
    public void onSurfacesDestroyed(IVLCVout iVLCVout) {
        for (int i = 0; this.O && i < 1000; i += 20) {
            try {
                Thread.sleep(20L);
            } catch (Exception unused) {
            }
        }
    }

    public void a(long j) {
        if (this.k != null) {
            if (j < 0) {
                j = 0;
            } else {
                long j2 = this.w;
                if (j2 > 0 && j > j2) {
                    j = j2;
                }
            }
            if (this.L) {
                this.L = false;
            }
            this.x = j;
            this.Q = System.currentTimeMillis();
            this.k.setTime(j, true);
        }
    }

    public void a(Surface surface) {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            if (surface != null) {
                if (this.m != null && mediaPlayer.getVLCVout().areViewsAttached()) {
                    this.k.getVLCVout().removeCallback(this);
                    this.k.getVLCVout().detachViews();
                }
                this.k.getVLCVout().setVideoSurface(surface, null);
                this.k.getVLCVout().addCallback(this);
                this.k.getVLCVout().attachViews(this);
                this.k.setSurface(true);
            } else {
                mediaPlayer.getVLCVout().removeCallback(this);
                this.k.getVLCVout().detachViews();
            }
        }
        this.m = surface;
    }

    public void a(String str, Map<String, String> map) {
        long j;
        boolean z;
        ArrayList<String> arrayList;
        String d;
        ArrayList<String> arrayList2;
        String d2;
        this.z = false;
        this.C = false;
        this.F = 0L;
        this.G = 0L;
        this.H = false;
        this.B = false;
        String str2 = map.get(ijiami_1011.s.s.s.d(new byte[]{17, 69, 1, 85, 86, 65, 76, Ascii.SYN, 93, 86, 67, 75, 5, 82, 7, 92, 87, 86, 19}, "a7d333"));
        if (str2 != null && str2.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{7}, "629fec")) == 0) {
            this.C = true;
        }
        String str3 = map.get(ijiami_1011.s.s.s.d(new byte[]{91, 87, 81, 93, 82, Ascii.ESC, 13, 0, 68, 85, 91}, "885816"));
        int parseInt = str3 != null ? Integer.parseInt(str3.toString()) : 0;
        String str4 = map.get(ijiami_1011.s.s.s.d(new byte[]{0, 95, 68, 2, 85, 90, 4, 72, 81, 95, 83, 3, 7, Ascii.ESC, 89, 2, 90, 83}, "d67c76"));
        String obj = str4 != null ? str4.toString() : null;
        String str5 = map.get(ijiami_1011.s.s.s.d(new byte[]{85, 92, 71, 81, 85, 13, 4, 72, 83, 69, 83, 15, 94}, "15407a"));
        boolean z2 = str5 != null && str5.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{80}, "aa082d")) == 0;
        String str6 = map.get(ijiami_1011.s.s.s.d(new byte[]{88, 85, 16, 7, 70, 3}, "91cf0f"));
        String obj2 = str6 != null ? str6.toString() : null;
        String str7 = map.get(ijiami_1011.s.s.s.d(new byte[]{17, 17, 81, 69, 66, 76, Ascii.NAK, 12, 95, 85}, "be076a"));
        if (str7 != null) {
            j = Long.parseLong(str7.toString());
            this.x = j;
        } else {
            j = 0;
        }
        String str8 = map.get(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 68, 82, 71, 5, 68, 4, 72, 66, 81, 66, Ascii.NAK, 0, 82}, "e677d6"));
        boolean z3 = str8 != null && str8.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{1}, "0e82db")) == 0;
        String str9 = map.get(ijiami_1011.s.s.s.d(new byte[]{93, 82, 19, 88, 5, 84, 76, 17, 75, SignedBytes.MAX_POWER_OF_TWO, 82}, "97e1f1"));
        if (str9 != null) {
            this.A = str9.toString();
        }
        String str10 = map.get(ijiami_1011.s.s.s.d(new byte[]{67, 95, 14, 70, 75, 74, Ascii.NAK, 4, SignedBytes.MAX_POWER_OF_TWO, 68, 26, Ascii.DC2, 89, 94, 4}, "03a1f9"));
        if (str10 != null) {
            z = z2;
            this.F = Long.parseLong(str10.toString());
        } else {
            z = z2;
        }
        String str11 = map.get(ijiami_1011.s.s.s.d(new byte[]{75, 8, 12, Ascii.DC2, Ascii.US, 80, 15, 1, Ascii.US, 68, 94, 11, 93}, "8dce25"));
        if (str11 != null) {
            this.G = Long.parseLong(str11.toString());
        }
        String str12 = map.get(ijiami_1011.s.s.s.d(new byte[]{7, 94, 26, Ascii.DC2, 88, 87, Ascii.SYN, 72, 95, 95, 67, 15, 9, 89}, "f77a48"));
        if (str12 != null && str12.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{8}, "9d8b45")) == 0) {
            this.H = true;
        }
        String str13 = map.get(ijiami_1011.s.s.s.d(new byte[]{90, 88, 66, 76, 65, Ascii.US, Ascii.DC2, 9, 83, 70, 82}, "362952"));
        if (str13 != null) {
            this.J = str13.toString();
        }
        String str14 = map.get(ijiami_1011.s.s.s.d(new byte[]{69, 81, 70, 71, 6, Ascii.ESC, 0, 3, 70, 85, 69, 75, 80, 95, 85}, "5034c6"));
        boolean z4 = str14 != null && str14.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{83}, "bab843")) == 0;
        String str15 = map.get(ijiami_1011.s.s.s.d(new byte[]{5, 76, 2, 10, 13, 75, Ascii.NAK, Ascii.ETB, 83, 83, 92}, "d9fcbf"));
        if (str15 != null) {
            this.I = Integer.parseInt(str15.toString());
        }
        if (map.get(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 85, 0, 73, 16, 10, 5, 0, 93, Ascii.GS, 88, Ascii.SYN, 83, 87, 4, 8}, "69cdfc")) != null) {
            this.z = true;
        }
        if (map.get(ijiami_1011.s.s.s.d(new byte[]{90, 93, 26, 70, 19, 7, 76, 4, 71, 68, 88, 2, 81, 70, 82, 86, Ascii.DC2}, "4275fe")) != null) {
            this.B = true;
        }
        if (!R) {
            String str16 = map.get(ijiami_1011.s.s.s.d(new byte[]{68, 5, 93, 17, 79, 17, 19, 0, 66, 81, 69, 3}, "3d4eba"));
            if (str16 == null || str16.toString().compareTo(ijiami_1011.s.s.s.d(new byte[]{8}, "91dad0")) != 0) {
                R = false;
            } else {
                R = true;
            }
        }
        if (this.y == null) {
            this.y = new ArrayList<>(50);
        }
        ArrayList<String> arrayList3 = this.y;
        if (arrayList3 != null) {
            arrayList3.clear();
        }
        if (this.y.isEmpty()) {
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.ETB, 19}, "0ae771"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, Ascii.EM, 12, 80, 77, Ascii.NAK, 14, Ascii.ETB, 89, Ascii.GS, 84, 7, 90, 92, 11, 91, 94, 95, 83, 85, 2, 0}, "94b59b"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 76, 7, 92, 84, 0, 76, 6, 83, 83, 95, 15, 93, 6, 92, 3, 8, 85, 81}, "3aa58e"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, Ascii.US, 2, 71, 80, 12, 14, 72, 70, 89, 90, 3, Ascii.EM, 65, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 81, 17, 2, 13}, "42c24e"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 75, 90, 86, Ascii.EM, Ascii.DC2, 14, 9, 71, 93, 82, 75, 66, 7, 66, 92}, "1f494d"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 72, 3, 87, 2, 71, 14, 12, 86, Ascii.GS, 83, 15, 74, Ascii.NAK, 14, 88, Ascii.US, Ascii.CAN, 2, 13, SignedBytes.MAX_POWER_OF_TWO, 95, 90, 7}, "9eb9f5"));
            if (ijiami_1011.s.s.s.d(new byte[]{84, 94, 68, Ascii.DC2, 0, 87}, "970da3").equals(this.A)) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{107, 50, 81, 0}, "9db238"));
            } else {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{56, 111, 7, 3}, "a9613b"));
            }
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, 72, 16, 16, 82, Ascii.GS, 15, 10, 70, 89, 81, Ascii.US}, "6ece00"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{75, Ascii.US, 93, 1, 8, 65, Ascii.EM}, "f29de4"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{82, 70, 82, 9, Ascii.DC4, 90, 0, 17, Ascii.RS, 81, 89, Ascii.US}, "304ff7"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{85, 67, 1, 94, 93, 93, 2, 72, 90, 69, 69, Ascii.DC4, 77, Ascii.CAN, Ascii.ETB, 65}, "45b198"));
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, Ascii.DC4, 7, 88, 93, 4, 2}, "49d79a"));
            if (this.C) {
                arrayList = this.y;
                d = ijiami_1011.s.s.s.d(new byte[]{89, Ascii.DC4, 7, 12, 86, 87, 2, 73, 83, 92, 91}, "8bdc22");
            } else {
                arrayList = this.y;
                d = ijiami_1011.s.s.s.d(new byte[]{9, 81, 0, 95, 82, 82, 14, 1, 87, 83, 104, 12, 10, 93, 72, 87, 95, 93}, "d4d631");
            }
            arrayList.add(d);
            this.y.add(ijiami_1011.s.s.s.d(new byte[]{73, Ascii.DC4, 89, 94, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 92, 4, 92, 84, 69, 9, 13, 93, 103, 80, Ascii.SYN, 80, 8, 10, 70, 66, 86, 5, 15, Ascii.NAK, 86, 94, 13, 81}, "d981c4"));
            if (this.z) {
                arrayList2 = this.y;
                d2 = ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 79, Ascii.DC2, 86, Ascii.DC4, Ascii.ETB, 92, 2, 94, 85, 68, 84, Ascii.US, 12, 11, 87, 4}, "3bd9ac");
            } else {
                arrayList2 = this.y;
                d2 = ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.US, SignedBytes.MAX_POWER_OF_TWO, 95, 17, SignedBytes.MAX_POWER_OF_TWO, 92, 4, 92, 84, 69, 9, 89, 86, 105, 84, 13, 71, 17, 9, 83, 73, Ascii.ESC, 8, 95, 92, 83}, "0260d4");
            }
            arrayList2.add(d2);
            if (parseInt > 0) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{79, Ascii.ESC, 80, 12, 7, 85, 2, 72, 94, 85, 65, 3, 14, 11}, "b63cc0") + parseInt);
            }
            if (obj != null) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{26, Ascii.NAK, 92, 95, 75, 84, 3, 9, 87, Ascii.GS, 84, 9, 83, 93, 91, Ascii.ESC, 86, 84, 12, 0}, "788685"));
                this.y.add(obj);
            }
            if (z) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 26, 2, 90, 17, 2, 3, 9, 87, Ascii.GS, 86, 19, 92, 94, 9}, "87f3bc"));
            }
            if (j != 0) {
                ArrayList<String> arrayList4 = this.y;
                arrayList4.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 77, 5, 75, Ascii.NAK, 72, 70, 89, 90, 3, 12}, "1839d9") + (j / 1000.0f));
            }
            if (this.A != null) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{78, Ascii.ESC, 6, 4, Ascii.DC4, 92, 2, 0, Ascii.US, 68, 78, Ascii.SYN, 6, 11}, "c6bab5") + this.A);
            }
            if (obj2 != null) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.NAK, 83, Ascii.ETB, 94, 90, 76, 10, 66, 68, 94, 9, 94, 75, 15, 26, 71, 93, 14, 11, 87, Ascii.GS, 95, Ascii.DC2, 68, 72, Ascii.US, 5, 66, 88, 17, Ascii.SYN, 70, 66, 82, 7, 93, Ascii.NAK, 84, 8, 91, 80, 15, 4, 95, 85, 10}, "082a75") + obj2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN}, "e8f929"));
            }
            if (z3) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{26, 76, Ascii.DC2, 65, 7, 66, Ascii.NAK, 72, 66, 81, 66, Ascii.NAK, 82, 5}, "7aa5f0"));
            }
            long j2 = this.F;
            if (j2 != 0) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{26, Ascii.EM, SignedBytes.MAX_POWER_OF_TWO, 85, 86, Ascii.SYN, 76, Ascii.SYN, 70, 81, 69, Ascii.DC2, 26, SignedBytes.MAX_POWER_OF_TWO, 90, 84, 92, 92}, "74399a") + (j2 / 1000.0f));
            }
            long j3 = this.G;
            if (j3 != 0) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{78, 72, Ascii.ETB, 92, 90, Ascii.NAK, 76, 0, 92, 84, 26, Ascii.DC2, 10, 8, 1, 13}, "ced05b") + (j3 / 1000.0f));
            }
            if (this.H) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.GS, 83, 94, 75, 67, 13, 10, 69, Ascii.GS, 90, 9, 68, 89, 93, 89}, "0027f0"));
            }
            if (this.J != null) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, Ascii.NAK, 12, 15, 70, 66, Ascii.NAK, 72, 65, 92, 86, 16, 81, 5}, "48ea67") + this.J);
            }
            if (this.I != 0) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, Ascii.GS, 88, 76, 86, 94, 14, 72, 70, 66, 86, 5, 94, 13}, "509927") + this.I);
            }
            if (z4) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{79, Ascii.FS, 19, 88, 89, 72, 76, 4, 92, 84, 26, Ascii.SYN, 3, 68, 16, 81}, "b1c481"));
            }
            if (this.B) {
                this.y.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 26, 86, 13, Ascii.RS, 68, Ascii.DC4, 7, Ascii.US, 81, 66, Ascii.DC2, 91, 83, 93, Ascii.SYN, 86, 84, Ascii.NAK, 72, 84, 89, 91, 3}, "478b37"));
            }
        }
        String scheme = Uri.parse(str).getScheme();
        if (TextUtils.isEmpty(scheme) || scheme.equalsIgnoreCase(ijiami_1011.s.s.s.d(new byte[]{82, 81, 91, 82}, "4877d5"))) {
            this.s = 2;
            this.o = str;
        } else {
            this.s = 1;
            this.n = Uri.parse(str);
        }
    }
}
