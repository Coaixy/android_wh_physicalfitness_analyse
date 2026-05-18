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
import com.tianmu.config.ImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10421a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private TextView e;

    public c(@NonNull Context context) {
        super(context);
        a();
    }

    private void a() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.tianmu.c.g.n.f10607a, (ViewGroup) this, true);
        this.f10421a = inflate;
        this.b = (ImageView) inflate.findViewById(com.tianmu.c.g.n.b);
        this.c = (TextView) this.f10421a.findViewById(com.tianmu.c.g.n.c);
        this.d = (TextView) this.f10421a.findViewById(com.tianmu.c.g.n.d);
        this.e = (TextView) this.f10421a.findViewById(com.tianmu.c.g.n.e);
    }

    public TextView getActionBtn() {
        return this.e;
    }

    public void setActionText(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setData(com.tianmu.c.j.c cVar) {
        if (cVar == null) {
            return;
        }
        this.c.setText(cVar.getTitle());
        this.d.setText(cVar.getDesc());
        ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
        if (TextUtils.isEmpty(cVar.getAppIconUrl()) || imageLoader == null) {
            return;
        }
        imageLoader.loadRoundImage(getContext(), 5, cVar.getAppIconUrl(), this.b);
    }
}
