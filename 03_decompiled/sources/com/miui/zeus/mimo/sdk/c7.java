package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c7 extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    public Context f6658a;
    public View.OnClickListener b;
    public z7 c;
    public Activity d;
    public TextView e;
    public MimoAdInfo f;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.miui.zeus.mimo.sdk.b.a(AdEvent.POPUP_WINDOW_QUIT, c7.this.f);
            View.OnClickListener onClickListener = c7.this.b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            c7.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.miui.zeus.mimo.sdk.b.a(AdEvent.POPUP_WINDOW_CONTINUE, c7.this.f);
            c7.this.getClass();
            c7.this.dismiss();
        }
    }

    public c7(@NonNull Activity activity, Context context, MimoAdInfo mimoAdInfo, int i) {
        super(activity, i);
        this.d = activity;
        this.f6658a = context;
        this.f = mimoAdInfo;
    }

    public int a() {
        return a0.D4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cb  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            super.onCreate(r7)
            android.content.Context r7 = r6.f6658a
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = r6.a()
            r1 = 0
            r2 = 0
            android.view.View r7 = r7.inflate(r0, r1, r2)
            r6.setContentView(r7)
            int r0 = com.miui.zeus.mimo.sdk.a0.Z
            android.view.View r0 = r7.findViewById(r0)
            com.miui.zeus.mimo.sdk.c7$a r1 = new com.miui.zeus.mimo.sdk.c7$a
            r1.<init>()
            r0.setOnClickListener(r1)
            int r0 = com.miui.zeus.mimo.sdk.a0.W0
            android.view.View r0 = r7.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.miui.zeus.mimo.sdk.c7$b r1 = new com.miui.zeus.mimo.sdk.c7$b
            r1.<init>()
            r0.setOnClickListener(r1)
            int r1 = com.miui.zeus.mimo.sdk.a0.g5
            android.view.View r7 = r7.findViewById(r1)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r6.e = r7
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r7 = r6.f
            boolean r7 = r7.u()
            if (r7 == 0) goto L6b
            android.widget.TextView r7 = r6.e
            if (r7 == 0) goto L6b
            r1 = 34
            byte[] r1 = new byte[r1]
            r1 = {x00e6: FILL_ARRAY_DATA , data: [-126, -36, -23, -117, -34, -116, -124, -53, -66, -42, -65, -10, -128, -19, -17, -117, -32, -116, -120, -57, -76, -43, -72, -16, -125, -63, -12, -122, -23, -128, -124, -10, -108, 17} // fill-array
            java.lang.String r3 = "fdbcc1"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r3)
            r7.setText(r1)
            r7 = 9
            byte[] r7 = new byte[r7]
            r7 = {x00fc: FILL_ARRAY_DATA , data: [-128, -27, -18, -42, -100, -65, -122, -56, -69} // fill-array
            java.lang.String r1 = "ecc116"
            java.lang.String r7 = ijiami_1011.s.s.s.d(r7, r1)
        L67:
            r0.setText(r7)
            goto L95
        L6b:
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r7 = r6.f
            boolean r7 = r7.s()
            if (r7 == 0) goto L95
            android.widget.TextView r7 = r6.e
            if (r7 == 0) goto L95
            r1 = 24
            byte[] r1 = new byte[r1]
            r1 = {x0106: FILL_ARRAY_DATA , data: [-39, -106, -15, -45, -72, -52, -122, -34, -95, -42, -86, -7, -40, -101, -30, -47, -71, -13, -124, -64, -92, -43, -67, -41} // fill-array
            java.lang.String r3 = "19d46e"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r3)
            r7.setText(r1)
            r7 = 12
            byte[] r7 = new byte[r7]
            r7 = {x0116: FILL_ARRAY_DATA , data: [-33, -35, -98, -41, -34, -102, -119, -54, -89, -41, -71, -49} // fill-array
            java.lang.String r1 = "8f90e7"
            java.lang.String r7 = ijiami_1011.s.s.s.d(r7, r1)
            goto L67
        L95:
            android.view.Window r7 = r6.getWindow()
            if (r7 != 0) goto L9c
            goto Lde
        L9c:
            android.view.WindowManager$LayoutParams r0 = r7.getAttributes()
            if (r0 != 0) goto La3
            goto Lde
        La3:
            android.app.Activity r1 = r6.d
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            r3 = 1101004800(0x41a00000, float:20.0)
            r4 = 2
            if (r1 != r4) goto Lcb
            android.app.Activity r1 = r6.d
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.heightPixels
        Lc0:
            android.content.Context r5 = r6.f6658a
            int r3 = com.miui.zeus.mimo.sdk.w8.a(r5, r3)
            int r3 = r3 * r4
            int r1 = r1 - r3
            r0.width = r1
            goto Ld8
        Lcb:
            android.app.Activity r1 = r6.d
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.widthPixels
            goto Lc0
        Ld8:
            r1 = -2
            r0.height = r1
            r7.setAttributes(r0)
        Lde:
            r6.setCanceledOnTouchOutside(r2)
            r6.setCancelable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.c7.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        com.miui.zeus.mimo.sdk.b.a(AdEvent.POPUP_WINDOW_VIEW, this.f);
    }
}
