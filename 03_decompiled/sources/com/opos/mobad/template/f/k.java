package com.opos.mobad.template.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.baseview.BaseImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k extends RelativeLayout implements d {

    /* renamed from: a, reason: collision with root package name */
    private BaseImageView f8981a;
    private h b;
    private a.InterfaceC0977a c;
    private Context d;

    public k(Context context) {
        super(context);
        if (context == null) {
            return;
        }
        this.d = context.getApplicationContext();
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        BaseImageView a2 = a(context);
        this.f8981a = a2;
        addView(a2);
        h hVar = new h(context, 1);
        this.b = hVar;
        addView(hVar);
    }

    @Override // com.opos.mobad.template.f.d
    public RelativeLayout a() {
        return this;
    }

    private BaseImageView a(Context context) {
        BaseImageView baseImageView = new BaseImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        baseImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        baseImageView.setLayoutParams(layoutParams);
        return baseImageView;
    }

    @Override // com.opos.mobad.template.f.d
    public void a(Bitmap bitmap) {
        BaseImageView baseImageView;
        if (this.d == null || (baseImageView = this.f8981a) == null) {
            return;
        }
        baseImageView.setImageBitmap(bitmap);
    }

    @Override // com.opos.mobad.template.f.d
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.c = interfaceC0977a;
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(interfaceC0977a);
        }
    }

    @Override // com.opos.mobad.template.f.d
    public void a(com.opos.mobad.template.cmn.baseview.f fVar) {
        BaseImageView baseImageView = this.f8981a;
        if (baseImageView != null) {
            baseImageView.a(fVar);
        }
    }

    @Override // com.opos.mobad.template.f.d
    public void a(com.opos.mobad.template.cmn.p pVar) {
        BaseImageView baseImageView = this.f8981a;
        if (baseImageView != null) {
            baseImageView.setOnClickListener(pVar);
            this.f8981a.setOnTouchListener(pVar);
        }
    }

    @Override // com.opos.mobad.template.f.d
    public void a(com.opos.mobad.template.d.b bVar, Bitmap bitmap) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(bVar, bitmap);
        }
    }
}
