package online.cmn.sdk.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.databinding.ItemTabBarCustomViewBinding;

/* JADX INFO: compiled from: ItemTabBarCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0003J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010\u0015\u001a\u00020\u0012J\u001e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lonline/cmn/sdk/ui/views/ItemTabBarCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iconUnChecked", "Landroid/graphics/drawable/Drawable;", "iconChecked", "binding", "Lonline/cmn/sdk/databinding/ItemTabBarCustomViewBinding;", "initView", "", "setIcon", "icon", "refreshIcon", "setSizeImageTabBar", "heightDp", "widthDp", "setDataIconChecked", "setTitle", "title", "", "setDataIconUnChecked", "setTabChecked", "viewPagerParent", "Landroidx/viewpager/widget/ViewPager;", "indexViewPager", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItemTabBarCustomView extends LinearLayout {
    private ItemTabBarCustomViewBinding binding;
    private Drawable iconChecked;
    private Drawable iconUnChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemTabBarCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemTabBarCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemTabBarCustomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    private final void initView(Context context, AttributeSet attrs) {
        ItemTabBarCustomViewBinding itemTabBarCustomViewBindingInflate = ItemTabBarCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(itemTabBarCustomViewBindingInflate, "inflate(...)");
        this.binding = itemTabBarCustomViewBindingInflate;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ItemTabBarCustomView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemTabBarCustomView_itbcv_imgHeight, 0);
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemTabBarCustomView_itbcv_imgWidth, 0);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.ItemTabBarCustomView_itbcv_title);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ItemTabBarCustomView_itbcv_icon);
            if (string != null) {
                ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
                if (itemTabBarCustomViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    itemTabBarCustomViewBinding = null;
                }
                itemTabBarCustomViewBinding.tvTitle.setText(string);
            }
            setIcon(drawable);
            setSizeImageTabBar(context, i, i2);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void setIcon(Drawable icon) {
        if (icon != null) {
            ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
            if (itemTabBarCustomViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itemTabBarCustomViewBinding = null;
            }
            itemTabBarCustomViewBinding.imgTabBar.setImageDrawable(icon);
        }
    }

    public final void refreshIcon() {
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding2 = null;
        if (itemTabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemTabBarCustomViewBinding = null;
        }
        itemTabBarCustomViewBinding.imgTabBar.setImageDrawable(this.iconUnChecked);
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding3 = this.binding;
        if (itemTabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemTabBarCustomViewBinding3 = null;
        }
        itemTabBarCustomViewBinding3.backgroundImageTabBar.setBackgroundResource(R.color.transparent);
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding4 = this.binding;
        if (itemTabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itemTabBarCustomViewBinding2 = itemTabBarCustomViewBinding4;
        }
        itemTabBarCustomViewBinding2.tvTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.colorWhite));
    }

    public final void setSizeImageTabBar(Context context, int heightDp, int widthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iApplyDimension = (int) TypedValue.applyDimension(1, heightDp, context.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, widthDp, context.getResources().getDisplayMetrics());
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding2 = null;
        if (itemTabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemTabBarCustomViewBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = itemTabBarCustomViewBinding.imgTabBar.getLayoutParams();
        layoutParams.height = iApplyDimension;
        layoutParams.width = iApplyDimension2;
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding3 = this.binding;
        if (itemTabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itemTabBarCustomViewBinding2 = itemTabBarCustomViewBinding3;
        }
        itemTabBarCustomViewBinding2.imgTabBar.setLayoutParams(layoutParams);
    }

    public final void setDataIconChecked(Drawable iconChecked) {
        Intrinsics.checkNotNullParameter(iconChecked, "iconChecked");
        this.iconChecked = iconChecked;
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
        if (itemTabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemTabBarCustomViewBinding = null;
        }
        itemTabBarCustomViewBinding.tvTitle.setText(title);
    }

    public final void setDataIconUnChecked(Drawable iconUnChecked) {
        Intrinsics.checkNotNullParameter(iconUnChecked, "iconUnChecked");
        this.iconUnChecked = iconUnChecked;
    }

    public final void setTabChecked(ViewPager viewPagerParent, int indexViewPager) {
        Intrinsics.checkNotNullParameter(viewPagerParent, "viewPagerParent");
        if (this.iconChecked != null) {
            ItemTabBarCustomViewBinding itemTabBarCustomViewBinding = this.binding;
            ItemTabBarCustomViewBinding itemTabBarCustomViewBinding2 = null;
            if (itemTabBarCustomViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itemTabBarCustomViewBinding = null;
            }
            itemTabBarCustomViewBinding.backgroundImageTabBar.setBackgroundResource(R.drawable.backgroud_tab_selected);
            ItemTabBarCustomViewBinding itemTabBarCustomViewBinding3 = this.binding;
            if (itemTabBarCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                itemTabBarCustomViewBinding2 = itemTabBarCustomViewBinding3;
            }
            itemTabBarCustomViewBinding2.imgTabBar.setImageDrawable(this.iconChecked);
        }
        PagerAdapter adapter = viewPagerParent.getAdapter();
        if (adapter == null || adapter.getCount() < indexViewPager + 1) {
            return;
        }
        viewPagerParent.setCurrentItem(indexViewPager, false);
    }
}
