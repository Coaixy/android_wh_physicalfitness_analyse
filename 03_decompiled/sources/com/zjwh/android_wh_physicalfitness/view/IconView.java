package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.Utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class IconView extends RelativeLayout {
    private ImageView mIvIcon;
    private ImageView mIvSex;

    public IconView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mIvIcon = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.mIvIcon.setImageResource(R.drawable.default_round_male);
        this.mIvIcon.setId(R.id.user_icon);
        addView(this.mIvIcon, layoutParams);
        this.mIvSex = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(8, this.mIvIcon.getId());
        layoutParams2.addRule(7, this.mIvIcon.getId());
        this.mIvSex.setImageResource(R.drawable.ic_male_selected);
        addView(this.mIvSex, layoutParams2);
    }

    public void setData(String iconUrl, int sex) {
        Utils.setIcon(getContext(), iconUrl, this.mIvIcon, sex);
        this.mIvSex.setImageResource(sex == 0 ? R.drawable.ic_female_selected : R.drawable.ic_male_selected);
    }

    public IconView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public void setData(Bitmap bitmap, int sex) {
        this.mIvIcon.setImageBitmap(bitmap);
        this.mIvSex.setImageResource(sex == 0 ? R.drawable.ic_female_selected : R.drawable.ic_male_selected);
    }

    public IconView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public void setData(int icon, int sex) {
        this.mIvIcon.setImageResource(icon);
        this.mIvSex.setImageResource(sex == 0 ? R.drawable.ic_female_selected : R.drawable.ic_male_selected);
    }
}
