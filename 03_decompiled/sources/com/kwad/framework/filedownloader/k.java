package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.x;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class k implements t {
    private a.InterfaceC0758a azo;
    private a.c azp;
    private Queue<MessageSnapshot> azq;
    private boolean azr = false;

    public k(a.InterfaceC0758a interfaceC0758a, a.c cVar) {
        a(interfaceC0758a, cVar);
    }

    private void a(a.InterfaceC0758a interfaceC0758a, a.c cVar) {
        this.azo = interfaceC0758a;
        this.azp = cVar;
        this.azq = new LinkedBlockingQueue();
    }

    private void ck(int i) {
        if (com.kwad.framework.filedownloader.d.d.cN(i)) {
            if (!this.azq.isEmpty()) {
                MessageSnapshot peek = this.azq.peek();
                com.kwad.framework.filedownloader.f.d.d(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(peek.getId()), Integer.valueOf(this.azq.size()), Byte.valueOf(peek.AG()));
            }
            this.azo = null;
        }
    }

    private void o(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify completed %s", this.azo);
        }
        this.azp.AX();
        p(messageSnapshot);
    }

    private void p(MessageSnapshot messageSnapshot) {
        a.InterfaceC0758a interfaceC0758a = this.azo;
        if (interfaceC0758a == null) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.AG()));
            }
        } else {
            if (!this.azr && interfaceC0758a.AO().AB() != null) {
                this.azq.offer(messageSnapshot);
                j.Bo().a(this);
                return;
            }
            if ((l.isValid() || this.azo.AV()) && messageSnapshot.AG() == 4) {
                this.azp.AX();
            }
            ck(messageSnapshot.AG());
        }
    }

    @Override // com.kwad.framework.filedownloader.t
    public final boolean Br() {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify begin %s", this.azo);
        }
        if (this.azo == null) {
            com.kwad.framework.filedownloader.f.d.d(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.azq.size()));
            return false;
        }
        this.azp.onBegin();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwad.framework.filedownloader.t
    public final void Bs() {
        if (this.azr) {
            return;
        }
        MessageSnapshot poll = this.azq.poll();
        byte AG = poll.AG();
        a.InterfaceC0758a interfaceC0758a = this.azo;
        if (interfaceC0758a == null) {
            return;
        }
        a AO = interfaceC0758a.AO();
        i AB = AO.AB();
        x.a AP = interfaceC0758a.AP();
        ck(AG);
        if (AB == null) {
            return;
        }
        if (AG == 4) {
            try {
                AB.d(AO);
                o(((com.kwad.framework.filedownloader.message.a) poll).CI());
                return;
            } catch (Throwable th) {
                m(AP.n(th));
                return;
            }
        }
        g gVar = AB instanceof g ? (g) AB : null;
        if (AG == -4) {
            AB.c(AO);
            return;
        }
        if (AG == -3) {
            AB.b(AO);
            return;
        }
        if (AG == -2) {
            if (gVar == null) {
                AB.c(AO, poll.CJ(), poll.CK());
                return;
            } else {
                poll.CN();
                poll.CL();
                return;
            }
        }
        if (AG == -1) {
            AB.a(AO, poll.CO());
            return;
        }
        if (AG == 1) {
            if (gVar == null) {
                AB.a(AO, poll.CJ(), poll.CK());
                return;
            } else {
                poll.CN();
                poll.CL();
                return;
            }
        }
        if (AG == 2) {
            if (gVar == null) {
                AB.a(AO, poll.getEtag(), poll.CB(), AO.getSmallFileSoFarBytes(), poll.CK());
                return;
            }
            poll.getEtag();
            poll.CB();
            poll.CL();
            return;
        }
        if (AG == 3) {
            if (gVar != null) {
                poll.CN();
                return;
            } else {
                AB.b(AO, poll.CJ(), AO.getSmallFileTotalBytes());
                return;
            }
        }
        if (AG != 5) {
            if (AG != 6) {
                return;
            }
            AB.a(AO);
        } else if (gVar != null) {
            poll.CO();
            poll.AK();
            poll.CN();
        } else {
            poll.CO();
            poll.AK();
            poll.CJ();
        }
    }

    @Override // com.kwad.framework.filedownloader.t
    public final boolean Bt() {
        return this.azo.AO().AL();
    }

    @Override // com.kwad.framework.filedownloader.t
    public final boolean Bu() {
        return this.azq.peek().AG() == 4;
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void Bv() {
        this.azr = true;
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void b(a.InterfaceC0758a interfaceC0758a, a.c cVar) {
        if (this.azo != null) {
            throw new IllegalStateException(com.kwad.framework.filedownloader.f.f.c("the messenger is working, can't re-appointment for %s", interfaceC0758a));
        }
        a(interfaceC0758a, cVar);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void f(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify pending %s", this.azo);
        }
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void g(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify started %s", this.azo);
        }
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void h(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify connected %s", this.azo);
        }
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void i(MessageSnapshot messageSnapshot) {
        a AO = this.azo.AO();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify progress %s %d %d", AO, Long.valueOf(AO.AD()), Long.valueOf(AO.AF()));
        }
        if (AO.Ay() > 0) {
            p(messageSnapshot);
        } else if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify progress but client not request notify %s", this.azo);
        }
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void j(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify block completed %s %s", this.azo, Thread.currentThread().getName());
        }
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void k(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            a AO = this.azo.AO();
            com.kwad.framework.filedownloader.f.d.c(this, "notify retry %s %d %d %s", this.azo, Integer.valueOf(AO.AJ()), Integer.valueOf(AO.AK()), AO.AI());
        }
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void l(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify warn %s", this.azo);
        }
        this.azp.AX();
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void m(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            a.InterfaceC0758a interfaceC0758a = this.azo;
            com.kwad.framework.filedownloader.f.d.c(this, "notify error %s %s", interfaceC0758a, interfaceC0758a.AO().AI());
        }
        this.azp.AX();
        p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.t
    public final void n(MessageSnapshot messageSnapshot) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "notify paused %s", this.azo);
        }
        this.azp.AX();
        p(messageSnapshot);
    }

    public final String toString() {
        a.InterfaceC0758a interfaceC0758a = this.azo;
        return com.kwad.framework.filedownloader.f.f.c("%d:%s", Integer.valueOf(interfaceC0758a == null ? -1 : interfaceC0758a.AO().getId()), super.toString());
    }
}
