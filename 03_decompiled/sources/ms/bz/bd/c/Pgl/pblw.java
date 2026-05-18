package ms.bz.bd.c.Pgl;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblw {
    private static final pblw st = new pblw();
    private Context ix;

    public static pblw st() {
        return st;
    }

    public final Context ix() {
        return this.ix;
    }

    public final void st(Context context) {
        this.ix = context != null ? context.getApplicationContext() : null;
    }
}
