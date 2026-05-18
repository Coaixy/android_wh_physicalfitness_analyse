package com.cmic.promopush;

import android.app.DialogFragment;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.i;
import com.cmic.tyrz_android_common.utils.j;
import com.cmic.tyrz_android_common.utils.o;
import com.cmic.tyrz_android_common.utils.p;
import com.cmic.tyrz_android_common.utils.r;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PromoDialogFragment extends DialogFragment {
    private static final String APPID = "appid";
    private static final String DATA = "data";
    private static final String HEIGHT = "height";
    private static final String LOG = "Log";
    private static final String PUSHID = "pushId";
    private static final String WIDTH = "width";
    private View mAdIv;
    private RelativeLayout mDialogRootView;
    private OnPromoDialogCallBack mListener;
    private e mediaUtil;

    public class a extends o.a {
        final /* synthetic */ String c;

        /* renamed from: com.cmic.promopush.PromoDialogFragment$a$a, reason: collision with other inner class name */
        public class RunnableC0361a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bitmap f4005a;

            public RunnableC0361a(Bitmap bitmap) {
                this.f4005a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((ImageView) PromoDialogFragment.this.mAdIv).setImageBitmap(this.f4005a);
            }
        }

        public a(String str) {
            this.c = str;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            Bitmap decodeFile = BitmapFactory.decodeFile(this.c);
            if (decodeFile != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0361a(decodeFile));
            } else {
                RzLogUtils.d(PromoPush.TAG, "ad bitmap is null");
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.cmic.promopush.bean.c f4006a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b d;

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = b.this;
                PromoDialogFragment.this.clickAD(bVar.b, bVar.c, bVar.f4006a, bVar.d);
            }
        }

        public b(com.cmic.promopush.bean.c cVar, String str, String str2, com.cmic.tyrz_android_common.utils.b bVar) {
            this.f4006a = cVar;
            this.b = str;
            this.c = str2;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = new View(PromoDialogFragment.this.getActivity());
            view.setBackgroundColor(0);
            view.setAlpha(1.0f);
            float parseFloat = Float.parseFloat(this.f4006a.i());
            float parseFloat2 = Float.parseFloat(this.f4006a.g());
            float parseFloat3 = Float.parseFloat(this.f4006a.j());
            int height = ((int) (PromoDialogFragment.this.mAdIv.getHeight() * Float.parseFloat(this.f4006a.k()))) + PromoDialogFragment.this.mAdIv.getTop();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (PromoDialogFragment.this.mAdIv.getWidth() * parseFloat), (int) (PromoDialogFragment.this.mAdIv.getHeight() * parseFloat2));
            layoutParams.leftMargin = (int) (PromoDialogFragment.this.mAdIv.getWidth() * parseFloat3);
            layoutParams.topMargin = height;
            PromoDialogFragment.this.mDialogRootView.addView(view, layoutParams);
            view.setOnClickListener(new a());
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.cmic.promopush.bean.c f4008a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b d;

        public c(com.cmic.promopush.bean.c cVar, String str, String str2, com.cmic.tyrz_android_common.utils.b bVar) {
            this.f4008a = cVar;
            this.b = str;
            this.c = str2;
            this.d = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PromoDialogFragment.this.dismiss();
            if (PromoDialogFragment.this.mediaUtil != null) {
                PromoDialogFragment.this.mediaUtil.c();
            }
            if (PromoDialogFragment.this.mListener != null) {
                PromoDialogFragment.this.mListener.onCancel(this.f4008a.a(), this.f4008a.c());
            }
            com.cmic.tyrz_android_common.utils.b a2 = com.cmic.promopush.b.a();
            com.cmic.promopush.b.e(a2, "$pop_up_sdk");
            com.cmic.promopush.b.n(a2, PromoPush.getInstance(PromoDialogFragment.this.getActivity(), this.b, this.c).getRzzzId());
            com.cmic.promopush.b.c(a2, this.f4008a.c());
            com.cmic.promopush.b.a(a2, this.f4008a.a());
            com.cmic.promopush.b.h(a2, this.f4008a.f());
            com.cmic.promopush.b.b(a2, this.f4008a.b());
            com.cmic.promopush.b.b(a2);
            f.a(PromoDialogFragment.this.getActivity(), this.b, this.c, a2);
            g.o(this.d, this.f4008a.c());
            g.a(this.d, this.f4008a.a());
            g.j(this.d, p.a());
            j.a(PromoDialogFragment.this.getActivity(), this.b, this.d);
        }
    }

    public class d implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.cmic.promopush.bean.c f4009a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b d;

        public d(com.cmic.promopush.bean.c cVar, String str, String str2, com.cmic.tyrz_android_common.utils.b bVar) {
            this.f4009a = cVar;
            this.b = str;
            this.c = str2;
            this.d = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f4009a.h().equals("0")) {
                PromoDialogFragment.this.clickAD(this.b, this.c, this.f4009a, this.d);
            }
        }
    }

    public static PromoDialogFragment getNewInstance(String str, String str2, int i, int i2, com.cmic.promopush.bean.c cVar, com.cmic.tyrz_android_common.utils.b bVar, OnPromoDialogCallBack onPromoDialogCallBack) {
        Bundle bundle = new Bundle();
        bundle.putString("appid", str);
        bundle.putString(PUSHID, str2);
        bundle.putInt("width", i);
        bundle.putInt("height", i2);
        bundle.putSerializable("data", cVar);
        bundle.putSerializable(LOG, bVar);
        PromoDialogFragment promoDialogFragment = new PromoDialogFragment();
        promoDialogFragment.setArguments(bundle);
        promoDialogFragment.setDialogListener(onPromoDialogCallBack);
        return promoDialogFragment;
    }

    public void clickAD(String str, String str2, com.cmic.promopush.bean.c cVar, com.cmic.tyrz_android_common.utils.b bVar) {
        String encode;
        dismiss();
        e eVar = this.mediaUtil;
        if (eVar != null) {
            eVar.c();
        }
        String rzzzId = PromoPush.getInstance(getActivity(), str, str2).getRzzzId();
        String f = cVar.f();
        String e = cVar.e();
        if (!TextUtils.isEmpty(f)) {
            if (!TextUtils.isEmpty(e)) {
                try {
                    encode = URLEncoder.encode(e, "UTF-8");
                } catch (UnsupportedEncodingException e2) {
                    RzLogUtils.e(PromoPush.TAG, e2);
                }
                f = r.a(f, "rzzzid=" + rzzzId + "&appid=" + str + "&pushid=" + str2 + "&extField=" + encode);
            }
            encode = "";
            f = r.a(f, "rzzzid=" + rzzzId + "&appid=" + str + "&pushid=" + str2 + "&extField=" + encode);
        }
        RzLogUtils.d(PromoPush.TAG, "window click result gourl is " + f);
        OnPromoDialogCallBack onPromoDialogCallBack = this.mListener;
        if (onPromoDialogCallBack != null) {
            onPromoDialogCallBack.onImageClick(cVar.a(), cVar.c(), f);
        }
        com.cmic.tyrz_android_common.utils.b a2 = com.cmic.promopush.b.a();
        com.cmic.promopush.b.e(a2, "$pop_up_sdk");
        com.cmic.promopush.b.n(a2, PromoPush.getInstance(getActivity(), str, str2).getRzzzId());
        com.cmic.promopush.b.c(a2, cVar.c());
        com.cmic.promopush.b.a(a2, cVar.a());
        com.cmic.promopush.b.h(a2, cVar.f());
        com.cmic.promopush.b.b(a2, cVar.b());
        com.cmic.promopush.b.a(a2);
        f.a(getActivity(), str, str2, a2);
        g.o(bVar, cVar.c());
        g.a(bVar, cVar.a());
        g.j(bVar, p.a());
        g.l(bVar, rzzzId);
        g.d(bVar, f);
        j.a(getActivity(), str, bVar);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        if (window != null) {
            window.requestFeature(1);
        } else {
            RzLogUtils.d(PromoPush.TAG, "onCreateView dialogWindow is null");
        }
        return layoutInflater.inflate(R.layout.rl_dialog_promo, viewGroup, false);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        e eVar = this.mediaUtil;
        if (eVar != null) {
            eVar.c();
        }
        super.onDetach();
    }

    @Override // android.app.Fragment
    public void onPause() {
        e eVar = this.mediaUtil;
        if (eVar != null) {
            eVar.a();
        }
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setLayout(getArguments().getInt("width"), getArguments().getInt("height") + i.a(getActivity(), 40.0f));
        } else {
            RzLogUtils.d(PromoPush.TAG, "dialogWindow is null");
        }
        e eVar = this.mediaUtil;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        this.mDialogRootView = (RelativeLayout) view.findViewById(R.id.rl_root_view);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            RzLogUtils.d(PromoPush.TAG, "dialogWindow is null");
        }
        com.cmic.promopush.bean.c cVar = (com.cmic.promopush.bean.c) getArguments().getSerializable("data");
        com.cmic.tyrz_android_common.utils.b bVar = (com.cmic.tyrz_android_common.utils.b) getArguments().getSerializable(LOG);
        String string = getArguments().getString("appid");
        String string2 = getArguments().getString(PUSHID);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_close);
        if (cVar.d().equals("1")) {
            str = com.cmic.promopush.a.a().a(getActivity(), cVar.b());
            RzLogUtils.d(PromoPush.TAG, " fragment load adImgPath" + str);
        } else {
            str = "";
        }
        RzLogUtils.d(PromoPush.TAG, " fragment load data.getAdUrl()" + cVar.b());
        if (cVar.b().contains(".mp4") || cVar.b().contains(".avi")) {
            View findViewById = view.findViewById(R.id.iv_ad_loading);
            findViewById.setVisibility(0);
            View findViewById2 = view.findViewById(R.id.iv_ad_video);
            this.mAdIv = findViewById2;
            findViewById2.setVisibility(0);
            e eVar = new e();
            this.mediaUtil = eVar;
            eVar.a((SurfaceView) this.mAdIv, cVar.b(), findViewById, getArguments().getInt("width"), getArguments().getInt("height"));
        } else if (cVar.b().contains(".gif")) {
            View findViewById3 = view.findViewById(R.id.iv_ad_gif);
            this.mAdIv = findViewById3;
            findViewById3.setVisibility(0);
            try {
                FileInputStream fileInputStream = new FileInputStream(str);
                ViewGroup.LayoutParams layoutParams = this.mAdIv.getLayoutParams();
                layoutParams.width = getArguments().getInt("width");
                layoutParams.height = getArguments().getInt("height");
                this.mAdIv.setLayoutParams(layoutParams);
                ((GifView) this.mAdIv).setMovieResource(fileInputStream);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            View findViewById4 = view.findViewById(R.id.iv_ad);
            this.mAdIv = findViewById4;
            findViewById4.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = this.mAdIv.getLayoutParams();
            layoutParams2.width = getArguments().getInt("width");
            layoutParams2.height = getArguments().getInt("height");
            this.mAdIv.setLayoutParams(layoutParams2);
            o.a(new a(str));
            if (cVar.h().equals("1")) {
                this.mAdIv.post(new b(cVar, string, string2, bVar));
            }
        }
        imageView.setOnClickListener(new c(cVar, string, string2, bVar));
        setCancelable(false);
        this.mAdIv.setOnClickListener(new d(cVar, string, string2, bVar));
    }

    public void setDialogListener(OnPromoDialogCallBack onPromoDialogCallBack) {
        this.mListener = onPromoDialogCallBack;
    }
}
