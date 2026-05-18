package com.opos.cmn.module.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class WebViewActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private a f7512a;

    /* renamed from: com.opos.cmn.module.ui.WebViewActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements b {
        public AnonymousClass1() {
        }

        @Override // com.opos.cmn.module.ui.WebViewActivity.b
        public void a() {
            WebViewActivity.this.finish();
        }
    }

    public interface b {
        void a();
    }

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onDestroy();

    public static final class a extends RelativeLayout {

        /* renamed from: a, reason: collision with root package name */
        private LinearLayout f7514a;
        private TextView b;
        private Context c;
        private b d;
        private com.opos.cmn.module.ui.b.a.a e;

        /* renamed from: com.opos.cmn.module.ui.WebViewActivity$a$1, reason: invalid class name */
        public class AnonymousClass1 implements View.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.d != null) {
                    a.this.d.a();
                }
            }
        }

        public a(Context context) {
            super(context);
            this.c = com.opos.mobad.service.a.a(context.getApplicationContext());
            b();
        }

        private native void a(int i, b bVar);

        private native void b();

        public native void a();

        public native void a(String str, String str2);

        public void a(b bVar) {
            this.d = bVar;
        }
    }
}
