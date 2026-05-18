package com.zjwh.android_wh_physicalfitness.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.PagerSlidingTabBean;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.PageTabEvt;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {
    private static final String TAG_TAB_BAR_VIEW_ACTIVE = "tab_bar_view_active";
    private static final String TAG_TAB_BAR_VIEW_INACTIVE = "tab_bar_view_inactive";
    public static final int TYPE_LINE = 0;
    public static final int TYPE_MIX = 3;
    public static final int TYPE_NONE = 1;
    public static final int TYPE_RED = 2;
    public int clickTabId;
    private long clickTime;
    private int currentPosition;
    private float currentPositionOffset;
    private LinearLayout.LayoutParams defaultTabLayoutParams;
    private LinearLayout.LayoutParams expandedTabLayoutParams;
    private int indicatorColor;
    private float indicatorHeight;
    private Paint indicatorPaint;
    private float indicatorStrokeWidth;
    private List<PagerSlidingTabBean> items;
    private int lastPosition;
    private int lastScrollX;
    private OnTabSelected mListener;
    private Path mPath;
    private int mUseType;
    private final PageListener pageListener;
    private ViewPager pager;
    private int scrollOffset;
    private boolean shouldExpand;
    private int tabBackground;
    private int tabCount;
    private int tabPadding;
    private int tabTextColor;
    private int tabTextColorHighlight;
    private float tabTextScale;
    private float tabTextSize;
    private float tabTextTranslationY;
    private LinearLayout tabsContainer;
    private int type;

    public interface OnTabSelected {
        void onTabSelected(View tab, int position);
    }

    public class PageListener implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.scrollToChild(pagerSlidingTabStrip.pager.getCurrentItem(), 0);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            PagerSlidingTabStrip.this.currentPosition = position;
            PagerSlidingTabStrip.this.currentPositionOffset = positionOffset;
            PagerSlidingTabStrip.this.scrollToChild(position, (int) (positionOffset * r4.tabsContainer.getChildAt(position).getWidth()));
            PagerSlidingTabStrip.this.invalidate();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.unSelectTab(pagerSlidingTabStrip.tabsContainer.findViewWithTag(PagerSlidingTabStrip.TAG_TAB_BAR_VIEW_ACTIVE), PagerSlidingTabStrip.this.lastPosition);
            PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip2.selectTab(pagerSlidingTabStrip2.tabsContainer.getChildAt(position), position);
            PagerSlidingTabStrip.this.lastPosition = position;
        }

        private PageListener() {
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.zjwh.android_wh_physicalfitness.view.PagerSlidingTabStrip.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        int currentPosition;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeInt(this.currentPosition);
        }

        public SavedState(Parcelable superState) {
            super(superState);
        }

        private SavedState(Parcel in) {
            super(in);
            this.currentPosition = in.readInt();
        }
    }

    public PagerSlidingTabStrip(Context context) {
        this(context, null);
    }

    private void addImageTab(final int position, int imageResId) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(imageResId);
        imageView.setBackgroundResource(this.tabBackground);
        addTab(position, imageView);
    }

    private void addMessageTab(final int position, String title, int messageCount) {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.sliding_tab_message_view, (ViewGroup) null, false);
        TextView textView = (TextView) inflate.findViewById(R.id.tab);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tvMessageCount);
        textView.setText(title);
        textView.setGravity(17);
        textView.setSingleLine();
        inflate.setBackgroundResource(this.tabBackground);
        inflate.setTag(title);
        setMsgView(textView2, messageCount);
        addTab(position, inflate);
    }

    private void addTab(final int position, View tab) {
        tab.setId(position);
        tab.setFocusable(true);
        tab.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.PagerSlidingTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int id = v.getId();
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                if (id != pagerSlidingTabStrip.clickTabId) {
                    pagerSlidingTabStrip.clickTime = System.currentTimeMillis();
                } else if (pagerSlidingTabStrip.mUseType > 0) {
                    if (System.currentTimeMillis() - PagerSlidingTabStrip.this.clickTime < 200) {
                        EventBus.getDefault().post(new PageTabEvt(position, PagerSlidingTabStrip.this.mUseType));
                        PagerSlidingTabStrip.this.clickTime = 0L;
                        PagerSlidingTabStrip.this.clickTabId = -1;
                    } else {
                        PagerSlidingTabStrip.this.clickTime = System.currentTimeMillis();
                    }
                }
                PagerSlidingTabStrip.this.clickTabId = v.getId();
                PagerSlidingTabStrip.this.pager.setCurrentItem(position);
            }
        });
        int i = this.tabPadding;
        tab.setPadding(i, 0, i, 0);
        this.tabsContainer.addView(tab, position, this.shouldExpand ? this.expandedTabLayoutParams : this.defaultTabLayoutParams);
    }

    private void addTextAndRedTab(final int position, String title, boolean hasNew) {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.sliding_tab_red_point_view, (ViewGroup) null, false);
        TextView textView = (TextView) inflate.findViewById(R.id.tab);
        textView.setText(title);
        textView.setGravity(17);
        textView.setSingleLine();
        inflate.setBackgroundResource(this.tabBackground);
        if (hasNew) {
            inflate.findViewById(R.id.red_point).setVisibility(0);
        }
        addTab(position, inflate);
    }

    private void addTextTab(final int position, String title) {
        TextView textView = new TextView(getContext());
        textView.setText(title);
        textView.setGravity(17);
        textView.setSingleLine();
        textView.setBackgroundResource(this.tabBackground);
        addTab(position, textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToChild(int position, int offset) {
        if (this.tabCount == 0) {
            return;
        }
        int left = this.tabsContainer.getChildAt(position).getLeft() + offset;
        if (position > 0 || offset > 0) {
            left -= this.scrollOffset;
        }
        if (left != this.lastScrollX) {
            this.lastScrollX = left;
            scrollTo(left, 0);
        }
    }

    private void selectTextTab(TextView tab) {
        tab.setTextColor(this.tabTextColorHighlight);
        tab.setTextSize(0, this.tabTextSize);
        tab.setTypeface(null, 1);
    }

    private void setMsgView(TextView tvMsgCount, int messageCount) {
        if (messageCount <= 0) {
            tvMsgCount.setVisibility(8);
        } else if (messageCount <= 99) {
            tvMsgCount.setVisibility(0);
            tvMsgCount.setText(String.valueOf(messageCount));
        } else {
            tvMsgCount.setVisibility(0);
            tvMsgCount.setText("99+");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unSelectTab(View tab, int position) {
        if (tab == null) {
            return;
        }
        tab.setTag(TAG_TAB_BAR_VIEW_INACTIVE);
        int i = this.type;
        if (i == 2) {
            unSelectTextTab((TextView) tab.findViewById(R.id.tab));
        } else if (i == 3) {
            List<PagerSlidingTabBean> list = this.items;
            if (list == null || list.size() < position) {
                return;
            }
            PagerSlidingTabBean pagerSlidingTabBean = this.items.get(position);
            int type = pagerSlidingTabBean.getType();
            if (type == 1) {
                ((ImageView) tab).setImageResource(pagerSlidingTabBean.getImageResId());
            } else if (type == 2 || type == 3) {
                unSelectTextTab((TextView) tab.findViewById(R.id.tab));
            } else {
                unSelectTextTab((TextView) tab);
            }
        } else {
            unSelectTextTab((TextView) tab);
        }
        invalidate();
    }

    private void unSelectTextTab(TextView tab) {
        tab.setTextColor(this.tabTextColor);
        tab.setTextSize(0, this.tabTextSize);
        tab.setTypeface(null, 0);
    }

    private void updateTabStyles() {
        for (int i = 0; i < this.tabCount; i++) {
            View childAt = this.tabsContainer.getChildAt(i);
            if (i == this.currentPosition) {
                selectTab(childAt, i);
            } else {
                unSelectTab(childAt, i);
            }
        }
    }

    public void addOnTabSelectedListener(OnTabSelected listener) {
        this.mListener = listener;
    }

    public void dismissRed(int position) {
        if (this.tabsContainer.getChildCount() > position) {
            View findViewById = this.tabsContainer.getChildAt(position).findViewById(R.id.red_point);
            if (findViewById.getVisibility() == 0) {
                findViewById.setVisibility(8);
            }
        }
    }

    public int getIndicatorColor() {
        return this.indicatorColor;
    }

    public float getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public float getIndicatorStrokeWidth() {
        return this.indicatorStrokeWidth;
    }

    public List<PagerSlidingTabBean> getItems() {
        return this.items;
    }

    public int getScrollOffset() {
        return this.scrollOffset;
    }

    public int getTabPaddingLeftRight() {
        return this.tabPadding;
    }

    public int getTabTextColor() {
        return this.tabTextColor;
    }

    public int getTabTextColorHighlight() {
        return this.tabTextColorHighlight;
    }

    public float getTabTextScale() {
        return this.tabTextScale;
    }

    public float getTabTextSize() {
        return this.tabTextSize;
    }

    public float getTabTextTranslationY() {
        return this.tabTextTranslationY;
    }

    public boolean isShouldExpand() {
        return this.shouldExpand;
    }

    public void notifyDataSetChanged() {
        this.tabsContainer.removeAllViews();
        this.tabCount = this.pager.getAdapter().getCount();
        int i = 0;
        while (i < this.tabCount) {
            int i2 = this.type;
            if (i2 == 2) {
                addTextAndRedTab(i, this.pager.getAdapter().getPageTitle(i).toString(), this.pager.getAdapter().getItemPosition(Integer.valueOf(i)) > 0);
            } else if (i2 == 3) {
                List<PagerSlidingTabBean> list = this.items;
                if (list == null || list.size() != this.tabCount) {
                    throw new NullPointerException("Are you set right items?");
                }
                PagerSlidingTabBean pagerSlidingTabBean = this.items.get(i);
                int type = pagerSlidingTabBean.getType();
                if (type == 1) {
                    addImageTab(i, this.pager.getCurrentItem() == i ? pagerSlidingTabBean.getImageSelectResId() : pagerSlidingTabBean.getImageResId());
                } else if (type == 2) {
                    addTextAndRedTab(i, pagerSlidingTabBean.getText(), pagerSlidingTabBean.getMessageCount() > 0);
                } else if (type != 3) {
                    addTextTab(i, pagerSlidingTabBean.getText());
                } else {
                    addMessageTab(i, pagerSlidingTabBean.getText(), pagerSlidingTabBean.getMessageCount());
                }
            } else {
                addTextTab(i, this.pager.getAdapter().getPageTitle(i).toString());
            }
            i++;
        }
        this.currentPosition = this.pager.getCurrentItem();
        updateTabStyles();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.view.PagerSlidingTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            @SuppressLint({"NewApi"})
            public void onGlobalLayout() {
                PagerSlidingTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.currentPosition = pagerSlidingTabStrip.pager.getCurrentItem();
                PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip2.scrollToChild(pagerSlidingTabStrip2.currentPosition, 0);
            }
        });
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (isInEditMode() || this.tabCount == 0) {
            return;
        }
        int height = getHeight();
        float dip2px = DensityUtil.dip2px(9.0f);
        View childAt = this.tabsContainer.getChildAt(this.currentPosition);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.currentPositionOffset > 0.0f && (i = this.currentPosition) < this.tabCount - 1) {
            View childAt2 = this.tabsContainer.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.currentPositionOffset;
            left = (left2 * f) + ((1.0f - f) * left);
            right = (right2 * f) + ((1.0f - f) * right);
        }
        float f2 = left + ((right - left) / 2.0f);
        float f3 = height - (this.indicatorStrokeWidth / 2.0f);
        this.mPath.reset();
        this.mPath.moveTo(f2 - dip2px, f3);
        this.mPath.lineTo(f2 + dip2px, f3);
        canvas.drawPath(this.mPath, this.indicatorPaint);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.currentPosition = savedState.currentPosition;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.currentPosition;
        return savedState;
    }

    public void selectTab(View tab, int position) {
        if (tab == null) {
            return;
        }
        tab.setTag(TAG_TAB_BAR_VIEW_ACTIVE);
        int i = this.type;
        if (i == 2) {
            selectTextTab((TextView) tab.findViewById(R.id.tab));
        } else if (i == 3) {
            List<PagerSlidingTabBean> list = this.items;
            if (list == null || list.size() < position) {
                return;
            }
            PagerSlidingTabBean pagerSlidingTabBean = this.items.get(position);
            int type = pagerSlidingTabBean.getType();
            if (type == 1) {
                ((ImageView) tab).setImageResource(pagerSlidingTabBean.getImageSelectResId());
            } else if (type == 2 || type == 3) {
                selectTextTab((TextView) tab.findViewById(R.id.tab));
            } else {
                selectTextTab((TextView) tab);
            }
        } else {
            selectTextTab((TextView) tab);
        }
        OnTabSelected onTabSelected = this.mListener;
        if (onTabSelected != null) {
            onTabSelected.onTabSelected(tab, position);
        }
        invalidate();
    }

    public void setIndicatorColor(int indicatorColor) {
        this.indicatorColor = indicatorColor;
        invalidate();
    }

    public void setIndicatorColorResource(int resId) {
        this.indicatorColor = getResources().getColor(resId);
        invalidate();
    }

    public void setIndicatorHeight(float indicatorHeight) {
        this.indicatorHeight = indicatorHeight;
        invalidate();
    }

    public void setIndicatorStrokeWidth(float indicatorStrokeWidth) {
        this.indicatorStrokeWidth = indicatorStrokeWidth;
        invalidate();
    }

    public void setItems(List<PagerSlidingTabBean> items) {
        this.items = items;
    }

    public void setNewMsg(int position, int newMsgCount) {
        TextView textView;
        LinearLayout linearLayout = this.tabsContainer;
        if (linearLayout == null || linearLayout.getChildCount() <= position || (textView = (TextView) this.tabsContainer.getChildAt(position).findViewById(R.id.tvMessageCount)) == null) {
            return;
        }
        setMsgView(textView, newMsgCount);
    }

    public void setScrollOffset(int scrollOffsetPx) {
        this.scrollOffset = scrollOffsetPx;
        invalidate();
    }

    public void setShouldExpand(boolean shouldExpand) {
        this.shouldExpand = shouldExpand;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int paddingPx) {
        this.tabPadding = paddingPx;
        updateTabStyles();
    }

    public void setTabTextColor(int tabTextColor) {
        this.tabTextColor = tabTextColor;
        updateTabStyles();
    }

    public void setTabTextColorHighlight(int tabTextColorHighlight) {
        this.tabTextColorHighlight = tabTextColorHighlight;
        updateTabStyles();
    }

    public void setTabTextScale(float tabTextScale) {
        this.tabTextScale = tabTextScale;
        updateTabStyles();
    }

    public void setTabTextSize(float tabTextSize) {
        this.tabTextSize = tabTextSize;
        updateTabStyles();
    }

    public void setTabTextTranslationY(float tabTextTranslationY) {
        this.tabTextTranslationY = tabTextTranslationY;
        updateTabStyles();
    }

    public void setTextSize(int textSizePx) {
        this.tabTextSize = textSizePx;
        updateTabStyles();
    }

    public void setUseType(int useType) {
        this.mUseType = useType;
    }

    public void setViewPager(ViewPager pager) {
        this.pager = pager;
        if (pager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        pager.addOnPageChangeListener(this.pageListener);
        notifyDataSetChanged();
    }

    public void showRed(int position) {
        if (this.tabsContainer.getChildCount() > position) {
            View findViewById = this.tabsContainer.getChildAt(position).findViewById(R.id.red_point);
            if (findViewById.getVisibility() == 8) {
                findViewById.setVisibility(0);
            }
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.pageListener = new PageListener();
        this.type = 1;
        this.currentPosition = 0;
        this.currentPositionOffset = 0.0f;
        this.indicatorColor = -15348347;
        this.shouldExpand = false;
        this.scrollOffset = 52;
        this.tabPadding = 3;
        this.indicatorHeight = 7.0f;
        this.indicatorStrokeWidth = 1.0f;
        this.tabTextSize = 18.0f;
        this.tabTextScale = 0.86f;
        this.tabTextTranslationY = 1.0f;
        this.tabTextColor = -12237499;
        this.tabTextColorHighlight = -15348347;
        this.tabBackground = android.R.color.transparent;
        this.clickTabId = -1;
        this.lastScrollX = 0;
        this.mUseType = 0;
        this.mPath = new Path();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.tabsContainer = linearLayout;
        linearLayout.setOrientation(0);
        this.tabsContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.tabsContainer);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.scrollOffset = (int) TypedValue.applyDimension(1, this.scrollOffset, displayMetrics);
        this.indicatorHeight = TypedValue.applyDimension(1, this.indicatorHeight, displayMetrics);
        this.indicatorStrokeWidth = TypedValue.applyDimension(1, this.indicatorStrokeWidth, displayMetrics);
        this.tabPadding = (int) TypedValue.applyDimension(1, this.tabPadding, displayMetrics);
        this.tabTextSize = TypedValue.applyDimension(2, this.tabTextSize, displayMetrics);
        this.tabTextTranslationY = TypedValue.applyDimension(2, this.tabTextTranslationY, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PagerSlidingTabStrip);
        this.indicatorColor = obtainStyledAttributes.getColor(R.styleable.PagerSlidingTabStrip_indicatorColors, this.indicatorColor);
        this.indicatorHeight = obtainStyledAttributes.getDimension(R.styleable.PagerSlidingTabStrip_indicatorHeights, this.indicatorHeight);
        this.indicatorStrokeWidth = obtainStyledAttributes.getDimension(R.styleable.PagerSlidingTabStrip_indicatorStrokeWidth, this.indicatorStrokeWidth);
        this.tabPadding = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PagerSlidingTabStrip_tabPaddingLeftRight, this.tabPadding);
        this.shouldExpand = obtainStyledAttributes.getBoolean(R.styleable.PagerSlidingTabStrip_shouldExpand, this.shouldExpand);
        this.scrollOffset = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PagerSlidingTabStrip_scrollOffset, this.scrollOffset);
        this.tabTextSize = obtainStyledAttributes.getDimension(R.styleable.PagerSlidingTabStrip_tabTextSize, this.tabTextSize);
        this.tabTextColor = obtainStyledAttributes.getColor(R.styleable.PagerSlidingTabStrip_tabTextColor, this.tabTextColor);
        this.tabTextColorHighlight = obtainStyledAttributes.getColor(R.styleable.PagerSlidingTabStrip_tabTextColorHighlight, this.tabTextColorHighlight);
        this.type = obtainStyledAttributes.getInt(R.styleable.PagerSlidingTabStrip_type, 1);
        this.tabTextScale = obtainStyledAttributes.getFloat(R.styleable.PagerSlidingTabStrip_tabTextScale, this.tabTextScale);
        this.tabTextTranslationY = obtainStyledAttributes.getDimension(R.styleable.PagerSlidingTabStrip_tabTextTranslationY, this.tabTextTranslationY);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.indicatorPaint = paint;
        paint.setAntiAlias(true);
        this.indicatorPaint.setColor(this.indicatorColor);
        this.indicatorPaint.setStyle(Paint.Style.STROKE);
        this.indicatorPaint.setStrokeCap(Paint.Cap.ROUND);
        this.indicatorPaint.setStrokeWidth(this.indicatorStrokeWidth);
        this.defaultTabLayoutParams = new LinearLayout.LayoutParams(-2, -1);
        this.expandedTabLayoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme() != null) {
            context.getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
        }
        this.tabBackground = typedValue.resourceId;
    }

    public void setViewPager(ViewPager pager, int currentPosition) {
        this.pager = pager;
        if (pager.getAdapter() != null) {
            this.lastPosition = currentPosition;
            pager.addOnPageChangeListener(this.pageListener);
            notifyDataSetChanged();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }
}
