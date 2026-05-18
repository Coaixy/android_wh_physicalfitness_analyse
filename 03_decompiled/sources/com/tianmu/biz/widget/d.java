package com.tianmu.biz.widget;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.utils.b1;
import com.tianmu.config.ImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10422a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private AdTargetView e;
    private TextView f;
    private TextView g;

    public class a implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.c f10423a;
        final d b;

        public a(d dVar, com.tianmu.c.j.c cVar) {
            this.b = dVar;
            this.f10423a = cVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            com.tianmu.c.j.c cVar = this.f10423a;
            if (cVar == null || TextUtils.isEmpty(cVar.Q())) {
                return false;
            }
            TargetViewFeedbackActivity.startActivity(this.b.getContext(), this.f10423a.Q());
            return true;
        }
    }

    public d(@NonNull Context context) {
        super(context);
        a();
    }

    private void a() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.tianmu.c.g.o.f10609a, (ViewGroup) this, true);
        this.f10422a = inflate;
        this.b = (ImageView) inflate.findViewById(com.tianmu.c.g.o.d);
        this.c = (TextView) this.f10422a.findViewById(com.tianmu.c.g.o.e);
        this.d = (TextView) this.f10422a.findViewById(com.tianmu.c.g.o.f);
        AdTargetView adTargetView = (AdTargetView) this.f10422a.findViewById(com.tianmu.c.g.o.j);
        this.e = adTargetView;
        adTargetView.a();
        this.f = (TextView) this.f10422a.findViewById(com.tianmu.c.g.o.k);
        this.g = (TextView) this.f10422a.findViewById(com.tianmu.c.g.o.l);
    }

    public TextView getActionBtn() {
        return this.g;
    }

    public void setActionText(String str) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setAppInfo(com.tianmu.c.j.g gVar) {
        if (gVar == null || gVar.j() == null || !gVar.a0()) {
            return;
        }
        TextView textView = (TextView) this.f10422a.findViewById(com.tianmu.c.g.o.h);
        textView.setText(b1.a(getContext(), gVar.j(), true, false));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void setBottomBlankSpace(int i) {
        View findViewById = this.f10422a.findViewById(com.tianmu.c.g.o.b);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById.getLayoutParams();
        double d = i;
        layoutParams.height = (int) (0.3d * d);
        findViewById.setLayoutParams(layoutParams);
        View findViewById2 = this.f10422a.findViewById(com.tianmu.c.g.o.c);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) findViewById2.getLayoutParams();
        layoutParams2.height = (int) (d * 0.7d);
        findViewById2.setLayoutParams(layoutParams2);
    }

    public void setData(com.tianmu.c.j.c cVar) {
        if (cVar == null) {
            return;
        }
        this.c.setText(cVar.getTitle());
        this.d.setText(cVar.getDesc());
        this.e.setText(cVar.h());
        this.e.setOnLongClickListener(new a(this, cVar));
        if (!TextUtils.isEmpty(cVar.f())) {
            this.f.setText(cVar.f());
            this.f.setVisibility(0);
        }
        ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
        if (TextUtils.isEmpty(cVar.getAppIconUrl()) || imageLoader == null) {
            return;
        }
        imageLoader.loadRoundImage(getContext(), 5, cVar.getAppIconUrl(), this.b);
    }

    public void setTvActionAnimation(AlphaAnimation alphaAnimation) {
        ((TextView) this.f10422a.findViewById(com.tianmu.c.g.o.g)).startAnimation(alphaAnimation);
    }
}
