package ms.bz.bd.c.Pgl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class u1 {
    private static volatile u1 st;
    private Throwable ix = null;

    private u1() {
    }

    public static u1 st() {
        if (st == null) {
            synchronized (u1.class) {
                try {
                    if (st == null) {
                        st = new u1();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public final synchronized Throwable ix() {
        return this.ix;
    }
}
