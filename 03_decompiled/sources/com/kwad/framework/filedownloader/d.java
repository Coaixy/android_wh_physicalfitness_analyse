package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.s;
import com.kwad.framework.filedownloader.x;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements a.c, x, x.a, x.b {
    private final Object ayJ;
    private t ayN;
    private final a ayO;
    private volatile long ayQ;
    private final s.b ayS;
    private final s.a ayT;
    private long ayU;
    private long ayV;
    private int ayW;
    private boolean ayX;
    private boolean ayY;
    private String ayZ;
    private volatile byte ayP = 0;
    private Throwable ayR = null;
    private boolean aza = false;

    public interface a {
        com.kwad.framework.filedownloader.d.b Bb();

        a.InterfaceC0758a Bc();

        ArrayList<Object> Bd();

        void setFileName(String str);
    }

    public d(a aVar, Object obj) {
        this.ayJ = obj;
        this.ayO = aVar;
        b bVar = new b();
        this.ayS = bVar;
        this.ayT = bVar;
        this.ayN = new k(aVar.Bc(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(MessageSnapshot messageSnapshot) {
        com.kwad.framework.filedownloader.a AO = this.ayO.Bc().AO();
        byte AG = messageSnapshot.AG();
        b(AG);
        this.ayX = messageSnapshot.AM();
        if (AG == -4) {
            this.ayS.reset();
            int ch = h.Bm().ch(AO.getId());
            if (ch + ((ch > 1 || !AO.AA()) ? 0 : h.Bm().ch(com.kwad.framework.filedownloader.f.f.C(AO.getUrl(), AO.getTargetFilePath()))) <= 1) {
                byte cm = n.Bx().cm(AO.getId());
                com.kwad.framework.filedownloader.f.d.d(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(AO.getId()), Integer.valueOf(cm));
                if (com.kwad.framework.filedownloader.d.d.cO(cm)) {
                    b((byte) 1);
                    this.ayV = messageSnapshot.CL();
                    long CN = messageSnapshot.CN();
                    this.ayU = CN;
                    this.ayS.start(CN);
                    this.ayN.f(((MessageSnapshot.a) messageSnapshot).CP());
                    return;
                }
            }
            h.Bm().a(this.ayO.Bc(), messageSnapshot);
            return;
        }
        if (AG == -3) {
            this.aza = messageSnapshot.CM();
            this.ayU = messageSnapshot.CL();
            this.ayV = messageSnapshot.CL();
            h.Bm().a(this.ayO.Bc(), messageSnapshot);
            return;
        }
        if (AG == -1) {
            this.ayR = messageSnapshot.CO();
            this.ayU = messageSnapshot.CN();
            h.Bm().a(this.ayO.Bc(), messageSnapshot);
            return;
        }
        if (AG == 1) {
            this.ayU = messageSnapshot.CN();
            this.ayV = messageSnapshot.CL();
            this.ayN.f(messageSnapshot);
            return;
        }
        if (AG == 2) {
            this.ayV = messageSnapshot.CL();
            this.ayY = messageSnapshot.CB();
            this.ayZ = messageSnapshot.getEtag();
            String fileName = messageSnapshot.getFileName();
            if (fileName != null) {
                if (AO.getFilename() != null) {
                    com.kwad.framework.filedownloader.f.d.d(this, "already has mFilename[%s], but assign mFilename[%s] again", AO.getFilename(), fileName);
                }
                this.ayO.setFileName(fileName);
            }
            this.ayS.start(this.ayU);
            this.ayN.h(messageSnapshot);
            return;
        }
        if (AG == 3) {
            this.ayU = messageSnapshot.CN();
            this.ayS.X(messageSnapshot.CN());
            this.ayN.i(messageSnapshot);
        } else if (AG != 5) {
            if (AG != 6) {
                return;
            }
            this.ayN.g(messageSnapshot);
        } else {
            this.ayU = messageSnapshot.CN();
            this.ayR = messageSnapshot.CO();
            this.ayW = messageSnapshot.AK();
            this.ayS.reset();
            this.ayN.k(messageSnapshot);
        }
    }

    private int getId() {
        return this.ayO.Bc().AO().getId();
    }

    private void prepare() {
        File file;
        com.kwad.framework.filedownloader.a AO = this.ayO.Bc().AO();
        if (AO.getPath() == null) {
            AO.bR(com.kwad.framework.filedownloader.f.f.ci(AO.getUrl()));
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "save Path is null to %s", AO.getPath());
            }
        }
        if (AO.AA()) {
            file = new File(AO.getPath());
        } else {
            String cm = com.kwad.framework.filedownloader.f.f.cm(AO.getPath());
            if (cm == null) {
                throw new InvalidParameterException(com.kwad.framework.filedownloader.f.f.c("the provided mPath[%s] is invalid, can't find its directory", AO.getPath()));
            }
            file = new File(cm);
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(com.kwad.framework.filedownloader.f.f.c("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
        }
    }

    @Override // com.kwad.framework.filedownloader.x
    public final byte AG() {
        return this.ayP;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final Throwable AI() {
        return this.ayR;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final int AK() {
        return this.ayW;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final boolean AM() {
        return this.ayX;
    }

    @Override // com.kwad.framework.filedownloader.a.c
    public final void AX() {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.e(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(AG()));
        }
        this.ayS.end(this.ayU);
        if (this.ayO.Bd() != null) {
            ArrayList arrayList = (ArrayList) this.ayO.Bd().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.get(i);
            }
        }
        r.BF().BJ().e(this.ayO.Bc());
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final t Be() {
        return this.ayN;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final void Bf() {
        synchronized (this.ayJ) {
            try {
                if (this.ayP != 0) {
                    com.kwad.framework.filedownloader.f.d.d(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(getId()), Byte.valueOf(this.ayP));
                    return;
                }
                b((byte) 10);
                a.InterfaceC0758a Bc = this.ayO.Bc();
                com.kwad.framework.filedownloader.a AO = Bc.AO();
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.e(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", AO.getUrl(), AO.getPath(), AO.AB(), AO.getTag());
                }
                try {
                    prepare();
                    q.BD().a(this);
                } catch (Throwable th) {
                    h.Bm().b(Bc);
                    h.Bm().a(Bc, n(th));
                }
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.e(this, "the task[%d] has been into the launch pool.", Integer.valueOf(getId()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.x
    public final long Bg() {
        return this.ayU;
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final boolean a(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.d.d.x(AG(), messageSnapshot.AG())) {
            e(messageSnapshot);
            return true;
        }
        if (!com.kwad.framework.filedownloader.f.d.aCM) {
            return false;
        }
        com.kwad.framework.filedownloader.f.d.c(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.ayP), Byte.valueOf(AG()), Integer.valueOf(getId()));
        return false;
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final boolean b(MessageSnapshot messageSnapshot) {
        byte AG = AG();
        byte AG2 = messageSnapshot.AG();
        if (-2 == AG && com.kwad.framework.filedownloader.d.d.cO(AG2)) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(getId()));
            }
            return true;
        }
        if (com.kwad.framework.filedownloader.d.d.y(AG, AG2)) {
            e(messageSnapshot);
            return true;
        }
        if (!com.kwad.framework.filedownloader.f.d.aCM) {
            return false;
        }
        com.kwad.framework.filedownloader.f.d.c(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.ayP), Byte.valueOf(AG()), Integer.valueOf(getId()));
        return false;
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final boolean c(MessageSnapshot messageSnapshot) {
        if (!com.kwad.framework.filedownloader.d.d.f(this.ayO.Bc().AO())) {
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final boolean d(MessageSnapshot messageSnapshot) {
        if (!this.ayO.Bc().AO().AA() || messageSnapshot.AG() != -4 || AG() != 2) {
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final void free() {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "free the task %d, when the status is %d", Integer.valueOf(getId()), Byte.valueOf(this.ayP));
        }
        b((byte) 0);
    }

    @Override // com.kwad.framework.filedownloader.s.a
    public final int getSpeed() {
        return this.ayT.getSpeed();
    }

    @Override // com.kwad.framework.filedownloader.x
    public final long getStatusUpdateTime() {
        return this.ayQ;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final long getTotalBytes() {
        return this.ayV;
    }

    @Override // com.kwad.framework.filedownloader.x.a
    public final MessageSnapshot n(Throwable th) {
        b((byte) -1);
        this.ayR = th;
        return com.kwad.framework.filedownloader.message.f.a(getId(), Bg(), th);
    }

    @Override // com.kwad.framework.filedownloader.a.c
    public final void onBegin() {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.e(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(AG()));
        }
    }

    @Override // com.kwad.framework.filedownloader.x
    public final boolean pause() {
        if (com.kwad.framework.filedownloader.d.d.cN(AG())) {
            if (!com.kwad.framework.filedownloader.f.d.aCM) {
                return false;
            }
            com.kwad.framework.filedownloader.f.d.c(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(AG()), Integer.valueOf(this.ayO.Bc().AO().getId()));
            return false;
        }
        b((byte) -2);
        a.InterfaceC0758a Bc = this.ayO.Bc();
        com.kwad.framework.filedownloader.a AO = Bc.AO();
        q.BD().b(this);
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.e(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(getId()));
        }
        r.BF();
        if (r.BH()) {
            n.Bx().cl(AO.getId());
        } else if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(AO.getId()));
        }
        h.Bm().b(Bc);
        h.Bm().a(Bc, com.kwad.framework.filedownloader.message.f.e(AO));
        r.BF().BJ().e(Bc);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.x
    public final void reset() {
        this.ayR = null;
        this.ayZ = null;
        this.ayY = false;
        this.ayW = 0;
        this.aza = false;
        this.ayX = false;
        this.ayU = 0L;
        this.ayV = 0L;
        this.ayS.reset();
        if (com.kwad.framework.filedownloader.d.d.cN(this.ayP)) {
            this.ayN.Bv();
            this.ayN = new k(this.ayO.Bc(), this);
        } else {
            this.ayN.b(this.ayO.Bc(), this);
        }
        b((byte) 0);
    }

    @Override // com.kwad.framework.filedownloader.x.b
    public final void start() {
        if (this.ayP != 10) {
            com.kwad.framework.filedownloader.f.d.d(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(getId()), Byte.valueOf(this.ayP));
            return;
        }
        a.InterfaceC0758a Bc = this.ayO.Bc();
        com.kwad.framework.filedownloader.a AO = Bc.AO();
        v BJ = r.BF().BJ();
        try {
            if (BJ.f(Bc)) {
                return;
            }
            synchronized (this.ayJ) {
                try {
                    if (this.ayP != 10) {
                        com.kwad.framework.filedownloader.f.d.d(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(getId()), Byte.valueOf(this.ayP));
                        return;
                    }
                    b((byte) 11);
                    h.Bm().b(Bc);
                    if (com.kwad.framework.filedownloader.f.c.a(AO.getId(), AO.getTargetFilePath(), AO.AH(), true)) {
                        return;
                    }
                    boolean a2 = n.Bx().a(AO.getUrl(), AO.getPath(), AO.AA(), AO.Ay(), AO.Az(), AO.AJ(), AO.AH(), this.ayO.Bb(), AO.AN());
                    if (this.ayP == -2) {
                        com.kwad.framework.filedownloader.f.d.d(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(getId()));
                        if (a2) {
                            n.Bx().cl(getId());
                            return;
                        }
                        return;
                    }
                    if (a2) {
                        BJ.e(Bc);
                        return;
                    }
                    if (BJ.f(Bc)) {
                        return;
                    }
                    MessageSnapshot n = n(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                    if (h.Bm().a(Bc)) {
                        BJ.e(Bc);
                        h.Bm().b(Bc);
                    }
                    h.Bm().a(Bc, n);
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            h.Bm().a(Bc, n(th));
        }
    }

    private void b(byte b) {
        this.ayP = b;
        this.ayQ = System.currentTimeMillis();
    }
}
