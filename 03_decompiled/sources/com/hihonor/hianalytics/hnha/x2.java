package com.hihonor.hianalytics.hnha;

import com.hihonor.hianalytics.util.SystemUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class x2 implements r3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f5138a;
    private final boolean b;
    private final boolean c;
    private final u2[] d = new u2[4];

    public x2(String str, boolean z) {
        this.f5138a = str;
        this.b = z;
        this.c = "_default_config_tag".equals(str);
    }

    private int a(Map<String, Map<String, List<g1>>> map) {
        if (map == null) {
            return 0;
        }
        Iterator<Map<String, List<g1>>> it = map.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator<List<g1>> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                List<g1> next = it2.next();
                i += next == null ? 0 : next.size();
            }
        }
        return i;
    }

    @Override // java.lang.Runnable
    public void run() {
        long a2 = com.hihonor.hianalytics.util.r.a();
        String replace = UUID.randomUUID().toString().replace("-", "");
        h.q(this.f5138a, u.a("statSelfDataId_" + this.f5138a, "", true, replace));
        com.hihonor.hianalytics.util.k.a(300L);
        if (!this.b) {
            com.hihonor.hianalytics.module.a.b(this.f5138a);
        }
        long a3 = com.hihonor.hianalytics.util.r.a() - a2;
        if (this.c) {
            a(0);
        } else {
            for (int i = 0; i <= 3; i++) {
                a(i);
            }
        }
        j2.c("KVMigrationTask", "migrateEvent haSpendTime=(" + com.hihonor.hianalytics.util.r.b(a3) + "," + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - a2) - a3) + "),isFirstTag=" + this.b + ",isDefaultTag=" + this.c + ",tag=" + this.f5138a + ",operationDesc=" + this.d[0] + ",maintenanceDesc=" + this.d[1] + ",preInstallDesc=" + this.d[2] + ",diffDesc=" + this.d[3]);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.hihonor.hianalytics.hnha.n0> a(@androidx.annotation.Nullable java.util.Map<java.lang.String, java.util.List<com.hihonor.hianalytics.hnha.g1>> r24, int r25) {
        /*
            r23 = this;
            r1 = r23
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            if (r24 != 0) goto La
            return r2
        La:
            java.util.Set r0 = r24.entrySet()
            java.util.Iterator r3 = r0.iterator()
            r4 = r25
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r5 = r0.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L14
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L2f
            goto L14
        L2f:
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r6 = "common_nc"
            java.lang.String r7 = ""
            java.lang.String r0 = com.hihonor.hianalytics.util.p.a(r6, r0, r7)
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            r7 = 0
            r8 = 21
            if (r6 != 0) goto L7b
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5e
            r6.<init>(r0)     // Catch: org.json.JSONException -> L5e
            java.lang.String r0 = "headerEx"
            org.json.JSONObject r9 = r6.getJSONObject(r0)     // Catch: org.json.JSONException -> L5e
            java.lang.String r0 = "commonEx"
            org.json.JSONObject r7 = r6.getJSONObject(r0)     // Catch: org.json.JSONException -> L5c
            r8 = 22
        L59:
            r0 = r7
            r7 = r9
            goto L7c
        L5c:
            r0 = move-exception
            goto L60
        L5e:
            r0 = move-exception
            r9 = r7
        L60:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r10 = "convertRecordToEvent illegalExHashValueFailE="
            r6.append(r10)
            java.lang.String r0 = com.hihonor.hianalytics.util.SystemUtils.getDesensitizedException(r0)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            java.lang.String r6 = "KVMigrationTask"
            com.hihonor.hianalytics.hnha.j2.g(r6, r0)
            goto L59
        L7b:
            r0 = r7
        L7c:
            java.lang.String r6 = com.hihonor.hianalytics.util.r.e()
            java.util.Iterator r5 = r5.iterator()
        L84:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L14
            java.lang.Object r9 = r5.next()
            com.hihonor.hianalytics.hnha.g1 r9 = (com.hihonor.hianalytics.hnha.g1) r9
            if (r9 != 0) goto L93
            goto L84
        L93:
            java.lang.String r18 = r9.a()
            boolean r10 = android.text.TextUtils.isEmpty(r18)
            if (r10 == 0) goto L9e
            goto L84
        L9e:
            java.lang.String r13 = r9.c()
            java.lang.String r10 = r9.d()
            r11 = 0
            long r15 = com.hihonor.hianalytics.util.b.a(r10, r11)
            java.lang.String r19 = r9.f()
            java.lang.String r10 = r9.e()
            java.lang.String r9 = r9.b()
            boolean r11 = android.text.TextUtils.isEmpty(r10)
            r12 = 0
            if (r11 == 0) goto Lc2
            r20 = r12
            goto Lce
        Lc2:
            boolean r10 = com.hihonor.hianalytics.util.b.a(r10, r12)
            if (r10 == 0) goto Lcc
            r10 = 1
        Lc9:
            r20 = r10
            goto Lce
        Lcc:
            r10 = 2
            goto Lc9
        Lce:
            boolean r10 = r1.c
            if (r10 == 0) goto Ld6
            int r4 = com.hihonor.hianalytics.util.g.c(r9)
        Ld6:
            com.hihonor.hianalytics.hnha.n0 r9 = new com.hihonor.hianalytics.hnha.n0
            java.lang.String r11 = r1.f5138a
            r10 = r9
            r12 = r4
            r14 = r8
            r17 = r6
            r21 = r7
            r22 = r0
            r10.<init>(r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22)
            r2.add(r9)
            goto L84
        Lea:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.x2.a(java.util.Map, int):java.util.List");
    }

    private void a(int i) {
        String str;
        Map<String, Map<String, List<g1>>> hashMap;
        Map<String, Map<String, List<g1>>> hashMap2;
        if (!this.c && !h.f(this.f5138a, i)) {
            j2.a("KVMigrationTask", "checkAndDoMigration tag=" + this.f5138a + ",type=" + i + " not have config");
            return;
        }
        this.d[i] = new u2(this.f5138a, i);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5138a);
        if (this.c) {
            str = "";
        } else {
            str = "-" + com.hihonor.hianalytics.util.g.a(i);
        }
        sb.append(str);
        String sb2 = sb.toString();
        if (u.a(this.f5138a, i, true)) {
            j2.a("KVMigrationTask", "checkAndDoMigration tag=" + this.f5138a + ",type=" + i + " sp already done");
        } else {
            a(h1.a(SystemUtils.getContext(), sb2, false), e1.a(SystemUtils.getContext(), sb2, false), true, i, sb2);
        }
        if (u.a(this.f5138a, i, false)) {
            j2.a("KVMigrationTask", "checkAndDoMigration tag=" + this.f5138a + ",type=" + i + " mmkv already done");
            return;
        }
        try {
            hashMap = h1.b(SystemUtils.getContext(), sb2, false);
        } catch (RuntimeException e) {
            j2.a("KVMigrationTask", "checkAndDoMigration type=" + i + ",userDataFail=" + SystemUtils.getDesensitizedException(e));
            hashMap = new HashMap<>();
        }
        Map<String, Map<String, List<g1>>> map = hashMap;
        try {
            hashMap2 = e1.b(SystemUtils.getContext(), sb2, false);
        } catch (RuntimeException e2) {
            j2.a("KVMigrationTask", "checkAndDoMigration type=" + i + ",appActionDataFail=" + SystemUtils.getDesensitizedException(e2));
            hashMap2 = new HashMap<>();
        }
        a(map, hashMap2, false, i, sb2);
    }

    private void a(Map<String, Map<String, List<g1>>> map, Map<String, Map<String, List<g1>>> map2, boolean z, int i, String str) {
        if (map == null || map2 == null) {
            this.d[i].a(true);
            j2.a("KVMigrationTask", "doMigrate tag=" + this.f5138a + ",type=" + i + ",isSp=" + z + " not ready");
            return;
        }
        int a2 = a(map);
        int a3 = a(map2);
        if (a2 != 0 || a3 != 0) {
            y1.a(map, map2);
            List<n0> a4 = a(map2.get(str), i);
            u.a(this.f5138a, i, z, true);
            if (z) {
                com.hihonor.hianalytics.util.p.a(str, false);
            } else {
                com.hihonor.hianalytics.util.m.a(str, false);
            }
            j2.a("KVMigrationTask", "doMigrate tag=" + this.f5138a + ",type=" + i + ",isSp=" + z + ",usersDataSize=" + a2 + ",failDataSize=" + a3 + ",totalSize=" + a4.size());
            this.d[i].a(z, a2, a3, a4.size());
            p2.c().b(a4);
            return;
        }
        u.a(this.f5138a, i, z, true);
        this.d[i].a(z, 0, 0, 0);
        j2.a("KVMigrationTask", "doMigrate tag=" + this.f5138a + ",type=" + i + ",isSp=" + z + " total zero");
    }
}
