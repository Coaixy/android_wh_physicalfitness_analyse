package a.a.a.a.f;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import com.lufunds.sdk.asset.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class a extends Dialog {
    public a(Context context, boolean z) {
        super(context, R.style.MyDialog);
        setContentView(a(LayoutInflater.from(context), z));
        setCancelable(true);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -2);
        setCanceledOnTouchOutside(true);
        getWindow().setGravity(80);
    }

    public abstract View a(LayoutInflater layoutInflater, boolean z);
}
