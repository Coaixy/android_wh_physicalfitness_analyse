package s_a.s_a.s_a.a;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s_a.s_a.s_a.c.f;
import s_a.s_a.s_a.c.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public Map<String, f> f12786a = new ConcurrentHashMap();
    public String b;

    public HashMap<String, String> a(Context context, List<String> list) {
        String str;
        String str2;
        f fVar;
        HashMap<String, String> b = b(context, list);
        if (list.isEmpty()) {
            str = "2040";
        } else {
            ArrayList arrayList = new ArrayList();
            if (this.f12786a.isEmpty()) {
                s_a.s_a.s_a.c.a.a(context, this.f12786a);
            }
            for (String str3 : list) {
                String str4 = null;
                if (this.f12786a.containsKey(str3) && (fVar = this.f12786a.get(str3)) != null) {
                    try {
                        if (!fVar.a(str3)) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(str3);
                            h.a("1025");
                            s_a.s_a.s_a.c.a.f12793a.execute(new a(this, context, arrayList2));
                        }
                        str4 = fVar.f12800a;
                    } catch (Exception e) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("1095: ");
                        sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
                        Log.e("IDHelper", sb.toString());
                    }
                }
                if (str4 == null) {
                    arrayList.add(str3);
                }
            }
            if (!arrayList.isEmpty()) {
                h.a("1026");
                a(context, (List<String>) arrayList, false);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String next = it.next();
                f fVar2 = this.f12786a.get(next);
                if (fVar2 == null) {
                    str2 = next == "OUID_STATUS" ? "FALSE" : "";
                } else {
                    if (next.equals("OUID") || next.equals("OUID_STATUS")) {
                        this.f12786a.remove(next);
                    }
                    str2 = fVar2.f12800a;
                }
                b.put(next, str2);
            }
            str = "2025";
        }
        h.a(str);
        return b;
    }

    public HashMap<String, String> b(Context context, List<String> list) {
        return new HashMap<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a2, code lost:
    
        if (r12.equals("APID") != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[Catch: Exception -> 0x008a, IllegalStateException -> 0x008c, TryCatch #2 {IllegalStateException -> 0x008c, Exception -> 0x008a, blocks: (B:21:0x0057, B:30:0x0082, B:38:0x00b1, B:39:0x00b8, B:40:0x00d5, B:44:0x00be, B:45:0x00c6, B:46:0x00ce, B:48:0x008e, B:51:0x0096, B:54:0x009e), top: B:20:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.a.b.a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public boolean b(String str) {
        if (!this.f12786a.isEmpty() && this.f12786a.containsKey(str)) {
            try {
                f fVar = this.f12786a.get(str);
                if (fVar != null) {
                    if (fVar.a(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("1094: ");
                sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
                Log.e("IDHelper", sb.toString());
            }
        }
        return false;
    }

    public void a(Context context, List<String> list, boolean z) {
        throw null;
    }

    public boolean a(String str) {
        return !this.f12786a.isEmpty() && this.f12786a.containsKey(str);
    }
}
