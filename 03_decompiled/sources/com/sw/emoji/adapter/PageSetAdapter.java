package com.sw.emoji.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.sw.emoji.EmoticonPageView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PageSetAdapter extends PagerAdapter {
    private List<EmoticonPageView> mItems;

    public PageSetAdapter(List<EmoticonPageView> items) {
        this.mItems = items;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<EmoticonPageView> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        EmoticonPageView emoticonPageView = this.mItems.get(position);
        if (emoticonPageView == null) {
            return null;
        }
        emoticonPageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        container.addView(emoticonPageView);
        return emoticonPageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }
}
