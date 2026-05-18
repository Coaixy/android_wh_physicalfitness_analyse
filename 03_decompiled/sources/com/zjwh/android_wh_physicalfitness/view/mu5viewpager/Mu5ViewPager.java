package com.zjwh.android_wh_physicalfitness.view.mu5viewpager;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Mu5ViewPager extends ViewPager {
    private String TAG;
    private float defaultHeight;
    protected int fixedSpeed;
    protected Mu5Interface mu5Interface;
    protected Mu5PagerAdapter mu5PagerAdapter;
    protected ViewPager.OnPageChangeListener onPageChangeListener;
    protected int[] sourceHeights;
    protected ViewPager.OnPageChangeListener userCustomPageChangeListener;

    public Mu5ViewPager(Context context) {
        super(context);
        this.TAG = getClass().getSimpleName();
        this.onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.view.mu5viewpager.Mu5ViewPager.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(state);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                Mu5ViewPager mu5ViewPager = Mu5ViewPager.this;
                if (position == mu5ViewPager.sourceHeights.length - 1 || mu5ViewPager.defaultHeight == 0.0f) {
                    return;
                }
                Mu5ViewPager mu5ViewPager2 = Mu5ViewPager.this;
                int i = mu5ViewPager2.sourceHeights[position];
                float f = (i == 0 ? mu5ViewPager2.defaultHeight : i) * (1.0f - positionOffset);
                Mu5ViewPager mu5ViewPager3 = Mu5ViewPager.this;
                int i2 = mu5ViewPager3.sourceHeights[position + 1];
                int i3 = (int) (f + ((i2 == 0 ? mu5ViewPager3.defaultHeight : i2) * positionOffset));
                ViewGroup.LayoutParams layoutParams = Mu5ViewPager.this.getLayoutParams();
                layoutParams.height = i3;
                Mu5ViewPager.this.setLayoutParams(layoutParams);
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(position);
                }
                Mu5Interface mu5Interface = Mu5ViewPager.this.mu5Interface;
                if (mu5Interface != null) {
                    mu5Interface.onIndexChange(position);
                }
            }
        };
        init();
    }

    private void init() {
        int i = this.fixedSpeed;
        if (i > 0) {
            setScrollerSpeed(i);
        }
        addOnPageChangeListener(this.onPageChangeListener);
    }

    private void setSourceHeights(int height, int position) {
        if (height < 0) {
            throw new RuntimeException("error:i got a wrong height:" + height);
        }
        int[] iArr = this.sourceHeights;
        if (iArr == null || iArr.length == 0 || iArr.length <= position) {
            throw new RuntimeException("error:i don't have so much more index");
        }
        iArr[position] = height;
        if (position == 0 && this.defaultHeight == 0.0f) {
            this.defaultHeight = height;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = height;
            setLayoutParams(layoutParams);
        }
    }

    public void bindSource(Bitmap loadedImage, int position, ImageView imageView) {
        if (loadedImage != null) {
            float height = loadedImage.getHeight() / loadedImage.getWidth();
            Utils utils = Utils.INSTANCE;
            int displayWidth = (int) (utils.getDisplayWidth(getContext()) * height);
            if (height > 1.7777778f) {
                displayWidth = utils.dip2px(getContext(), 300.0f);
            }
            setSourceHeights(displayWidth, position);
            imageView.setImageBitmap(loadedImage);
        }
    }

    public void setData(List<String> urls, Mu5Interface mu5Interface) {
        if (urls == null || urls.size() == 0) {
            throw new RuntimeException("error:don't give a empty source to me!");
        }
        this.mu5Interface = mu5Interface;
        this.sourceHeights = new int[urls.size()];
        Mu5PagerAdapter mu5PagerAdapter = new Mu5PagerAdapter(getContext(), urls, mu5Interface);
        this.mu5PagerAdapter = mu5PagerAdapter;
        setAdapter(mu5PagerAdapter);
    }

    public void setMu5Interface(Mu5Interface mu5Interface) {
        this.mu5Interface = mu5Interface;
        Mu5PagerAdapter mu5PagerAdapter = this.mu5PagerAdapter;
        if (mu5PagerAdapter != null) {
            mu5PagerAdapter.setMu5Interface(mu5Interface);
        }
    }

    public void setNewData(List<String> urls) {
        if (urls == null || urls.size() == 0) {
            throw new RuntimeException("error:don't give a empty source to me!");
        }
        this.sourceHeights = new int[urls.size()];
        Mu5PagerAdapter mu5PagerAdapter = this.mu5PagerAdapter;
        if (mu5PagerAdapter != null) {
            mu5PagerAdapter.setUrls(urls);
            this.mu5PagerAdapter.notifyDataSetChanged();
        }
    }

    public void setScrollerSpeed(int speed) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new FixedSpeedScroller(getContext(), null, speed));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setUserCustomPageChangeListener(ViewPager.OnPageChangeListener userCustomPageChangeListener) {
        this.userCustomPageChangeListener = userCustomPageChangeListener;
    }

    public Mu5ViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.TAG = getClass().getSimpleName();
        this.onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.view.mu5viewpager.Mu5ViewPager.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(state);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                Mu5ViewPager mu5ViewPager = Mu5ViewPager.this;
                if (position == mu5ViewPager.sourceHeights.length - 1 || mu5ViewPager.defaultHeight == 0.0f) {
                    return;
                }
                Mu5ViewPager mu5ViewPager2 = Mu5ViewPager.this;
                int i = mu5ViewPager2.sourceHeights[position];
                float f = (i == 0 ? mu5ViewPager2.defaultHeight : i) * (1.0f - positionOffset);
                Mu5ViewPager mu5ViewPager3 = Mu5ViewPager.this;
                int i2 = mu5ViewPager3.sourceHeights[position + 1];
                int i3 = (int) (f + ((i2 == 0 ? mu5ViewPager3.defaultHeight : i2) * positionOffset));
                ViewGroup.LayoutParams layoutParams = Mu5ViewPager.this.getLayoutParams();
                layoutParams.height = i3;
                Mu5ViewPager.this.setLayoutParams(layoutParams);
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                ViewPager.OnPageChangeListener onPageChangeListener = Mu5ViewPager.this.userCustomPageChangeListener;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(position);
                }
                Mu5Interface mu5Interface = Mu5ViewPager.this.mu5Interface;
                if (mu5Interface != null) {
                    mu5Interface.onIndexChange(position);
                }
            }
        };
        init();
    }

    public void setData(String[] urls, Mu5Interface mu5Interface) {
        setData(Arrays.asList(urls), mu5Interface);
    }
}
