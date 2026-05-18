package com.kwad.components.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsAutoCloseView extends LinearLayout implements View.OnClickListener {
    private static String Fa = "%s秒后自动关闭";
    private TextView avG;
    private ImageView avH;
    private a avI;
    private boolean avJ;
    private boolean avK;
    private int countDown;

    public interface a {
        void ei();

        void ej();
    }

    public KsAutoCloseView(Context context) {
        super(context);
        this.countDown = 10;
        this.avJ = true;
        this.avK = false;
        A(context);
    }

    private void A(Context context) {
        m.inflate(context, R.layout.ksad_auto_close, this);
        this.avG = (TextView) findViewById(R.id.ksad_auto_close_text);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_auto_close_btn);
        this.avH = imageView;
        imageView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i) {
        this.avG.setText(String.format(Fa, Integer.valueOf(i)));
    }

    public static /* synthetic */ int e(KsAutoCloseView ksAutoCloseView) {
        int i = ksAutoCloseView.countDown;
        ksAutoCloseView.countDown = i - 1;
        return i;
    }

    public final void ak(int i) {
        if (i <= 0) {
            return;
        }
        this.countDown = i;
        post(new bi() { // from class: com.kwad.components.core.widget.KsAutoCloseView.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (KsAutoCloseView.this.avJ) {
                    if (KsAutoCloseView.this.avK) {
                        KsAutoCloseView.this.postDelayed(this, 1000L);
                        return;
                    }
                    if (KsAutoCloseView.this.countDown == 0) {
                        if (KsAutoCloseView.this.avI != null) {
                            KsAutoCloseView.this.avI.ei();
                        }
                    } else {
                        KsAutoCloseView ksAutoCloseView = KsAutoCloseView.this;
                        ksAutoCloseView.G(ksAutoCloseView.countDown);
                        KsAutoCloseView.e(KsAutoCloseView.this);
                        KsAutoCloseView.this.postDelayed(this, 1000L);
                    }
                }
            }
        });
    }

    public final void bq(boolean z) {
        this.avJ = z;
        int i = z ? 0 : 8;
        TextView textView = this.avG;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.avI != null && view.equals(this.avH)) {
            this.avI.ej();
        }
    }

    public void setCountDownPaused(boolean z) {
        this.avK = z;
    }

    public void setViewListener(a aVar) {
        this.avI = aVar;
    }

    public KsAutoCloseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.countDown = 10;
        this.avJ = true;
        this.avK = false;
        A(context);
    }

    public KsAutoCloseView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.countDown = 10;
        this.avJ = true;
        this.avK = false;
        A(context);
    }

    @RequiresApi(api = 21)
    public KsAutoCloseView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.countDown = 10;
        this.avJ = true;
        this.avK = false;
        A(context);
    }
}
