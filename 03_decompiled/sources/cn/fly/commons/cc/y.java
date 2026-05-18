package cn.fly.commons.cc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private String f1238a;
    private int b;
    private r c;
    private int d;
    private int e;
    private v f;

    public static class a implements s<a> {

        /* renamed from: a, reason: collision with root package name */
        public Throwable f1239a;
        public Object b;

        public boolean a() {
            return this.f1239a != null;
        }

        @Override // cn.fly.commons.cc.s
        public boolean a(a aVar, Class<a> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
            if ("isError".equals(str) && objArr.length == 0) {
                objArr2[0] = Boolean.valueOf(aVar.a());
                return true;
            }
            if ("getError".equals(str) && objArr.length == 0) {
                objArr2[0] = aVar.f1239a;
                return true;
            }
            if (!"getResult".equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = aVar.b;
            return true;
        }
    }

    public y(String str, int i, ArrayList<x> arrayList, ArrayList<Object> arrayList2, int i2, int i3, r rVar) {
        this.f1238a = str;
        this.b = i;
        this.f = new v(arrayList, arrayList2);
        this.d = i2;
        this.e = i3;
        this.c = rVar;
    }

    public y a(r rVar, String str, int i) {
        if (this.b <= 1) {
            return this;
        }
        ArrayList<x> arrayList = new ArrayList<>();
        a(str, i, arrayList, 0);
        return new y(null, 1, arrayList, new ArrayList(), 0, arrayList.size(), rVar);
    }

    public LinkedList<Object> b(Object... objArr) throws Throwable {
        r b = this.c.b();
        int i = this.b;
        if (i != 0) {
            if (objArr.length == i) {
                for (int length = objArr.length - 1; length >= 0; length--) {
                    b.a(objArr[length]);
                }
            } else if (objArr.length < i) {
                for (int length2 = objArr.length; length2 < this.b; length2++) {
                    b.a((Object) null);
                }
                for (int length3 = objArr.length - 1; length3 >= 0; length3--) {
                    b.a(objArr[length3]);
                }
            } else {
                ArrayList arrayList = new ArrayList(0);
                for (int i2 = this.b - 1; i2 < objArr.length; i2++) {
                    arrayList.add(objArr[i2]);
                }
                b.a(arrayList);
                for (int i3 = this.b - 2; i3 >= 0; i3--) {
                    b.a(objArr[i3]);
                }
            }
        }
        LinkedList<Object> linkedList = new LinkedList<>();
        this.f.a(this.d, this.e, b, linkedList);
        return linkedList;
    }

    private void a(String str, int i, ArrayList<x> arrayList, int i2) {
        if (i2 != 0) {
            x xVar = new x(29);
            xVar.b = str;
            xVar.c = i;
            xVar.i = 1;
            arrayList.add(xVar);
        }
        x xVar2 = new x(1);
        xVar2.b = str;
        xVar2.c = i;
        StringBuilder sb = new StringBuilder();
        sb.append("arg");
        int i3 = i2 + 1;
        sb.append(i3);
        xVar2.h = sb.toString();
        arrayList.add(xVar2);
        int i4 = this.b;
        if (i2 < i4 - 1) {
            a(str, i, arrayList, i3);
            x xVar3 = new x(28);
            xVar3.b = str;
            xVar3.c = i;
            arrayList.add(xVar3);
        } else {
            for (int i5 = i4 - 1; i5 >= 0; i5 += -1) {
                x xVar4 = new x(3);
                xVar4.b = str;
                xVar4.c = i;
                xVar4.h = "arg" + (i5 + 1);
                arrayList.add(xVar4);
            }
            if (this.f1238a == null) {
                x xVar5 = new x(2);
                xVar5.b = str;
                xVar5.c = i;
                xVar5.q = this;
                arrayList.add(xVar5);
                x xVar6 = new x(32);
                xVar6.b = str;
                xVar6.c = i;
                xVar6.i = this.b;
                arrayList.add(xVar6);
            } else {
                x xVar7 = new x(31);
                xVar7.b = str;
                xVar7.c = i;
                xVar7.h = this.f1238a;
                xVar7.i = this.b;
                arrayList.add(xVar7);
            }
            Iterator<x> it = this.f.a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().f1236a == 28) {
                    x xVar8 = new x(28);
                    xVar8.b = str;
                    xVar8.c = i;
                    arrayList.add(xVar8);
                    break;
                }
            }
        }
        if (i2 != 0) {
            x xVar9 = new x(30);
            xVar9.b = str;
            xVar9.c = i;
            arrayList.add(xVar9);
        }
    }

    public a a(Object... objArr) {
        a aVar = new a();
        try {
            LinkedList<Object> b = b(objArr);
            if (!b.isEmpty()) {
                aVar.b = b.get(0);
            }
        } catch (Throwable th) {
            aVar.f1239a = th;
        }
        return aVar;
    }

    public static y a(String str, int i, ArrayList<x> arrayList, ArrayList<Object> arrayList2, int i2, int i3, r rVar) {
        return new y(str, i, arrayList, arrayList2, i2, i3, rVar) { // from class: cn.fly.commons.cc.y.1
            @Override // cn.fly.commons.cc.y
            public LinkedList<Object> b(Object... objArr) throws Throwable {
                return new LinkedList<>();
            }
        };
    }
}
