package com.opos.mobad.template.i;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {
    public static final d a(Context context, j jVar, int i) {
        return j.SHAKE == jVar ? new q(context, i) : j.SLIDE_UP == jVar ? new s(context, jVar, i) : new k(context, jVar);
    }

    public static final d b(Context context, j jVar, int i) {
        return j.SHAKE == jVar ? new r(context, i) : j.SLIDE_UP == jVar ? new t(context, jVar, i) : new l(context, jVar);
    }
}
