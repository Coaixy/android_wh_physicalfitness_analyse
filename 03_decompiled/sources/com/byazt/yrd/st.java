package com.byazt.yrd;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.up.ClipImageView;
import com.byazt.yrd.k;
import com.byazt.yyx.sl;
import com.bytedance.gromore.R;

@com.byazt.od.st(st = {0, 1, 156, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends Dialog {
    public LinearLayout dm;
    public TextView eb;
    public TextView ix;
    public TextView k;
    public TextView l;
    public Activity lg;
    public final long m;
    public ClipImageView mi;
    public TextView re;
    public final com.byazt.bgu.ix sl;
    public TextView st;
    public long v;

    public st(@NonNull Activity activity, long j) {
        super(activity);
        this.lg = activity;
        this.m = j;
        this.sl = l.st().get(Long.valueOf(j));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.byazt.hx.l.st(this.lg);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.sl == null) {
            dismiss();
            return;
        }
        requestWindowFeature(1);
        setContentView(R.layout.ttdownloader_dialog_appinfo);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.ttdownloader_bg_transparent);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.v = this.sl.ix;
        st();
        mi.ix("lp_app_dialog_show", this.v);
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.yrd.st.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                mi.st("lp_app_dialog_cancel", st.this.v);
            }
        });
    }

    private void st() {
        this.st = (TextView) findViewById(R.id.tv_app_name);
        this.ix = (TextView) findViewById(R.id.tv_app_version);
        this.l = (TextView) findViewById(R.id.tv_app_developer);
        this.k = (TextView) findViewById(R.id.tv_app_detail);
        this.eb = (TextView) findViewById(R.id.tv_app_privacy);
        this.re = (TextView) findViewById(R.id.tv_give_up);
        this.mi = (ClipImageView) findViewById(R.id.iv_app_icon);
        this.dm = (LinearLayout) findViewById(R.id.ll_download);
        this.st.setText(t.st(this.sl.eb, "--"));
        this.ix.setText("版本号：" + t.st(this.sl.re, "--"));
        this.l.setText("开发者：" + t.st(this.sl.mi, "应用信息正在完善中"));
        this.mi.setRoundRadius(t.st(sl.getContext(), 8.0f));
        this.mi.setBackgroundColor(Color.parseColor("#EBEBEB"));
        k.st().st(this.m, new k.st() { // from class: com.byazt.yrd.st.2
            @Override // com.byazt.yrd.k.st
            public void st(Bitmap bitmap) {
                if (bitmap != null) {
                    st.this.mi.setImageBitmap(bitmap);
                } else {
                    mi.st(8, st.this.v);
                }
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.yrd.st.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.st().st(st.this.lg);
                AppDetailInfoActivity.st(st.this.lg, st.this.m);
                mi.st("lp_app_dialog_click_detail", st.this.v);
            }
        });
        this.eb.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.yrd.st.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.st().st(st.this.lg);
                AppPrivacyPolicyActivity.st(st.this.lg, st.this.m);
                mi.st("lp_app_dialog_click_privacy", st.this.v);
            }
        });
        this.re.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.yrd.st.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st.this.dismiss();
                mi.st("lp_app_dialog_click_giveup", st.this.v);
            }
        });
        this.dm.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.yrd.st.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mi.st("lp_app_dialog_click_download", st.this.v);
                ix.st().ix(st.this.v);
                st.this.dismiss();
            }
        });
    }
}
