package com.kwad.components.ad.reward.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPreviewTopBarView extends KSFrameLayout implements View.OnClickListener {
    private String Fd;
    private String Fe;
    private ProgressBar Ff;
    private TextView Fg;
    private long Fh;
    private long Fi;
    private boolean Fj;
    private a Fk;
    private ImageView cD;
    private TextView wv;

    public interface a {
        void H(boolean z);

        void I(boolean z);
    }

    public RewardPreviewTopBarView(@NonNull Context context) {
        super(context);
        this.Fd = " 秒后即可获得奖励";
        this.Fe = "恭喜你获得奖励";
        this.Fh = -1L;
        this.Fj = false;
    }

    @MainThread
    private void e(long j, long j2) {
        this.Ff.setProgress((int) (j2 - j));
    }

    @MainThread
    private void f(boolean z, boolean z2) {
        if (this.Fj) {
            this.wv.setVisibility(0);
        } else {
            this.wv.setVisibility(8);
            this.Fg.setText(this.Fe);
            a aVar = this.Fk;
            if (aVar != null) {
                aVar.I(false);
            }
        }
        this.Fj = true;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super.init(context, attributeSet);
        View.inflate(getContext(), R.layout.ksad_activity_preview_topbar, this);
        this.Ff = (ProgressBar) findViewById(R.id.ksad_preview_topbar_progress);
        this.wv = (TextView) findViewById(R.id.ksad_preview_topbar_reward_tips);
        this.Fg = (TextView) findViewById(R.id.ksad_preview_topbar_reward_count);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_preview_topbar_close);
        this.cD = imageView;
        imageView.setVisibility(8);
        this.cD.setOnClickListener(this);
    }

    public final boolean lE() {
        return this.Fj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (!view.equals(this.cD) || (aVar = this.Fk) == null) {
            return;
        }
        aVar.H(this.Fj);
    }

    @MainThread
    public final void s(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        TextView textView = this.Fg;
        if (textView != null) {
            textView.setText(ceil + this.Fd);
        }
        e(j, this.Fh);
        if (this.Fh - j >= this.Fi && this.cD.getVisibility() != 0) {
            this.cD.setVisibility(0);
        }
        if (ceil <= 0) {
            f(true, false);
        }
    }

    @MainThread
    public void setCloseBtnDelayShowDuration(long j) {
        this.Fi = j;
        if (j <= 0) {
            this.cD.setVisibility(0);
        }
    }

    @MainThread
    public void setRewardTips(String str) {
        TextView textView = this.wv;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public void setTopBarListener(a aVar) {
        this.Fk = aVar;
    }

    @MainThread
    public void setTotalCountDuration(long j) {
        this.Fh = j;
        this.Ff.setMax((int) j);
    }

    public RewardPreviewTopBarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Fd = " 秒后即可获得奖励";
        this.Fe = "恭喜你获得奖励";
        this.Fh = -1L;
        this.Fj = false;
    }

    public RewardPreviewTopBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Fd = " 秒后即可获得奖励";
        this.Fe = "恭喜你获得奖励";
        this.Fh = -1L;
        this.Fj = false;
    }
}
