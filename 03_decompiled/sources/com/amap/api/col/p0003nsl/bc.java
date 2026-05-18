package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bc extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private Context f2484a;
    private bo b;

    public bc(Context context) {
        this.f2484a = context;
        this.b = bo.a(context);
    }

    private static bj a(File file) {
        String a2 = dy.a(file);
        bj bjVar = new bj();
        bjVar.b(a2);
        return bjVar;
    }

    private void b(ArrayList<String> arrayList, String str) {
        File[] listFiles;
        String[] list;
        File file = new File(dy.a(this.f2484a) + str);
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && (list = file2.list()) != null && list.length > 0 && !arrayList.contains(name)) {
                        if (!name.equals("a0")) {
                            boolean z = false;
                            boolean z2 = false;
                            for (String str2 : list) {
                                if ("m1.ans".equals(str2)) {
                                    z = true;
                                }
                                if ("m3.ans".equals(str2)) {
                                    z2 = true;
                                }
                            }
                            if (z) {
                                if (!z2) {
                                }
                                arrayList.add(name);
                                break;
                                break;
                            }
                        } else {
                            for (String str3 : list) {
                                if ("m1.ans".equals(str3)) {
                                    arrayList.add(name);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a() {
        bj a2;
        String b;
        int indexOf;
        boolean z;
        String b2;
        int indexOf2;
        String b3;
        int indexOf3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<bj> a3 = this.b.a();
        a(arrayList, "vmap/");
        a(arrayList, "map/");
        b(arrayList, "map/");
        ArrayList<String> b4 = b();
        Iterator<bj> it = a3.iterator();
        while (it.hasNext()) {
            bj next = it.next();
            if (next != null && next.c() != null) {
                int i = next.l;
                boolean z2 = true;
                if (i == 4 || i == 7) {
                    boolean contains = arrayList.contains(next.h());
                    if (contains || (b = bw.b(next.f())) == null || (indexOf = arrayList.indexOf(b)) == -1) {
                        z2 = contains;
                    } else {
                        arrayList.set(indexOf, next.h());
                    }
                    if (!z2) {
                        this.b.b(next);
                    }
                } else {
                    if (i != 0 && i != 1) {
                        if (i == 3 && next.g() != 0) {
                            z = b4.contains(next.e()) || b4.contains(next.h());
                            if (z || (b3 = bw.b(next.f())) == null || (indexOf3 = b4.indexOf(b3)) == -1) {
                                z2 = z;
                            } else {
                                b4.set(indexOf3, next.h());
                            }
                            if (!z2) {
                                this.b.b(next);
                            }
                        }
                    } else {
                        z = b4.contains(next.e()) || b4.contains(next.h());
                        if (z || (b2 = bw.b(next.f())) == null || (indexOf2 = b4.indexOf(b2)) == -1) {
                            z2 = z;
                        } else {
                            b4.set(indexOf2, next.h());
                        }
                        if (!z2) {
                            this.b.b(next);
                        }
                    }
                }
            }
        }
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String next2 = it2.next();
            if (!a(next2, a3) && (a2 = a(next2)) != null) {
                this.b.a(a2);
            }
        }
        az a4 = az.a(this.f2484a);
        if (a4 != null) {
            a4.b();
        }
    }

    private ArrayList<String> b() {
        File[] listFiles;
        String name;
        int lastIndexOf;
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File(dy.c(this.f2484a));
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            if (file2.getName().endsWith(".zip") && (lastIndexOf = (name = file2.getName()).lastIndexOf(46)) >= 0 && lastIndexOf < name.length()) {
                arrayList.add(name.substring(0, lastIndexOf));
            }
        }
        return arrayList;
    }

    private bj a(String str) {
        if (str.equals("quanguo")) {
            str = "quanguogaiyaotu";
        }
        az a2 = az.a(this.f2484a);
        bj bjVar = null;
        if (a2 != null) {
            String g = a2.g(str);
            File[] listFiles = new File(dy.c(this.f2484a)).listFiles();
            if (listFiles == null) {
                return null;
            }
            for (File file : listFiles) {
                if ((file.getName().contains(g) || file.getName().contains(str)) && file.getName().endsWith(".zip.tmp.dt")) {
                    bjVar = a(file);
                    if (bjVar.c() != null) {
                        return bjVar;
                    }
                }
            }
        }
        return bjVar;
    }

    private static boolean a(String str, ArrayList<bj> arrayList) {
        Iterator<bj> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().h())) {
                return true;
            }
        }
        return false;
    }

    private void a(ArrayList<String> arrayList, String str) {
        File[] listFiles;
        String name;
        int lastIndexOf;
        File file = new File(dy.b(this.f2484a) + str);
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.getName().endsWith(".dat") && (lastIndexOf = (name = file2.getName()).lastIndexOf(46)) >= 0 && lastIndexOf < name.length()) {
                    String substring = name.substring(0, lastIndexOf);
                    if (!arrayList.contains(substring)) {
                        arrayList.add(substring);
                    }
                }
            }
        }
    }
}
