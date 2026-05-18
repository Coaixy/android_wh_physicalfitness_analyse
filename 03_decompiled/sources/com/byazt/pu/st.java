package com.byazt.pu;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.hd.re;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.oq.st;
import com.byazt.qh.m;
import com.byazt.qz.eb;
import com.byazt.rk.ix;
import com.byazt.to.k;
import com.byazt.to.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.push.g.s;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_SEI_IMMEDIATELY_BEFORE_FIRSTFRAME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l {
    public static AtomicReference<ix> eb = new AtomicReference<>(null);
    public static volatile File l;
    public static volatile st st;
    public AtomicBoolean ix = new AtomicBoolean(false);
    public AtomicBoolean k = new AtomicBoolean(false);

    public static st ix() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            if (eb.get() != null) {
                return;
            }
            File file = new File(st(), "package_ugen_temp.json");
            long length = file.length();
            Long valueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    eb.set(ix.ix(new JSONObject(new String(bArr, s.b))));
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ax.l("PlayComponentEngineCacheManager", "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException e) {
                                ax.st(e);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                                ax.st(e2);
                            }
                        }
                        throw th3;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e3) {
                    ax.st(e3);
                }
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    public boolean dm() {
        AtomicBoolean atomicBoolean = this.k;
        return atomicBoolean != null && atomicBoolean.get();
    }

    public void eb() {
        l.ix(st(), eb.get(), "package_ugen_temp.json");
        eb.set(null);
    }

    public void k() {
        try {
            if (this.ix.get()) {
                return;
            }
            boolean z = true;
            this.ix.set(true);
            ix ixVar = new ix(jf.st().st(2));
            ix ixVar2 = eb.get();
            if (!ixVar.re()) {
                this.ix.set(false);
                return;
            }
            if (!l.st(ixVar2, ixVar.l())) {
                this.ix.set(false);
                return;
            }
            q.re().post(new Runnable() { // from class: com.byazt.pu.st.2
                @Override // java.lang.Runnable
                public void run() {
                    eb.st().ix();
                }
            });
            List<st.C0243st> ix = ix(ixVar, ixVar2);
            if (ix == null) {
                z = false;
            }
            if (ix == null) {
                this.ix.set(false);
            }
            if (z && st(ixVar.getResources())) {
                eb.set(ixVar);
                l.st(st(), eb.get(), "package_ugen_temp.json");
                ix(ix);
            }
            mi();
            this.ix.set(false);
        } catch (Throwable unused) {
        }
    }

    public void l() {
        mi.st(new lg("enginecache-init") { // from class: com.byazt.pu.st.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    st.this.lg();
                    st.this.mi();
                    st.this.k();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void mi() {
        ix ixVar = eb.get();
        if (ixVar == null || !ixVar.re()) {
            return;
        }
        boolean st2 = st(ixVar.getResources());
        if (!st2) {
            eb();
        }
        this.k.set(st2);
    }

    public void re() {
        try {
            eb();
            File st2 = st();
            if (st2 == null || !st2.exists()) {
                return;
            }
            if (st2.getParentFile() != null) {
                com.byazt.hd.mi.l(st2.getParentFile());
            } else {
                com.byazt.hd.mi.l(st2);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.to.l
    public File st() {
        if (l == null) {
            try {
                File file = new File(new File(k.st(), "tt_ugen_pkg"), "engine");
                file.mkdirs();
                l = file;
            } catch (Throwable th) {
                ax.l("PlayComponentEngineCacheManager", "ge", th);
            }
        }
        return l;
    }

    private File ix(String str) {
        ix ixVar;
        if (!dm() || (ixVar = eb.get()) == null) {
            return null;
        }
        for (st.C0243st c0243st : ixVar.getResources()) {
            if (c0243st.st() != null && c0243st.st().equals(str)) {
                File file = new File(st(), re.ix(c0243st.st()));
                String st2 = re.st(file);
                if (c0243st.ix() == null || !c0243st.ix().equals(st2)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public WebResourceResponse st(WebView webView, m.st stVar, String str) {
        File ix;
        try {
            if (TextUtils.isEmpty(str) || stVar == m.st.IMAGE || (ix = ix(str)) == null) {
                return null;
            }
            return new WebResourceResponse(stVar.getType(), s.b, new FileInputStream(ix));
        } catch (Throwable th) {
            ax.l("PlayComponentEngineCacheManager", "grwe", th);
            return null;
        }
    }
}
