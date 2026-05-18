package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.ImageEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ImageGridAdapter extends BaseAdapter {
    private static final int TYPE_CAMERA = 0;
    private static final int TYPE_NORMAL = 1;
    private Context mContext;
    final int mGridWidth;
    private LayoutInflater mInflater;
    private boolean showCamera;
    private boolean showSelectIndicator = true;
    private List<ImageEntity> mImages = new ArrayList();
    private List<ImageEntity> mSelectedImages = new ArrayList();

    public class ViewHolder {
        ImageView image;
        ImageView indicator;
        View mask;

        public ViewHolder(View view) {
            this.image = (ImageView) view.findViewById(R.id.image);
            this.indicator = (ImageView) view.findViewById(R.id.checkmark);
            this.mask = view.findViewById(R.id.mask);
            view.setTag(this);
        }

        public void bindData(final ImageEntity data) {
            if (data == null) {
                return;
            }
            if (ImageGridAdapter.this.showSelectIndicator) {
                this.indicator.setVisibility(0);
                if (ImageGridAdapter.this.mSelectedImages.contains(data)) {
                    this.indicator.setImageResource(R.drawable.ic_check_circle_);
                    this.mask.setVisibility(0);
                } else {
                    this.indicator.setImageResource(R.drawable.ic_check_circle);
                    this.mask.setVisibility(8);
                }
            } else {
                this.indicator.setVisibility(8);
            }
            if (TextUtils.isEmpty(data.path)) {
                this.image.setImageResource(R.drawable.image_error_ic);
            } else {
                Glide.with(ImageGridAdapter.this.mContext).asBitmap().load(data.path).dontAnimate().placeholder(R.drawable.image_error_ic).centerCrop().into(this.image);
            }
        }
    }

    public ImageGridAdapter(Context context, boolean showCamera, int column) {
        this.showCamera = true;
        this.mContext = context;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.showCamera = showCamera;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        this.mGridWidth = point.x / column;
    }

    private ImageEntity getImageByPath(String path) {
        List<ImageEntity> list = this.mImages;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (ImageEntity imageEntity : this.mImages) {
            if (imageEntity.path.equalsIgnoreCase(path)) {
                return imageEntity;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.showCamera ? this.mImages.size() + 1 : this.mImages.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return (this.showCamera && position == 0) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (isShowCamera() && i == 0) {
            return this.mInflater.inflate(R.layout.list_item_camera, viewGroup, false);
        }
        if (view == null) {
            view = this.mInflater.inflate(R.layout.list_item_image, viewGroup, false);
            viewHolder = new ViewHolder(view);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (viewHolder != null) {
            viewHolder.bindData(getItem(i));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public boolean isShowCamera() {
        return this.showCamera;
    }

    public void select(ImageEntity image) {
        if (this.mSelectedImages.contains(image)) {
            this.mSelectedImages.remove(image);
        } else {
            this.mSelectedImages.add(image);
        }
        notifyDataSetChanged();
    }

    public void setData(List<ImageEntity> images) {
        this.mSelectedImages.clear();
        if (images == null || images.size() <= 0) {
            this.mImages.clear();
        } else {
            this.mImages = images;
        }
        notifyDataSetChanged();
    }

    public void setDefaultSelected(ArrayList<String> resultList) {
        Iterator<String> it = resultList.iterator();
        while (it.hasNext()) {
            ImageEntity imageByPath = getImageByPath(it.next());
            if (imageByPath != null) {
                this.mSelectedImages.add(imageByPath);
            }
        }
        if (this.mSelectedImages.size() > 0) {
            notifyDataSetChanged();
        }
    }

    public void setShowCamera(boolean b) {
        if (this.showCamera == b) {
            return;
        }
        this.showCamera = b;
        notifyDataSetChanged();
    }

    public void showSelectIndicator(boolean b) {
        this.showSelectIndicator = b;
    }

    @Override // android.widget.Adapter
    public ImageEntity getItem(int i) {
        if (!this.showCamera) {
            return this.mImages.get(i);
        }
        if (i == 0) {
            return null;
        }
        return this.mImages.get(i - 1);
    }
}
