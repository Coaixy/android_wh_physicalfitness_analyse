package com.yfanads.android.custom.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.yfanads.ads.R;
import com.yfanads.android.model.FeedBean;
import com.yfanads.android.model.template.BaseTemplateData;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.ViewUtils;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdBaseViewHolder {
    public TextView adDes;
    public ImageView adLogoIcon;
    public ImageView closeBtn;
    public LinearLayout comlianceArea;
    public TextView complianceContent;
    public View convertView;
    public RelativeLayout dislikeBtn;
    public View dyClickView;
    public ImageView imageBlur;
    public RelativeLayout mClose;
    public FrameLayout mediaViewFrame;
    public View onClickView;
    public RelativeLayout showImageArea;
    public ImageView showImg;
    public ViewGroup viewGroup;

    public enum Style {
        TYPE_VIDEO,
        TYPE_IMG
    }

    public AdBaseViewHolder(View view) {
        this.convertView = view;
        this.viewGroup = (ViewGroup) view.findViewById(R.id.ad_container);
        this.showImg = (ImageView) view.findViewById(R.id.ad_image);
        this.showImageArea = (RelativeLayout) view.findViewById(R.id.ad_image_area);
        this.imageBlur = (ImageView) view.findViewById(R.id.ad_image_blur);
        this.onClickView = view.findViewById(R.id.ad_image_click);
        this.adDes = (TextView) view.findViewById(R.id.ad_desc);
        this.dislikeBtn = (RelativeLayout) view.findViewById(R.id.feed_area);
        this.adLogoIcon = (ImageView) view.findViewById(R.id.ad_log);
        this.mClose = (RelativeLayout) view.findViewById(R.id.ad_close_area);
        this.closeBtn = (ImageView) view.findViewById(R.id.ad_close);
        this.comlianceArea = (LinearLayout) view.findViewById(R.id.compliance_content_area);
        this.complianceContent = (TextView) view.findViewById(R.id.compliance_content);
        this.mediaViewFrame = (FrameLayout) view.findViewById(R.id.media_view_frame);
        this.dyClickView = view.findViewById(R.id.dy_click_view);
    }

    public int getActionRes(BaseTemplateData.InteractiveStyle interactiveStyle) {
        return interactiveStyle == BaseTemplateData.InteractiveStyle.SHAKE ? R.string.yf_shake : interactiveStyle == BaseTemplateData.InteractiveStyle.CLICK_SHAKE ? R.string.yf_shake_click : interactiveStyle == BaseTemplateData.InteractiveStyle.TWIST ? R.string.yf_twist : interactiveStyle == BaseTemplateData.InteractiveStyle.CLICK_TWIST ? R.string.yf_twist_click : interactiveStyle == BaseTemplateData.InteractiveStyle.SLIDE ? R.string.yf_slide : interactiveStyle == BaseTemplateData.InteractiveStyle.CLICK_SLIDE ? R.string.yf_slide_click : R.string.yf_shake;
    }

    public View getCloseView(BaseTemplateData baseTemplateData) {
        return this.closeBtn;
    }

    public void setInteractionVisible(int i) {
    }

    public void showCloseStyle(int i) {
        showCloseStyle(i, 2);
    }

    public void showFeedArea(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.dislikeBtn.getLayoutParams();
        int dip2px = ScreenUtil.dip2px(this.dislikeBtn.getContext(), 5.0f);
        layoutParams.setMargins(dip2px, dip2px, dip2px, dip2px);
        layoutParams.addRule(i == 1 ? 21 : 20);
        this.dislikeBtn.setLayoutParams(layoutParams);
    }

    public void showStyleView(Style style) {
        showStyleView(style, true);
    }

    public boolean startCountDown(BaseTemplateData baseTemplateData) {
        return false;
    }

    public void updBgRadius() {
        ViewUtils.setRadius(this.viewGroup, 20);
        ViewUtils.setRadius(this.imageBlur, 20);
        ViewUtils.setRadius(this.showImageArea, 20);
        ViewUtils.setRadius(this.showImg, 20);
    }

    public void updateBarClickable(boolean z) {
    }

    public void updateClickSize(BaseTemplateData baseTemplateData) {
        float clickRatio = baseTemplateData.getClickRatio();
        int i = (int) (baseTemplateData.popWidth * clickRatio);
        int i2 = (int) (baseTemplateData.popHeight * clickRatio);
        YFLog.debug("updateClickSize width = " + i + " , height = " + i2 + " , clickRatio " + clickRatio);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
        layoutParams.addRule(13);
        this.dyClickView.setLayoutParams(layoutParams);
    }

    public void updateCountDown(BaseTemplateData baseTemplateData, int i) {
    }

    @Deprecated
    public void updateFeedView(Context context, View view, FeedBean feedBean) {
    }

    public void updateInteraction(Context context, BaseTemplateData baseTemplateData) {
    }

    public void updateNativeView(BaseTemplateData baseTemplateData) {
    }

    public void updateShowView(Context context, BaseTemplateData baseTemplateData) {
    }

    public void setInteractionVisible(int i, int i2) {
    }

    public void showCloseStyle(int i, int i2) {
        YFLog.debug(" showCloseStyle size " + i);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.closeBtn.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.closeBtn.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mClose.getLayoutParams();
        layoutParams2.addRule(i2 == 1 ? 20 : 21);
        this.mClose.setLayoutParams(layoutParams2);
    }

    public void showStyleView(Style style, boolean z) {
        if (z) {
            updBgRadius();
        }
        boolean z2 = style == Style.TYPE_VIDEO;
        this.showImg.setVisibility(z2 ? 8 : 0);
        this.showImageArea.setVisibility(z2 ? 8 : 0);
        this.mediaViewFrame.setVisibility(z2 ? 0 : 8);
    }

    @Deprecated
    public void updateFeedView(Context context, FeedBean feedBean) {
    }

    public void updateFeedView(BaseTemplateData baseTemplateData) {
        ImageView imageView;
        int i = baseTemplateData.adLogo;
        if (i <= 0 || (imageView = this.adLogoIcon) == null) {
            return;
        }
        imageView.setImageResource(i);
    }
}
