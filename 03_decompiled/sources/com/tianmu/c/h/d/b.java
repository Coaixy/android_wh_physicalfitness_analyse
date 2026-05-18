package com.tianmu.c.h.d;

import androidx.core.app.NotificationCompat;
import com.byazt.wmm.AdBaseConstants;
import com.cdo.oaps.ad.OapsKey;
import com.tianmu.biz.utils.y0;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f10642a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private List<String> h;
    private List<String> i;
    private List<String> j;
    private List<String> k;
    private List<String> l;
    private int m;
    private long n;
    private int o;

    public static String o() {
        return "create table download_app_info (key text,path text,name text,cover text,package_name text,click_id text,scheme text,start_downloads text,downloadeds text,start_installs text,installeds text,opens text,progress text,size integer,create_time integer,primary key(package_name))";
    }

    public static String p() {
        return "drop table download_app_info";
    }

    public String a() {
        return this.f;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return y0.a(this.i);
    }

    public String d() {
        return y0.a(this.k);
    }

    public String e() {
        return this.f10642a;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return y0.a(this.l);
    }

    public String h() {
        return this.e;
    }

    public String i() {
        return this.b;
    }

    public int j() {
        return this.m;
    }

    public String k() {
        return this.g;
    }

    public long l() {
        return this.n;
    }

    public String m() {
        return y0.a(this.h);
    }

    public String n() {
        return y0.a(this.j);
    }

    public String toString() {
        return "path: " + this.b + ", key: " + this.f10642a + ", package_name: " + this.e + ", name: " + this.c + ", cover: " + this.d + ", " + AdBaseConstants.MARKET_OPEN_CLICK_ID + ": " + this.f + ", scheme: " + this.g + ", start_downloads: " + this.h + ", downloadeds: " + this.i + ", start_installs: " + this.j + ", installeds: " + this.k + ", opens: " + this.l + ", " + NotificationCompat.CATEGORY_PROGRESS + ": " + this.m + ", " + OapsKey.KEY_SIZE + ": " + this.n + ", create_time: " + this.o;
    }

    public void a(int i) {
        this.o = i;
    }

    public void b(int i) {
        this.m = i;
    }

    public void c(String str) {
        this.i = y0.a(str);
    }

    public void d(String str) {
        this.k = y0.a(str);
    }

    public void e(String str) {
        this.f10642a = str;
    }

    public void f(String str) {
        this.c = str;
    }

    public void g(String str) {
        this.l = y0.a(str);
    }

    public void h(String str) {
        this.e = str;
    }

    public void i(String str) {
        this.b = str;
    }

    public void j(String str) {
        this.g = str;
    }

    public void k(String str) {
        this.h = y0.a(str);
    }

    public void l(String str) {
        this.j = y0.a(str);
    }

    public void a(long j) {
        this.n = j;
    }

    public void b(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.f = str;
    }
}
