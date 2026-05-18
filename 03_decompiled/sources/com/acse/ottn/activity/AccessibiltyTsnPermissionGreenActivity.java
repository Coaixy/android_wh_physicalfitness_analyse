package com.acse.ottn.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.acse.ottn.R;
import com.acse.ottn.a0;
import com.acse.ottn.adapter.AutoScrollViewPager;
import com.acse.ottn.b5;
import com.acse.ottn.c;
import com.acse.ottn.e0;
import com.acse.ottn.f4;
import com.acse.ottn.g2;
import com.acse.ottn.h0;
import com.acse.ottn.i1;
import com.acse.ottn.n3;
import com.acse.ottn.p2;
import com.acse.ottn.q2;
import com.acse.ottn.z0;
import com.acse.ottn.z4;
import com.igexin.assist.util.AssistUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AccessibiltyTsnPermissionGreenActivity extends a0 {
    public RelativeLayout A;
    public RelativeLayout B;
    public RelativeLayout C;
    public RelativeLayout D;
    public AutoScrollViewPager E;
    public TextView G;
    public RelativeLayout H;
    public String I;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public ImageView h;
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public ImageView l;
    public ImageView m;
    public TextView n;
    public AlertDialog o;
    public AppCompatCheckBox p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public TextView z;
    public int F = 0;
    public e0.b J = new b();
    public long K = 0;
    public Handler L = new Handler();
    public Runnable M = new d();
    public Runnable N = new e();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(AccessibiltyTsnPermissionGreenActivity.this, (Class<?>) SeedWebViewActivity.class);
            intent.putExtra("url", h0.a().c(AccessibiltyTsnPermissionGreenActivity.this));
            AccessibiltyTsnPermissionGreenActivity.this.startActivity(intent);
        }
    }

    public class b implements e0.b<Integer> {
        public b() {
        }

        @Override // com.acse.ottn.e0.b
        @RequiresApi(api = 23)
        public void a(int i, Integer num) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class c implements z0.c {
        public c() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
            q2.b().a("refuse_vivo_buttery_manage");
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            q2.b().a("allow_vivo_buttery_manage");
            String a2 = n3.a().a("battery_hignt_size", "0");
            if (a2.equals("0")) {
                n3.a().b("battery_hignt_size", "1");
            } else if (a2.equals("1")) {
                n3.a().b("battery_hignt_size", "2");
            }
            z4.a((Activity) AccessibiltyTsnPermissionGreenActivity.this);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 23)
        public void run() {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 23)
        public void run() {
            AccessibiltyTsnPermissionGreenActivity accessibiltyTsnPermissionGreenActivity = AccessibiltyTsnPermissionGreenActivity.this;
            accessibiltyTsnPermissionGreenActivity.c(accessibiltyTsnPermissionGreenActivity.getResources().getString(R.string.dialog_vivo_battery_message));
        }
    }

    public class f implements z0.c {
        public f() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
            q2.b().a("refuse_service_permission");
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            q2.b().a("allow_service_permission");
            n3.a().b("OpenPermissionName", "应用启动管理");
            b5 a2 = b5.a();
            AccessibiltyTsnPermissionGreenActivity accessibiltyTsnPermissionGreenActivity = AccessibiltyTsnPermissionGreenActivity.this;
            a2.a(accessibiltyTsnPermissionGreenActivity, accessibiltyTsnPermissionGreenActivity.getPackageName());
        }
    }

    public class g implements z0.c {
        public g() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            q2.b().a("all_permission_open");
            AccessibiltyTsnPermissionGreenActivity.this.setResult(-1);
            AccessibiltyTsnPermissionGreenActivity.this.finish();
        }
    }

    public class h implements c.d {
        public h() {
        }

        @Override // com.acse.ottn.c.d
        public void onDismiss() {
            q2.b().a("refuse_continue_open_permission");
            AccessibiltyTsnPermissionGreenActivity.this.finish();
        }

        @Override // com.acse.ottn.c.d
        public void onOpen() {
            q2.b().a("continue_open_permission");
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class i implements z0.c {
        public i() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
            q2.b().a("cancle_flow_window_list");
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            i1.b().a((Activity) AccessibiltyTsnPermissionGreenActivity.this, 10011);
        }
    }

    public class j implements f4.h {
        public j() {
        }

        @Override // com.acse.ottn.f4.h
        public void onDismiss() {
            q2.b().a("refuse_service");
        }

        @Override // com.acse.ottn.f4.h
        public void onOpen() {
            n3.a().a("is_agree_service", Boolean.TRUE);
            q2.b().a("allow_service");
            AccessibiltyTsnPermissionGreenActivity.this.p.setChecked(true);
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class k implements CompoundButton.OnCheckedChangeListener {
        public k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                AccessibiltyTsnPermissionGreenActivity.this.p.setSupportButtonTintList(ColorStateList.valueOf(Color.parseColor(h0.a().f(AccessibiltyTsnPermissionGreenActivity.this))));
            }
        }
    }

    public class l implements z0.c {
        public l() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
            q2.b().a("refuse_minu_service_run");
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            q2.b().a("allow_minu_service_run");
            p2.c(AccessibiltyTsnPermissionGreenActivity.this);
        }
    }

    public class m implements z0.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f1820a;

        public m(String str) {
            this.f1820a = str;
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            if (n3.a().c("location_permission_size") != 0) {
                if (this.f1820a.equals("1")) {
                    n3.a().a("location_permission_size", 2);
                    g2.a().c((Activity) AccessibiltyTsnPermissionGreenActivity.this);
                    return;
                } else {
                    if (this.f1820a.equals("2")) {
                        if ("samsung".equals(AccessibiltyTsnPermissionGreenActivity.this.I)) {
                            n3.a().a("battery_white_samsung", Boolean.TRUE);
                        }
                        n3.a().a("location_permission_size", 3);
                        g2.a().b((Activity) AccessibiltyTsnPermissionGreenActivity.this);
                        return;
                    }
                    return;
                }
            }
            n3.a().a("location_permission_size", 1);
            if (!AssistUtils.BRAND_HON.equals(AccessibiltyTsnPermissionGreenActivity.this.I) || Build.VERSION.SDK_INT < 36) {
                n3.a().a("battery_white", Boolean.TRUE);
                g2.a().f(AccessibiltyTsnPermissionGreenActivity.this);
                return;
            }
            n3 a2 = n3.a();
            Boolean bool = Boolean.TRUE;
            a2.a("battery_white", bool);
            n3.a().b("OpenPermissionName", "权限管理");
            n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
            g2.a().d(AccessibiltyTsnPermissionGreenActivity.this);
        }
    }

    public class n implements z0.c {
        public n() {
        }

        @Override // com.acse.ottn.z0.c
        public void a() {
            q2.b().a("refuse_service_permission");
        }

        @Override // com.acse.ottn.z0.c
        public void b() {
            n3 a2 = n3.a();
            Boolean bool = Boolean.TRUE;
            a2.a("oppo_35_autostart", bool);
            n3.a().a("battery_white", bool);
            AccessibiltyTsnPermissionGreenActivity.this.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class s implements View.OnClickListener {
        public s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class t implements View.OnClickListener {
        public t() {
        }

        @Override // android.view.View.OnClickListener
        @RequiresApi(api = 23)
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.l();
        }
    }

    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccessibiltyTsnPermissionGreenActivity.this.f();
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(AccessibiltyTsnPermissionGreenActivity.this, (Class<?>) SeedWebViewActivity.class);
            intent.putExtra("url", h0.a().e(AccessibiltyTsnPermissionGreenActivity.this));
            AccessibiltyTsnPermissionGreenActivity.this.startActivity(intent);
        }
    }

    public static native void a(Activity activity, Dialog dialog);

    @Override // com.acse.ottn.a0
    public native void a(int i2);

    public final native void a(AppCompatActivity appCompatActivity, String str, int i2);

    public final native void a(String str);

    public final native void a(String str, String str2);

    public final native void a(String str, String str2, String str3);

    public final native void b(String str);

    public final native void c();

    public final native void c(String str);

    public final native void d();

    public final native void d(String str);

    public final native void e();

    public final native void f();

    @RequiresApi(api = 23)
    @SuppressLint({"RestrictedApi"})
    public final native void g();

    public final native boolean h();

    public final native void i();

    public final native void j();

    public final native void k();

    public final native void l();

    public final native void m();

    @Override // com.acse.ottn.a0, androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // com.acse.ottn.a0, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @RequiresApi(api = 23)
    public native void onCreate(Bundle bundle);

    @Override // com.acse.ottn.a0, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.acse.ottn.a0, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // com.acse.ottn.a0, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
