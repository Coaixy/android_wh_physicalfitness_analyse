package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class at extends as {

    public static abstract class a implements as.a {
        @Override // com.amap.api.col.3nsl.as.a
        public final boolean a(as asVar) {
            return a((at) asVar);
        }

        public abstract boolean a(at atVar);

        @Override // com.amap.api.col.3nsl.as.a
        public final boolean b(as asVar) {
            return b((at) asVar);
        }

        public abstract boolean b(at atVar);

        @Override // com.amap.api.col.3nsl.as.a
        public final void c(as asVar) {
            c((at) asVar);
        }

        public abstract void c(at atVar);
    }

    public at(Context context, a aVar) {
        super(context, aVar);
    }

    public final float j() {
        return (float) (((Math.atan2(g(), f()) - Math.atan2(e(), d())) * 180.0d) / 3.141592653589793d);
    }
}
