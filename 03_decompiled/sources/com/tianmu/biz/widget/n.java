package com.tianmu.biz.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.c.g.r0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10448a;
    private TextView b;
    private ImageView c;
    private TextView d;
    private d e;
    private c f;
    private boolean g;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final n f10449a;

        public a(n nVar) {
            this.f10449a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f10449a.e != null) {
                this.f10449a.e.close();
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final n f10450a;

        public b(n nVar) {
            this.f10450a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10450a.g = false;
            this.f10450a.e();
            if (this.f10450a.f != null) {
                this.f10450a.f.a();
            }
        }
    }

    public interface c {
        void a();
    }

    public interface d {
        void close();
    }

    public n(@NonNull Context context) {
        super(context);
        c();
        d();
    }

    private void d() {
        this.c.setOnClickListener(new a(this));
        this.d.setOnClickListener(new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.g) {
            this.d.setVisibility(0);
            this.c.setVisibility(8);
        } else {
            this.d.setVisibility(8);
            this.c.setVisibility(0);
        }
    }

    public void b() {
        this.e = null;
    }

    public void setCountDownText(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(0);
            this.b.setText(i + " S");
        }
    }

    public void setListener(c cVar) {
        this.f = cVar;
    }

    public n(@NonNull Context context, boolean z) {
        super(context);
        this.g = z;
        c();
        d();
        e();
    }

    private void c() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(r0.f10616a, (ViewGroup) this, true);
        this.f10448a = inflate;
        this.b = (TextView) this.f10448a.findViewById(r0.c);
        this.c = (ImageView) this.f10448a.findViewById(r0.d);
        this.d = (TextView) this.f10448a.findViewById(r0.e);
    }

    public void a() {
        this.g = false;
        e();
    }

    public void setListener(d dVar) {
        this.e = dVar;
    }
}
