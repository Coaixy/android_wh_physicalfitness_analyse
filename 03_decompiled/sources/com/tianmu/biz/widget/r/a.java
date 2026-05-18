package com.tianmu.biz.widget.r;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.c.g.o0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private d f10457a;
    private TextView b;

    /* renamed from: com.tianmu.biz.widget.r.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC1054a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10458a;

        public ViewOnClickListenerC1054a(a aVar) {
            this.f10458a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10458a.dismiss();
            if (this.f10458a.f10457a != null) {
                this.f10458a.f10457a.a();
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10459a;

        public b(a aVar) {
            this.f10459a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10459a.dismiss();
            if (this.f10459a.f10457a != null) {
                this.f10459a.f10457a.b();
            }
        }
    }

    public class c implements DialogInterface.OnCancelListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10460a;

        public c(a aVar) {
            this.f10460a = aVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (this.f10460a.f10457a != null) {
                this.f10460a.f10457a.b();
            }
        }
    }

    public interface d {
        void a();

        void b();
    }

    public a(@NonNull Context context) {
        super(context);
        requestWindowFeature(1);
        setContentView(o0.f10610a);
        this.b = (TextView) findViewById(o0.b);
        Button button = (Button) findViewById(o0.c);
        ((Button) findViewById(o0.d)).setOnClickListener(new ViewOnClickListenerC1054a(this));
        button.setOnClickListener(new b(this));
        setOnCancelListener(new c(this));
    }

    public void a(d dVar) {
        this.f10457a = dVar;
    }

    public void a(String str) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
