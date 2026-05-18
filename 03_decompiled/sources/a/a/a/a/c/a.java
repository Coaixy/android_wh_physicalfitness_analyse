package a.a.a.a.c;

import a.a.a.a.b.c;
import a.a.a.a.b.d;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.lufunds.sdk.asset.R;
import com.lufunds.sdk.asset.model.AssetInfoModel;
import com.lufunds.sdk.asset.page.AssetController;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1094a = "a";
    public TextView b;
    public ImageView c;
    public ImageView d;
    public TextView e;
    public ImageView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public AssetInfoModel l;

    @NonNull
    public final View m;
    public c n;

    /* renamed from: a.a.a.a.c.a$a, reason: collision with other inner class name */
    public class C0001a extends ViewOutlineProvider {
        public C0001a(a aVar) {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), d.a(10));
        }
    }

    public a(c cVar) {
        this.n = cVar;
        View findViewById = cVar.a().findViewById(R.id.asset_view);
        this.m = findViewById;
        this.b = (TextView) findViewById.findViewById(R.id.title_view);
        this.c = (ImageView) findViewById.findViewById(R.id.bg_view);
        this.d = (ImageView) findViewById.findViewById(R.id.eye_view);
        this.e = (TextView) findViewById.findViewById(R.id.activity_view);
        this.f = (ImageView) findViewById.findViewById(R.id.arrow_view);
        this.g = (TextView) findViewById.findViewById(R.id.asset_text_view);
        this.h = (TextView) findViewById.findViewById(R.id.asset_amount_view);
        this.i = (TextView) findViewById.findViewById(R.id.income_text_view);
        this.j = (TextView) findViewById.findViewById(R.id.income_amount_view);
        this.k = (TextView) findViewById.findViewById(R.id.btn_view);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ContextCompat.getColor(findViewById.getContext(), R.color.color_FFFFFF));
        gradientDrawable.setCornerRadius(d.a(10));
        findViewById.setBackground(gradientDrawable);
        this.c.setClipToOutline(true);
        this.c.setOutlineProvider(new C0001a(this));
        this.h.setTypeface(d.a());
        this.j.setTypeface(d.a());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(d.a(1), ContextCompat.getColor(findViewById.getContext(), R.color.color_FF7214));
        gradientDrawable2.setColor(ContextCompat.getColor(findViewById.getContext(), R.color.color_FFFFFF));
        gradientDrawable2.setCornerRadius(d.a(14));
        this.k.setBackground(gradientDrawable2);
        this.d.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
    }

    public void a(String str) {
        if (d.a((CharSequence) str)) {
            return;
        }
        Activity activity = a.a.a.a.b.a.f1088a;
        if (activity == null || activity.isFinishing()) {
            d.a(f1094a, "容器已销毁，跳转异常!");
            return;
        }
        Intent intent = new Intent(a.a.a.a.b.a.f1088a, (Class<?>) AssetController.class);
        intent.addFlags(603979776);
        Bundle bundle = new Bundle();
        bundle.putString(AssetController.KEY_H5_URL_DATA, str);
        intent.putExtras(bundle);
        a.a.a.a.b.a.f1088a.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AssetInfoModel.ConfigData configData;
        String str;
        if (view.getId() == this.m.getId()) {
            c cVar = this.n;
            cVar.d.authorize(cVar.e);
            return;
        }
        if (view.getId() == this.d.getId()) {
            boolean z = !d.b();
            SharedPreferences.Editor edit = d.c.edit();
            edit.putBoolean("KEY_ASSETS_EYE", z);
            edit.apply();
            a(d.b());
            return;
        }
        if (view.getId() == this.k.getId()) {
            AssetInfoModel.AssetInfo assetInfo = this.l.assetInfo;
            if (assetInfo == null) {
                return;
            } else {
                str = a.a.a.a.a.a().c ? "https://mp-ali-stg4.lufundtest.lufunds.com/lupromo/quicksite/release/lufax/page386/index" : assetInfo.btnSchema;
            }
        } else if ((view.getId() != this.e.getId() && view.getId() != this.f.getId()) || (configData = this.l.configData) == null) {
            return;
        } else {
            str = configData.link;
        }
        a(str);
    }

    public final void a(boolean z) {
        TextView textView;
        Context context;
        int i;
        if (!z) {
            this.d.setBackground(ContextCompat.getDrawable(this.m.getContext(), R.mipmap.eye_close));
            this.h.setText("*****");
            this.j.setText("*****");
            this.h.setTextColor(ContextCompat.getColor(this.m.getContext(), R.color.color_000000));
            this.j.setTextColor(ContextCompat.getColor(this.m.getContext(), R.color.color_000000));
            return;
        }
        this.d.setBackground(ContextCompat.getDrawable(this.m.getContext(), R.mipmap.eye_open));
        String str = this.l.assetInfo.totalAmount;
        if (str != null) {
            this.h.setText(str);
        }
        String str2 = this.l.assetInfo.yesProfit;
        if (str2 != null) {
            if (str2.startsWith("+")) {
                textView = this.j;
                context = this.m.getContext();
                i = R.color.color_FF7214;
            } else {
                textView = this.j;
                context = this.m.getContext();
                i = R.color.color_000000;
            }
            textView.setTextColor(ContextCompat.getColor(context, i));
            this.j.setText(this.l.assetInfo.yesProfit);
        }
    }
}
