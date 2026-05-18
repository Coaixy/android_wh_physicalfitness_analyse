package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bd {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList<OfflineMapProvince> f2485a = new ArrayList<>();
    private bo b;
    private Context c;

    public bd(Context context) {
        this.c = context;
        this.b = bo.a(context);
    }

    private static boolean a(int i) {
        return i == 4;
    }

    private static boolean b(int i) {
        return i == 0 || i == 2 || i == 3 || i == 1 || i == 102 || i == 101 || i == 103 || i == -1;
    }

    private void h() {
        ArrayList<OfflineMapProvince> arrayList = this.f2485a;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f2485a.clear();
            }
        }
    }

    public final OfflineMapProvince c(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    OfflineMapProvince next = it.next();
                    if (next.getProvinceName().trim().equalsIgnoreCase(str.trim())) {
                        return next;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ArrayList<OfflineMapProvince> d() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f2485a) {
            try {
                arrayList = new ArrayList<>();
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    OfflineMapProvince next = it.next();
                    if (next != null) {
                        if (next.getState() != 4 && next.getState() != 7) {
                        }
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final ArrayList<OfflineMapCity> e() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f2485a) {
            try {
                arrayList = new ArrayList<>();
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    OfflineMapProvince next = it.next();
                    if (next != null) {
                        for (OfflineMapCity offlineMapCity : next.getCityList()) {
                            if (b(offlineMapCity.getState())) {
                                arrayList.add(offlineMapCity);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final ArrayList<OfflineMapProvince> f() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f2485a) {
            try {
                arrayList = new ArrayList<>();
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    OfflineMapProvince next = it.next();
                    if (next != null && b(next.getState())) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final void g() {
        h();
        this.b = null;
        this.c = null;
    }

    private static boolean a(int i, int i2) {
        return i2 != 1 || i <= 2 || i >= 98;
    }

    private void b(bj bjVar) {
        bo boVar = this.b;
        if (boVar != null) {
            boVar.b(bjVar);
        }
    }

    private void a(bj bjVar) {
        bo boVar = this.b;
        if (boVar == null || bjVar == null) {
            return;
        }
        boVar.a(bjVar);
    }

    public final OfflineMapCity b(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                    while (it2.hasNext()) {
                        OfflineMapCity next = it2.next();
                        if (next.getCity().trim().equalsIgnoreCase(str.trim())) {
                            return next;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean a(OfflineMapProvince offlineMapProvince) {
        if (offlineMapProvince == null) {
            return false;
        }
        Iterator<OfflineMapCity> it = offlineMapProvince.getCityList().iterator();
        while (it.hasNext()) {
            if (it.next().getState() != 4) {
                return false;
            }
        }
        return true;
    }

    public final ArrayList<OfflineMapProvince> a() {
        ArrayList<OfflineMapProvince> arrayList = new ArrayList<>();
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final ArrayList<OfflineMapCity> c() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f2485a) {
            try {
                arrayList = new ArrayList<>();
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    OfflineMapProvince next = it.next();
                    if (next != null) {
                        for (OfflineMapCity offlineMapCity : next.getCityList()) {
                            if (offlineMapCity.getState() != 4 && offlineMapCity.getState() != 7) {
                            }
                            arrayList.add(offlineMapCity);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final ArrayList<OfflineMapCity> b() {
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final OfflineMapCity a(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                while (it.hasNext()) {
                    Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                    while (it2.hasNext()) {
                        OfflineMapCity next = it2.next();
                        if (next.getCode().equals(str)) {
                            return next;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(ay ayVar) {
        File[] listFiles = new File(dy.c(this.c)).listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (file.isFile() && file.exists() && file.getName().contains(ayVar.getAdcode()) && file.getName().endsWith(".zip.tmp.dt")) {
                file.delete();
            }
        }
    }

    public final void a(List<OfflineMapProvince> list) {
        OfflineMapProvince offlineMapProvince;
        OfflineMapCity offlineMapCity;
        synchronized (this.f2485a) {
            try {
                if (this.f2485a.size() > 0) {
                    for (int i = 0; i < this.f2485a.size(); i++) {
                        OfflineMapProvince offlineMapProvince2 = this.f2485a.get(i);
                        Iterator<OfflineMapProvince> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                offlineMapProvince = null;
                                break;
                            }
                            offlineMapProvince = it.next();
                            if (offlineMapProvince2.getPinyin().equals(offlineMapProvince.getPinyin())) {
                                break;
                            }
                            if (!offlineMapProvince2.getPinyin().equals("quanguogaiyaotu") && !offlineMapProvince2.getProvinceCode().equals("000001") && !offlineMapProvince2.getProvinceCode().equals("100000")) {
                            }
                            if (offlineMapProvince.getPinyin().equals("quanguogaiyaotu")) {
                                break;
                            }
                        }
                        if (offlineMapProvince != null) {
                            a(offlineMapProvince2, offlineMapProvince);
                            ArrayList<OfflineMapCity> cityList = offlineMapProvince2.getCityList();
                            ArrayList<OfflineMapCity> cityList2 = offlineMapProvince.getCityList();
                            for (int i2 = 0; i2 < cityList.size(); i2++) {
                                OfflineMapCity offlineMapCity2 = cityList.get(i2);
                                Iterator<OfflineMapCity> it2 = cityList2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        offlineMapCity = it2.next();
                                        if (offlineMapCity2.getPinyin().equals(offlineMapCity.getPinyin())) {
                                            break;
                                        }
                                    } else {
                                        offlineMapCity = null;
                                        break;
                                    }
                                }
                                if (offlineMapCity != null) {
                                    a(offlineMapCity2, offlineMapCity);
                                }
                            }
                        }
                    }
                } else {
                    Iterator<OfflineMapProvince> it3 = list.iterator();
                    while (it3.hasNext()) {
                        this.f2485a.add(it3.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a(OfflineMapCity offlineMapCity, OfflineMapCity offlineMapCity2) {
        offlineMapCity.setUrl(offlineMapCity2.getUrl());
        offlineMapCity.setVersion(offlineMapCity2.getVersion());
        offlineMapCity.setSize(offlineMapCity2.getSize());
        offlineMapCity.setCode(offlineMapCity2.getCode());
        offlineMapCity.setPinyin(offlineMapCity2.getPinyin());
        offlineMapCity.setJianpin(offlineMapCity2.getJianpin());
    }

    private static void a(OfflineMapProvince offlineMapProvince, OfflineMapProvince offlineMapProvince2) {
        offlineMapProvince.setUrl(offlineMapProvince2.getUrl());
        offlineMapProvince.setVersion(offlineMapProvince2.getVersion());
        offlineMapProvince.setSize(offlineMapProvince2.getSize());
        offlineMapProvince.setPinyin(offlineMapProvince2.getPinyin());
        offlineMapProvince.setJianpin(offlineMapProvince2.getJianpin());
    }

    public final void a(ay ayVar) {
        String pinyin = ayVar.getPinyin();
        synchronized (this.f2485a) {
            try {
                Iterator<OfflineMapProvince> it = this.f2485a.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    OfflineMapProvince next = it.next();
                    if (next != null) {
                        for (OfflineMapCity offlineMapCity : next.getCityList()) {
                            if (offlineMapCity.getPinyin().trim().equals(pinyin.trim())) {
                                a(ayVar, offlineMapCity);
                                a(ayVar, next);
                                break loop0;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(ay ayVar, OfflineMapCity offlineMapCity) {
        int b = ayVar.c().b();
        if (ayVar.c().equals(ayVar.f2474a)) {
            b(ayVar.t());
        } else {
            if (ayVar.c().equals(ayVar.f)) {
                ayVar.getCity();
                b(ayVar);
                ayVar.t().b();
            }
            if (a(ayVar.getcompleteCode(), ayVar.c().b())) {
                a(ayVar.t());
            }
        }
        offlineMapCity.setState(b);
        offlineMapCity.setCompleteCode(ayVar.getcompleteCode());
    }

    private void a(ay ayVar, OfflineMapProvince offlineMapProvince) {
        bj bjVar;
        int b = ayVar.c().b();
        if (b == 6) {
            offlineMapProvince.setState(b);
            offlineMapProvince.setCompleteCode(0);
            b(new bj(offlineMapProvince, this.c));
            try {
                bw.b(offlineMapProvince.getProvinceCode(), this.c);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (a(b) && a(offlineMapProvince)) {
            if (ayVar.getPinyin().equals(offlineMapProvince.getPinyin())) {
                offlineMapProvince.setState(b);
                offlineMapProvince.setCompleteCode(ayVar.getcompleteCode());
                offlineMapProvince.setVersion(ayVar.getVersion());
                offlineMapProvince.setUrl(ayVar.getUrl());
                bjVar = new bj(offlineMapProvince, this.c);
                bjVar.a(ayVar.a());
                bjVar.d(ayVar.getCode());
            } else {
                offlineMapProvince.setState(b);
                offlineMapProvince.setCompleteCode(100);
                bjVar = new bj(offlineMapProvince, this.c);
            }
            bjVar.b();
            a(bjVar);
            bjVar.c();
        }
    }
}
