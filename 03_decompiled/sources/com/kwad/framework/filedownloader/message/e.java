package com.kwad.framework.filedownloader.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private volatile g aBT;
    private volatile b aBU;

    public static final class a {
        private static final e aBV = new e();
    }

    public interface b {
        void r(MessageSnapshot messageSnapshot);
    }

    public static e CQ() {
        return a.aBV;
    }

    public final void a(b bVar) {
        this.aBU = bVar;
        if (bVar == null) {
            this.aBT = null;
        } else {
            this.aBT = new g(5, bVar);
        }
    }

    public final void s(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof com.kwad.framework.filedownloader.message.b) {
            if (this.aBU != null) {
                this.aBU.r(messageSnapshot);
            }
        } else if (this.aBT != null) {
            this.aBT.u(messageSnapshot);
        }
    }
}
