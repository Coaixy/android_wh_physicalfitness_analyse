package s_a.s_a.s_a.c;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s_a.s_a.s_a.c.c;
import s_a.s_a.s_a.c.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class b extends s_a.s_a.s_a.a.b {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f12794a;

        public a(Context context) {
            this.f12794a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.a("2050");
            ArrayList arrayList = new ArrayList();
            arrayList.add("OUID");
            b.this.a(this.f12794a, (List<String>) arrayList, true);
            b.this.f12786a.remove("OUID");
        }
    }

    /* renamed from: s_a.s_a.s_a.c.b$b, reason: collision with other inner class name */
    public static class C1256b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f12795a = new b();
    }

    public final void a(Context context, List<String> list, HashMap<String, String> hashMap) {
        String string = Settings.Secure.getString(context.getContentResolver(), "oplus_omes_stdid_ouid");
        if (TextUtils.isEmpty(string)) {
            h.a("2045");
            return;
        }
        hashMap.put("OUID", string);
        list.remove("OUID");
        s_a.s_a.s_a.c.a.f12793a.execute(new a(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0123, code lost:
    
        if (s_a.s_a.s_a.c.i.b.f12803a.j != false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
    @Override // s_a.s_a.s_a.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.HashMap<java.lang.String, java.lang.String> b(android.content.Context r9, java.util.List<java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.b.b(android.content.Context, java.util.List):java.util.HashMap");
    }

    @Override // s_a.s_a.s_a.a.b
    public void a(Context context, List<String> list, boolean z) {
        (this.b.equals("OP_APP") ? c.b.f12797a : i.b.f12803a).a(context, list, z);
    }
}
