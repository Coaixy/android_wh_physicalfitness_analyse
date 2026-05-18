package com.kwad.framework.filedownloader;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.d;
import com.kwad.framework.filedownloader.x;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements com.kwad.framework.filedownloader.a, a.InterfaceC0758a, d.a {
    private Object ayA;
    private final Object ayJ;
    private final x ayr;
    private final x.a ays;
    private int ayt;
    private ArrayList<Object> ayu;
    private String ayv;
    private String ayw;
    private boolean ayx;
    private com.kwad.framework.filedownloader.d.b ayy;
    private i ayz;
    private final String mUrl;
    private int ayB = 0;
    private boolean ayC = false;
    private boolean ayD = false;
    private int ayE = 100;
    private int ayF = 10;
    private boolean ayG = false;
    volatile int ayH = 0;
    private boolean ayI = false;
    private final Object ayK = new Object();
    private volatile boolean ayL = false;

    public static final class a implements a.b {
        private final c ayM;

        public /* synthetic */ a(c cVar, byte b) {
            this(cVar);
        }

        @Override // com.kwad.framework.filedownloader.a.b
        public final int AW() {
            int id = this.ayM.getId();
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "add the task[%d] to the queue", Integer.valueOf(id));
            }
            h.Bm().c(this.ayM);
            return id;
        }

        private a(c cVar) {
            this.ayM = cVar;
            c.a(cVar, true);
        }
    }

    public c(String str) {
        this.mUrl = str;
        Object obj = new Object();
        this.ayJ = obj;
        d dVar = new d(this, obj);
        this.ayr = dVar;
        this.ays = dVar;
    }

    private boolean AY() {
        return this.ayr.AG() != 0;
    }

    private int AZ() {
        if (!AY()) {
            if (!Ax()) {
                AR();
            }
            this.ayr.Bf();
            return getId();
        }
        if (isRunning()) {
            throw new IllegalStateException(com.kwad.framework.filedownloader.f.f.c("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(getId())));
        }
        throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.ayr.toString());
    }

    private void Ba() {
        if (this.ayy == null) {
            synchronized (this.ayK) {
                try {
                    if (this.ayy == null) {
                        this.ayy = new com.kwad.framework.filedownloader.d.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ boolean a(c cVar, boolean z) {
        cVar.ayI = true;
        return true;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean AA() {
        return this.ayx;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final i AB() {
        return this.ayz;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int AC() {
        return getSmallFileSoFarBytes();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final long AD() {
        return this.ayr.Bg();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int AE() {
        return getSmallFileTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final long AF() {
        return this.ayr.getTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final byte AG() {
        return this.ayr.AG();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean AH() {
        return this.ayG;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final Throwable AI() {
        return this.ayr.AI();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int AJ() {
        return this.ayB;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int AK() {
        return this.ayr.AK();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean AL() {
        return this.ayC;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean AM() {
        return this.ayr.AM();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean AN() {
        return this.ayD;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final com.kwad.framework.filedownloader.a AO() {
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final x.a AP() {
        return this.ays;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final int AQ() {
        return this.ayH;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final void AR() {
        this.ayH = AB() != null ? AB().hashCode() : hashCode();
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final boolean AS() {
        return this.ayL;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final void AT() {
        this.ayL = true;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final void AU() {
        AZ();
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final boolean AV() {
        ArrayList<Object> arrayList = this.ayu;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final a.b Av() {
        return new a(this, (byte) 0);
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean Aw() {
        if (isRunning()) {
            com.kwad.framework.filedownloader.f.d.d(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(getId()));
            return false;
        }
        this.ayH = 0;
        this.ayI = false;
        this.ayL = false;
        this.ayr.reset();
        return true;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean Ax() {
        return this.ayH != 0;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int Ay() {
        return this.ayE;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int Az() {
        return this.ayF;
    }

    @Override // com.kwad.framework.filedownloader.d.a
    public final com.kwad.framework.filedownloader.d.b Bb() {
        return this.ayy;
    }

    @Override // com.kwad.framework.filedownloader.d.a
    public final a.InterfaceC0758a Bc() {
        return this;
    }

    @Override // com.kwad.framework.filedownloader.d.a
    public final ArrayList<Object> Bd() {
        return this.ayu;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a bR(String str) {
        return c(str, false);
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a bS(String str) {
        if (this.ayy == null) {
            synchronized (this.ayK) {
                try {
                    if (this.ayy == null) {
                        return this;
                    }
                } finally {
                }
            }
        }
        this.ayy.cd(str);
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a bs(boolean z) {
        this.ayG = true;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a bt(boolean z) {
        this.ayC = z;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a bu(boolean z) {
        this.ayD = z;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a c(String str, boolean z) {
        this.ayv = str;
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "setPath %s", str);
        }
        this.ayx = z;
        if (z) {
            this.ayw = null;
        } else {
            this.ayw = new File(str).getName();
        }
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean cancel() {
        return pause();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a cf(int i) {
        this.ayB = 3;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final boolean cg(int i) {
        return getId() == i;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final void free() {
        this.ayr.free();
        if (h.Bm().a(this)) {
            this.ayL = false;
        }
    }

    @Override // com.kwad.framework.filedownloader.a
    public final String getFilename() {
        return this.ayw;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int getId() {
        int i = this.ayt;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.ayv) || TextUtils.isEmpty(this.mUrl)) {
            return 0;
        }
        int g = com.kwad.framework.filedownloader.f.f.g(this.mUrl, this.ayv, this.ayx);
        this.ayt = g;
        return g;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final String getPath() {
        return this.ayv;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int getSmallFileSoFarBytes() {
        if (this.ayr.Bg() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.ayr.Bg();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int getSmallFileTotalBytes() {
        if (this.ayr.getTotalBytes() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.ayr.getTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int getSpeed() {
        return this.ayr.getSpeed();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final long getStatusUpdateTime() {
        return this.ayr.getStatusUpdateTime();
    }

    @Override // com.kwad.framework.filedownloader.a
    public final Object getTag() {
        return this.ayA;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final String getTargetFilePath() {
        return com.kwad.framework.filedownloader.f.f.a(getPath(), AA(), getFilename());
    }

    @Override // com.kwad.framework.filedownloader.a
    public final String getUrl() {
        return this.mUrl;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a i(Object obj) {
        this.ayA = obj;
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a.InterfaceC0758a
    public final boolean isOver() {
        return com.kwad.framework.filedownloader.d.d.cN(AG());
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean isRunning() {
        if (r.BF().BJ().d(this)) {
            return true;
        }
        return com.kwad.framework.filedownloader.d.d.cO(AG());
    }

    @Override // com.kwad.framework.filedownloader.a
    public final boolean pause() {
        boolean pause;
        synchronized (this.ayJ) {
            pause = this.ayr.pause();
        }
        return pause;
    }

    @Override // com.kwad.framework.filedownloader.d.a
    public final void setFileName(String str) {
        this.ayw = str;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final int start() {
        if (this.ayI) {
            throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
        }
        return AZ();
    }

    public final String toString() {
        return com.kwad.framework.filedownloader.f.f.c("%d@%s", Integer.valueOf(getId()), super.toString());
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a x(String str, String str2) {
        Ba();
        this.ayy.z(str, str2);
        return this;
    }

    @Override // com.kwad.framework.filedownloader.a
    public final com.kwad.framework.filedownloader.a a(i iVar) {
        this.ayz = iVar;
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "setListener %s", iVar);
        }
        return this;
    }
}
