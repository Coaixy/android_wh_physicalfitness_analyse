package s_a.s_a.s_a.b;

import android.app.OplusNotificationManager;
import android.os.Build;
import android.util.Log;
import com.android.id.impl.IdProviderImpl;
import s_a.s_a.s_a.c.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public IdProviderImpl f12790a;
    public OplusNotificationManager b = null;

    /* renamed from: s_a.s_a.s_a.b.a$a, reason: collision with other inner class name */
    public static class C1254a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f12791a = new a();
    }

    public a() {
        this.f12790a = null;
        int i = Build.VERSION.SDK_INT;
        if (i != 31 && i != 32) {
            try {
                this.f12790a = new IdProviderImpl();
                return;
            } catch (Error | Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("1084: ");
                sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
                h.b(sb.toString());
            }
        }
        a();
    }

    public final void a() {
        try {
            this.b = new OplusNotificationManager();
        } catch (Error | Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1085: ");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
        }
    }
}
