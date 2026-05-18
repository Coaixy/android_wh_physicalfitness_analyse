package com.tianmu.biz.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.c.g.p0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10446a;
    private ImageView b;
    private TextView c;
    private AdTargetView d;
    private TextView e;

    public class a implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.c f10447a;
        final m b;

        public a(m mVar, com.tianmu.c.j.c cVar) {
            this.b = mVar;
            this.f10447a = cVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            com.tianmu.c.j.c cVar = this.f10447a;
            if (cVar == null || TextUtils.isEmpty(cVar.Q())) {
                return false;
            }
            TargetViewFeedbackActivity.startActivity(this.b.getContext(), this.f10447a.Q());
            return true;
        }
    }

    public m(@NonNull Context context) {
        super(context);
        a();
    }

    private void a() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(p0.f10612a, (ViewGroup) this, true);
        this.f10446a = inflate;
        this.b = (ImageView) inflate.findViewById(p0.b);
        this.c = (TextView) this.f10446a.findViewById(p0.c);
        this.d = (AdTargetView) this.f10446a.findViewById(p0.d);
        this.e = (TextView) this.f10446a.findViewById(p0.e);
    }

    public TextView getTvActionBtn() {
        return this.e;
    }

    public void setFeedbackListener(com.tianmu.c.j.c cVar) {
        AdTargetView adTargetView = this.d;
        if (adTargetView == null || cVar == null) {
            return;
        }
        adTargetView.setOnLongClickListener(new a(this, cVar));
    }

    public void a(String str, String str2, String str3) {
        if (this.b != null) {
            TianmuSDK.getInstance().getImageLoader().loadRoundImage(getContext(), 10, str, this.b, new com.tianmu.e.r.s.d.i());
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str2);
        }
        AdTargetView adTargetView = this.d;
        if (adTargetView != null) {
            adTargetView.setText(str3);
        }
    }
}
