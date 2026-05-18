package com.kwad.components.core.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements View.OnClickListener {

    @Nullable
    private TextView Oi;

    @Nullable
    private ImageView Oj;

    @Nullable
    private ImageView Ok;

    @Nullable
    private InterfaceC0694a Ol;
    private ViewGroup wu;

    /* renamed from: com.kwad.components.core.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0694a {
        void x(View view);

        void y(View view);
    }

    public a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.ksad_kwad_web_title_bar);
        this.wu = viewGroup2;
        if (viewGroup2 == null) {
            return;
        }
        initView();
    }

    private void initView() {
        this.Oi = (TextView) this.wu.findViewById(R.id.ksad_kwad_titlebar_title);
        this.Oj = (ImageView) this.wu.findViewById(R.id.ksad_kwad_web_navi_back);
        ImageView imageView = (ImageView) this.wu.findViewById(R.id.ksad_kwad_web_navi_close);
        this.Ok = imageView;
        imageView.setOnClickListener(this);
        this.Oj.setOnClickListener(this);
    }

    public final void a(@Nullable InterfaceC0694a interfaceC0694a) {
        this.Ol = interfaceC0694a;
    }

    @MainThread
    public final void ak(boolean z) {
        ImageView imageView = this.Ok;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @MainThread
    public final void al(boolean z) {
        ImageView imageView = this.Oj;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final ViewGroup hW() {
        return this.wu;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.Ol == null) {
            return;
        }
        if (view.equals(this.Ok)) {
            this.Ol.y(view);
        } else if (view.equals(this.Oj)) {
            this.Ol.x(view);
        }
    }

    public final void a(b bVar) {
        TextView textView;
        com.kwad.sdk.core.d.c.d("KsTitleBarHelper", "bindView call model: " + bVar.toString());
        if (this.wu == null || (textView = this.Oi) == null) {
            return;
        }
        textView.setText(bVar.getTitle());
        int oq = bVar.oq();
        if (oq >= 0) {
            this.Oi.setTextColor(oq);
        }
        int or = bVar.or();
        if (or >= 0) {
            this.Oi.setBackgroundColor(or);
        }
    }
}
