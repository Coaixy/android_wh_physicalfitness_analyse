package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b5;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t4 {
    public String b;

    /* renamed from: a, reason: collision with root package name */
    public final Set<b5.b> f6890a = new CopyOnWriteArraySet();
    public boolean c = false;

    public class a implements b5.b {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f6891a;
        public final /* synthetic */ AtomicInteger b;
        public final /* synthetic */ b c;
        public final /* synthetic */ MimoAdInfo d;
        public final /* synthetic */ z4 e;
        public final /* synthetic */ AtomicInteger f;
        public final /* synthetic */ int g;

        public a(List list, AtomicInteger atomicInteger, b bVar, MimoAdInfo mimoAdInfo, z4 z4Var, AtomicInteger atomicInteger2, int i) {
            this.f6891a = list;
            this.b = atomicInteger;
            this.c = bVar;
            this.d = mimoAdInfo;
            this.e = z4Var;
            this.f = atomicInteger2;
            this.g = i;
        }

        @Override // com.miui.zeus.mimo.sdk.b5.b
        public void a(String str) {
            if (!t4.this.c && this.f6891a.contains(str) && this.f.incrementAndGet() == this.g) {
                t4.a(t4.this, this);
                b bVar = this.c;
                if (bVar != null) {
                    ((l3) bVar).a(this.d, new v6(MimoAdError.ERROR_3000));
                }
            }
        }

        @Override // com.miui.zeus.mimo.sdk.b5.b
        public void b(String str) {
            if (t4.this.c || !this.f6891a.contains(str)) {
                return;
            }
            if (this.b.incrementAndGet() == 1) {
                t4.a(t4.this, this);
                b bVar = this.c;
                if (bVar != null) {
                    ((l3) bVar).f6786a.a();
                }
            }
            ArrayList arrayList = new ArrayList();
            if (com.miui.zeus.mimo.sdk.b.h(this.d.A)) {
                arrayList.add(this.d.A);
            }
            if (!this.d.c().isEmpty()) {
                arrayList.addAll(this.d.c());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            t4.this.a(arrayList, this.d.F0, this.e, (b5.b) null);
        }
    }

    public interface b {
    }

    public final void a(List<String> list, boolean z, z4 z4Var, b5.b bVar) {
        if (this.c) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!com.miui.zeus.mimo.sdk.b.h(o4.a().c(str, z))) {
                arrayList.add(str);
            } else if (bVar != null) {
                bVar.b(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            o4.a().a(bVar);
            o4.a().a(str2, z4Var);
        }
    }

    public static void a(t4 t4Var, b5.b bVar) {
        t4Var.getClass();
        try {
            t4Var.f6890a.remove(bVar);
            o4 a2 = o4.a();
            synchronized (a2) {
                a2.f6639a.remove(bVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(t4 t4Var, MimoAdInfo mimoAdInfo, File file) {
        t4Var.getClass();
        try {
            String b2 = com.miui.zeus.mimo.sdk.b.b(file);
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            Matcher matcher = Pattern.compile(ijiami_1011.s.s.s.d(new byte[]{13, 9, 95, 86, 82, 79, 75, 90, 90, 66, 82, 0, 12, 62, Ascii.DC4, Ascii.US, 100, 94, 73, 62, 108, Ascii.DC2, 16, 58, 66, 91, 107, 19, 16, 58, 67, 66, 111, 15, Ascii.EM, 76, 14, 91}, "1e689a")).matcher(b2);
            while (matcher.find()) {
                String group = matcher.group(1);
                if (!group.endsWith(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 0, 17, 16}, "3cbcbe")) && !group.endsWith(ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 9, 70}, "2c56fa"))) {
                }
                hashSet.add(group);
            }
            arrayList.addAll(hashSet);
            arrayList.addAll(com.miui.zeus.mimo.sdk.b.i(b2));
            t4Var.a((List<String>) arrayList, false, z4.a(mimoAdInfo), (b5.b) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a() {
        this.c = true;
        for (b5.b bVar : this.f6890a) {
            o4 a2 = o4.a();
            synchronized (a2) {
                if (bVar != null) {
                    a2.f6639a.remove(bVar);
                }
            }
        }
        this.f6890a.clear();
    }

    public final void a(MimoAdInfo mimoAdInfo, z4 z4Var, b bVar) {
        if (this.c) {
            return;
        }
        List<String> h = mimoAdInfo.h();
        ArrayList arrayList = (ArrayList) h;
        if (arrayList.isEmpty() && bVar != null) {
            v6 v6Var = new v6(MimoAdError.ERROR_2008);
            BaseAdImpl baseAdImpl = ((l3) bVar).f6786a;
            String str = BaseAdImpl.k;
            baseAdImpl.a(v6Var);
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        int size = arrayList.size();
        m.a(ijiami_1011.s.s.s.d(new byte[]{34, 11, Ascii.DC2, 86, 14, 94, 0, 1, 118, 89, 68, Ascii.SYN, 7, 16, 6, 80, 7, 67}, "fde8b1"), ijiami_1011.s.s.s.d(new byte[]{7, 91, 70, 91, 14, 93, 0, 1, 115, 67, 68, 3, Ascii.ETB, 125, 92, 84, 5, 87, 39, 12, SignedBytes.MAX_POWER_OF_TWO, 67, 67, 92, 10, 89, 80, 82, 7, 65, 79, Ascii.SYN, 91, 74, 82, 91}, "c415b2") + arrayList.size());
        a aVar = new a(h, atomicInteger, bVar, mimoAdInfo, z4Var, atomicInteger2, size);
        this.f6890a.add(aVar);
        a(h, mimoAdInfo.F0, z4Var, aVar);
    }

    public void a(int i, MimoAdInfo mimoAdInfo, z4 z4Var, b bVar) {
        if (mimoAdInfo == null) {
            return;
        }
        this.c = false;
        if (i == 1) {
            if (!mimoAdInfo.y() || !com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.B)) {
                a(mimoAdInfo, z4Var, bVar);
                return;
            }
            String c = o4.a().c(mimoAdInfo.B, mimoAdInfo.F0);
            ArrayList arrayList = new ArrayList(mimoAdInfo.h());
            arrayList.add(mimoAdInfo.A);
            arrayList.addAll(mimoAdInfo.c());
            if (com.miui.zeus.mimo.sdk.b.h(c)) {
                if (bVar != null) {
                    ((l3) bVar).f6786a.a();
                }
                a(arrayList, mimoAdInfo.F0, z4Var, (b5.b) null);
                return;
            } else {
                z4Var.getClass();
                o4.a().a(mimoAdInfo.B, z4Var);
                q4 q4Var = new q4(this, mimoAdInfo, bVar, z4Var, arrayList);
                this.f6890a.add(q4Var);
                o4.a().a(q4Var);
                return;
            }
        }
        if (i == 2) {
            a(mimoAdInfo, z4Var, bVar);
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            if (com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.A) && bVar != null) {
                v6 v6Var = new v6(MimoAdError.ERROR_2010);
                BaseAdImpl baseAdImpl = ((l3) bVar).f6786a;
                String str = BaseAdImpl.k;
                baseAdImpl.a(v6Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(mimoAdInfo.A);
            b5.b r4Var = new r4(this, mimoAdInfo, bVar);
            this.f6890a.add(r4Var);
            a(arrayList2, mimoAdInfo.F0, z4Var, r4Var);
            return;
        }
        ArrayList arrayList3 = new ArrayList(mimoAdInfo.c());
        if (arrayList3.isEmpty() && com.miui.zeus.mimo.sdk.b.g(mimoAdInfo.f()) && bVar != null) {
            v6 v6Var2 = new v6(MimoAdError.ERROR_2010);
            BaseAdImpl baseAdImpl2 = ((l3) bVar).f6786a;
            String str2 = BaseAdImpl.k;
            baseAdImpl2.a(v6Var2);
            return;
        }
        arrayList3.add(mimoAdInfo.f());
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        int size = arrayList3.size();
        m.a(ijiami_1011.s.s.s.d(new byte[]{114, 12, SignedBytes.MAX_POWER_OF_TWO, 92, 88, 90, 0, 1, 118, 89, 68, Ascii.SYN, 87, Ascii.ETB, 84, 90, 81, 71}, "6c7245"), ijiami_1011.s.s.s.d(new byte[]{83, 9, 66, 90, 14, 95, 0, 1, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 53, 84, Ascii.DC4, 80, 81, 12, 67, 9, 10, 70, 118, 94, Ascii.DC4, 68, Ascii.DC2, 15, 93, 15, 81, 6, 0, 65, Ascii.RS, 68, 15, 77, 3, 8}, "7f54b0") + arrayList3.size());
        b5.b s4Var = new s4(this, arrayList3, size, atomicInteger, bVar, mimoAdInfo, z4Var, atomicInteger2);
        this.f6890a.add(s4Var);
        a(arrayList3, mimoAdInfo.F0, z4Var, s4Var);
    }
}
