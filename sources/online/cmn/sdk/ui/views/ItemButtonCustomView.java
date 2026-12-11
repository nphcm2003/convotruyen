package online.cmn.sdk.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.databinding.ItemButtonLinkToWebViewBinding;

/* JADX INFO: compiled from: ItemButtonCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0003J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010\u0015\u001a\u00020\u0012J&\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\u0012R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lonline/cmn/sdk/ui/views/ItemButtonCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iconUnChecked", "Landroid/graphics/drawable/Drawable;", "iconChecked", "binding", "Lonline/cmn/sdk/databinding/ItemButtonLinkToWebViewBinding;", "initView", "", "setIcon", "icon", "refreshIcon", "setImageMargin", ViewHierarchyConstants.DIMENSION_LEFT_KEY, ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "setDataIconChecked", "setTitle", "title", "", "setDataIconUnChecked", "handle", "Landroid/os/Handler;", "setButtonChecked", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItemButtonCustomView extends LinearLayout {
    private ItemButtonLinkToWebViewBinding binding;
    private final Handler handle;
    private Drawable iconChecked;
    private Drawable iconUnChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemButtonCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handle = new Handler();
        initView(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemButtonCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handle = new Handler();
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemButtonCustomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handle = new Handler();
        initView(context, attributeSet);
    }

    private final void initView(Context context, AttributeSet attrs) {
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBindingInflate = ItemButtonLinkToWebViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(itemButtonLinkToWebViewBindingInflate, "inflate(...)");
        this.binding = itemButtonLinkToWebViewBindingInflate;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ItemButtonLinkToWebView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemButtonLinkToWebView_ibltwv_marginLeft, 0);
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemButtonLinkToWebView_ibltwv_marginRight, 0);
            int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemButtonLinkToWebView_ibltwv_marginTop, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ItemButtonLinkToWebView_ibltwv_marginBottom, 0);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.ItemButtonLinkToWebView_ibltwv_title);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ItemButtonLinkToWebView_ibltwv_icon);
            if (string != null) {
                ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = this.binding;
                if (itemButtonLinkToWebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    itemButtonLinkToWebViewBinding = null;
                }
                itemButtonLinkToWebViewBinding.tvTitle.setText(string);
            }
            setIcon(drawable);
            setImageMargin(i, i3, i2, i4);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void setIcon(Drawable icon) {
        if (icon != null) {
            ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = this.binding;
            if (itemButtonLinkToWebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itemButtonLinkToWebViewBinding = null;
            }
            itemButtonLinkToWebViewBinding.imgButton.setImageDrawable(icon);
        }
    }

    public final void refreshIcon() {
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = this.binding;
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding2 = null;
        if (itemButtonLinkToWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemButtonLinkToWebViewBinding = null;
        }
        itemButtonLinkToWebViewBinding.imgButton.setImageDrawable(this.iconUnChecked);
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding3 = this.binding;
        if (itemButtonLinkToWebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemButtonLinkToWebViewBinding3 = null;
        }
        itemButtonLinkToWebViewBinding3.backgroundImageButton.setBackgroundResource(R.drawable.bg_button_uncheck);
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding4 = this.binding;
        if (itemButtonLinkToWebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itemButtonLinkToWebViewBinding2 = itemButtonLinkToWebViewBinding4;
        }
        itemButtonLinkToWebViewBinding2.tvTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.colorWhite));
    }

    public final void setImageMargin(int left, int top, int right, int bottom) {
        float f = getContext().getResources().getDisplayMetrics().density;
        int i = (int) ((left * f) + 0.5f);
        int i2 = (int) ((top * f) + 0.5f);
        int i3 = (int) ((right * f) + 0.5f);
        int i4 = (int) ((bottom * f) + 0.5f);
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = this.binding;
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding2 = null;
        if (itemButtonLinkToWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemButtonLinkToWebViewBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = itemButtonLinkToWebViewBinding.backgroundImageButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i, i2, i3, i4);
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding3 = this.binding;
        if (itemButtonLinkToWebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itemButtonLinkToWebViewBinding2 = itemButtonLinkToWebViewBinding3;
        }
        itemButtonLinkToWebViewBinding2.backgroundImageButton.setLayoutParams(marginLayoutParams);
    }

    public final void setDataIconChecked(Drawable iconChecked) {
        Intrinsics.checkNotNullParameter(iconChecked, "iconChecked");
        this.iconChecked = iconChecked;
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = this.binding;
        if (itemButtonLinkToWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemButtonLinkToWebViewBinding = null;
        }
        itemButtonLinkToWebViewBinding.tvTitle.setText(title);
    }

    public final void setDataIconUnChecked(Drawable iconUnChecked) {
        Intrinsics.checkNotNullParameter(iconUnChecked, "iconUnChecked");
        this.iconUnChecked = iconUnChecked;
    }

    public final void setButtonChecked() {
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = null;
        if (this.iconChecked != null) {
            ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding2 = this.binding;
            if (itemButtonLinkToWebViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itemButtonLinkToWebViewBinding2 = null;
            }
            itemButtonLinkToWebViewBinding2.backgroundImageButton.setBackgroundResource(R.drawable.bg_button);
            this.handle.postDelayed(new Runnable() { // from class: online.cmn.sdk.ui.views.ItemButtonCustomView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ItemButtonCustomView.setButtonChecked$lambda$0$0(this.f$0);
                }
            }, 100L);
            ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding3 = this.binding;
            if (itemButtonLinkToWebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itemButtonLinkToWebViewBinding3 = null;
            }
            itemButtonLinkToWebViewBinding3.imgButton.setImageDrawable(this.iconChecked);
        }
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding4 = this.binding;
        if (itemButtonLinkToWebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itemButtonLinkToWebViewBinding = itemButtonLinkToWebViewBinding4;
        }
        itemButtonLinkToWebViewBinding.tvTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.colorWhite));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setButtonChecked$lambda$0$0(ItemButtonCustomView itemButtonCustomView) {
        ItemButtonLinkToWebViewBinding itemButtonLinkToWebViewBinding = itemButtonCustomView.binding;
        if (itemButtonLinkToWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itemButtonLinkToWebViewBinding = null;
        }
        itemButtonLinkToWebViewBinding.backgroundImageButton.setBackgroundResource(R.drawable.bg_button_uncheck);
    }
}
