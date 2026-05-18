package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Service;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.acse.ottn.io.reactivex.functions.Consumer;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import com.acse.ottn.model.AccessiblityModel;
import com.acse.ottn.service.a;
import com.acse.ottn.util.HelpShopAppUtil;
import com.acse.ottn.widget.RoundRectImageView;
import com.bumptech.glide.Glide;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ObjectStreamException;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e2 {
    public static View c = null;
    public static WindowManager d = null;
    public static String e = "MainService";
    public static e2 f;

    /* renamed from: a, reason: collision with root package name */
    public WindowManager.LayoutParams f1945a;
    public AccessiblityModel b;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Service f1946a;

        public a(Service service) {
            this.f1946a = service;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q2.b().a("tb_lj_bannner_close");
            l0.f = false;
            e2.this.b(this.f1946a);
            d2.b().a();
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Service f1947a;
        public final /* synthetic */ AccessiblityModel b;

        public b(Service service, AccessiblityModel accessiblityModel) {
            this.f1947a = service;
            this.b = accessiblityModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0.f = false;
            e2.this.b(this.f1947a);
            q2.b().a("tb_lj_bannner_click");
            com.acse.ottn.service.a.b().a(this.f1947a, this.b, (a.u0) null);
            d2.b().a();
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout f1948a;

        public c(RelativeLayout relativeLayout) {
            this.f1948a = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            e2.this.a(this.f1948a);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout f1949a;

        public d(RelativeLayout relativeLayout) {
            this.f1949a = relativeLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f1949a.setScaleX(floatValue);
            this.f1949a.setScaleY(floatValue);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout f1950a;

        public e(RelativeLayout relativeLayout) {
            this.f1950a = relativeLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            h2.a("samon-->", "addUpdateListener");
            this.f1950a.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class f implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Service f1951a;
        public final /* synthetic */ String b;

        public f(Service service, String str) {
            this.f1951a = service;
            this.b = str;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt(com.kuaishou.weapon.p0.t.k) != 1) {
                l0.f = false;
                e2.this.b(this.f1951a);
            } else if (jSONObject.getInt("code") == 1) {
                l0.f = false;
                e2.this.b(this.f1951a, this.b);
            } else {
                l0.f = false;
                e2.this.b(this.f1951a);
            }
        }
    }

    public class g implements Consumer<Throwable> {
        public g() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class i implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Service f1954a;
        public final /* synthetic */ String b;

        public i(Service service, String str) {
            this.f1954a = service;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0.f = false;
            q2.b().a("tb_lj_bannner_setting");
            e2.this.a(this.f1954a, this.b);
        }
    }

    public class h implements a.u0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Service f1953a;

        public h(Service service) {
            this.f1953a = service;
        }

        @Override // com.acse.ottn.service.a.u0
        public void a() {
            l0.f = false;
            e2.this.b(this.f1953a);
        }

        @Override // com.acse.ottn.service.a.u0
        public void a(String str) {
            l0.f = false;
            e2.this.b(this.f1953a);
        }
    }

    public final Object b() throws ObjectStreamException {
        return f;
    }

    public static e2 a() {
        if (f == null) {
            synchronized (e2.class) {
                try {
                    if (f == null) {
                        f = new e2();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void b(Service service) {
        try {
            View view = c;
            if (view != null) {
                view.setVisibility(8);
            }
            d.removeView(c);
            c = null;
            if (!h4.a().a(service)) {
                service = (AccessibilityService) service;
            }
            service.stopSelf();
        } catch (Throwable unused) {
        }
    }

    public final void b(Service service, String str) {
        h2.c(e, "noShowCoupon ");
        try {
            d.removeView(c);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a(service, R.layout.coupon_no_showbackground);
            com.acse.ottn.service.a.b().a(c, str, false, (a.u0) new h(service));
            WindowManager.LayoutParams layoutParams = this.f1945a;
            layoutParams.height = -2;
            d.addView(c, layoutParams);
        } catch (Throwable th) {
            h2.c(e, "noShowCoupon e=" + th.getMessage());
        }
    }

    public void a(Service service) {
        this.f1945a = new WindowManager.LayoutParams();
        if (h4.a().a(service)) {
            d = (WindowManager) service.getApplication().getSystemService("window");
            WindowManager.LayoutParams layoutParams = this.f1945a;
            layoutParams.type = 2038;
            layoutParams.flags = 8;
        } else {
            d = (WindowManager) service.getSystemService("window");
            WindowManager.LayoutParams layoutParams2 = this.f1945a;
            layoutParams2.type = 2032;
            layoutParams2.flags = 800;
        }
        WindowManager.LayoutParams layoutParams3 = this.f1945a;
        layoutParams3.format = 1;
        layoutParams3.windowAnimations = android.R.style.Animation.Translucent;
        layoutParams3.gravity = 85;
        layoutParams3.x = 80;
        layoutParams3.y = 400;
        layoutParams3.width = -2;
    }

    public void a(Service service, AccessiblityModel accessiblityModel) {
        a(service, R.layout.lj_first_background);
        this.f1945a.height = x0.a((Context) service, 100.0f);
        TextView textView = (TextView) c.findViewById(R.id.firs_lj);
        RelativeLayout relativeLayout = (RelativeLayout) c.findViewById(R.id.beijing);
        RoundRectImageView roundRectImageView = (RoundRectImageView) c.findViewById(R.id.iv_tb_big_recommend_icon);
        ImageView imageView = (ImageView) c.findViewById(R.id.iv_didi_setting);
        a(service, (ImageView) c.findViewById(R.id.iv_setting2), accessiblityModel.getData().getPackage_name());
        imageView.setOnClickListener(new a(service));
        relativeLayout.setOnClickListener(new b(service, accessiblityModel));
        textView.setText(accessiblityModel.getData().getNew_time_remaining());
        if (!TextUtils.isEmpty(accessiblityModel.getData().getSpop_pic())) {
            Glide.with(service).load(accessiblityModel.getData().getSpop_pic()).into(roundRectImageView);
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) c.findViewById(R.id.beijing);
        d.addView(c, this.f1945a);
        new Handler(Looper.getMainLooper()).postDelayed(new c(relativeLayout2), accessiblityModel.getData().getSecond_price());
    }

    public final void a(Service service, int i2) {
        try {
            View inflate = LayoutInflater.from(service.getApplication()).inflate(i2, (ViewGroup) null);
            c = inflate;
            inflate.measure(0, 0);
        } catch (Throwable unused) {
        }
    }

    public final void a(RelativeLayout relativeLayout) {
        relativeLayout.setPivotX(relativeLayout.getWidth());
        relativeLayout.setPivotY((relativeLayout.getHeight() * 2) / 3);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.addUpdateListener(new d(relativeLayout));
        ofFloat.setDuration(300L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(100.0f, 0.0f);
        ofFloat2.addUpdateListener(new e(relativeLayout));
        ofFloat2.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2);
        animatorSet.start();
    }

    public final void a(Service service, String str) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("limitType", "lj");
        treeMap.put("is_snt", "0");
        treeMap.put("package_name", str);
        new g0().i(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new f(service, str), new g());
    }

    public final void a(Service service, ImageView imageView, String str) {
        imageView.setOnClickListener(new i(service, str));
    }
}
