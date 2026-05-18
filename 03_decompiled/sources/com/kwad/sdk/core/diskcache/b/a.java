package com.kwad.sdk.core.diskcache.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.bg;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private com.kwad.sdk.core.diskcache.a.a aRg;

    /* renamed from: com.kwad.sdk.core.diskcache.b.a$a, reason: collision with other inner class name */
    public static final class C0784a {
        static final a aRh = new a(0);
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static a Lr() {
        return C0784a.aRh;
    }

    private boolean Ls() {
        init(((f) ServiceProvider.get(f.class)).getContext());
        return this.aRg == null;
    }

    @Nullable
    private File ep(String str) {
        if (Ls() || TextUtils.isEmpty(str)) {
            return null;
        }
        return b.a(this.aRg, str);
    }

    private synchronized void init(Context context) {
        if (this.aRg != null || context == null) {
            return;
        }
        try {
            this.aRg = com.kwad.sdk.core.diskcache.a.a.a(bg.ed(context), 1, 1, 209715200L);
        } catch (Throwable unused) {
        }
    }

    public final boolean a(String str, a.C0792a c0792a) {
        File ep;
        if (!Ls() && !TextUtils.isEmpty(str)) {
            String eq = c.eq(str);
            if (b.a(this.aRg, str, eq, c0792a) && (ep = ep(eq)) != null && ep.exists()) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String str, @NonNull String str2, a.C0792a c0792a) {
        File ep;
        if (!Ls() && !TextUtils.isEmpty(str)) {
            String eq = c.eq(str2);
            if (b.a(this.aRg, str, eq, c0792a) && (ep = ep(eq)) != null && ep.exists()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final File cM(String str) {
        if (Ls() || TextUtils.isEmpty(str)) {
            return null;
        }
        return ep(c.eq(str));
    }

    public final void delete() {
        if (Ls()) {
            return;
        }
        try {
            this.aRg.delete();
        } catch (IOException unused) {
        }
    }

    public final void eo(String str) {
        if (Ls() || TextUtils.isEmpty(str)) {
            return;
        }
        b.a(this.aRg, str, c.eq(str));
    }

    public final boolean remove(String str) {
        if (Ls()) {
            return false;
        }
        try {
            az.aB(str, "cacheKey is not allowed empty");
            return this.aRg.remove(c.eq(str));
        } catch (IOException unused) {
            return false;
        }
    }

    private a() {
    }
}
