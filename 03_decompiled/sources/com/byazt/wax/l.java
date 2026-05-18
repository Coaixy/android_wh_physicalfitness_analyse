package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.wax.c;
import com.byazt.wax.iy;

@com.byazt.od.st(st = {0, 1, 201, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l<SERVICE> implements iy {
    public ix<Boolean> ix = new ix<Boolean>() { // from class: com.byazt.wax.l.1
        @Override // com.byazt.wax.ix
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean st(Object... objArr) {
            return Boolean.valueOf(dm.st((Context) objArr[0], l.this.st));
        }
    };
    public final String st;

    public l(String str) {
        this.st = str;
    }

    @Override // com.byazt.wax.iy
    public boolean ix(Context context) {
        if (context == null) {
            return false;
        }
        return this.ix.ix(context).booleanValue();
    }

    @Override // com.byazt.wax.iy
    public iy.st l(Context context) {
        return st((String) new c(context, st(context), st()).st());
    }

    public abstract Intent st(Context context);

    public abstract c.ix<SERVICE, String> st();

    private iy.st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        iy.st stVar = new iy.st();
        stVar.ix = str;
        return stVar;
    }
}
