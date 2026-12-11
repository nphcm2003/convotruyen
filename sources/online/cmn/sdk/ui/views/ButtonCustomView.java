package online.cmn.sdk.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.viewpager.widget.ViewPager;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.DataEventButtonModel;
import online.cmn.sdk.databinding.ButtonCustomViewBinding;
import online.cmn.sdk.utils.AppFuncSDKKt;

/* JADX INFO: compiled from: ButtonCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002%&B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\nJ\b\u0010\u0019\u001a\u00020\u0015H\u0002J8\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001cJ\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#J8\u0010$\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001cR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lonline/cmn/sdk/ui/views/ButtonCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/ButtonCustomView$EventClickButton;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "binding", "Lonline/cmn/sdk/databinding/ButtonCustomViewBinding;", InAppPurchaseConstants.METHOD_SET_LISTENER, "", "initView", "setButtonChecked", "position", "refreshIcon", "setIconCheckedList", "iconButtonOne", "Landroid/graphics/drawable/Drawable;", "iconButtonTwo", "iconButtonThree", "iconButtonFour", "iconButtonFive", "setCustomButton", "data", "Lonline/cmn/sdk/data/model/DataEventButtonModel;", "setIconUnCheckedList", "ButtonGravity", "EventClickButton", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ButtonCustomView extends LinearLayout {
    private ButtonCustomViewBinding binding;
    private EventClickButton listener;
    private ViewPager viewPager;

    /* JADX INFO: compiled from: ButtonCustomView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/ui/views/ButtonCustomView$ButtonGravity;", "", "<init>", "(Ljava/lang/String;I)V", "START", "CENTER_HORIZONTAL", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum ButtonGravity {
        START,
        CENTER_HORIZONTAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ButtonGravity> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ButtonCustomView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/ButtonCustomView$EventClickButton;", "", "onClickButtonOne", "", "link", "", "setBrowser", "onClickButtonTwo", "onClickButtonThree", "onClickButtonFour", "onClickButtonFive", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventClickButton {
        void onClickButtonFive(String link, String setBrowser);

        void onClickButtonFour(String link, String setBrowser);

        void onClickButtonOne(String link, String setBrowser);

        void onClickButtonThree(String link, String setBrowser);

        void onClickButtonTwo(String link, String setBrowser);
    }

    public final void setListener(EventClickButton listener) {
        this.listener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonCustomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonCustomView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    private final void initView(Context context, AttributeSet attrs) {
        ButtonCustomViewBinding buttonCustomViewBindingInflate = ButtonCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(buttonCustomViewBindingInflate, "inflate(...)");
        this.binding = buttonCustomViewBindingInflate;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ButtonLinkToWebView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            ButtonGravity buttonGravity = ButtonGravity.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.ButtonLinkToWebView_bltwv_buttonGravity, 0)];
            if (buttonGravity != null) {
                ButtonCustomViewBinding buttonCustomViewBinding = null;
                if (Intrinsics.areEqual(buttonGravity.name(), "START")) {
                    ButtonCustomViewBinding buttonCustomViewBinding2 = this.binding;
                    if (buttonCustomViewBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        buttonCustomViewBinding = buttonCustomViewBinding2;
                    }
                    buttonCustomViewBinding.lnButton.setGravity(GravityCompat.START);
                } else if (Intrinsics.areEqual(buttonGravity.name(), "CENTER_HORIZONTAL")) {
                    ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
                    if (buttonCustomViewBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        buttonCustomViewBinding = buttonCustomViewBinding3;
                    }
                    buttonCustomViewBinding.lnButton.setGravity(1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setIconCheckedList(ContextCompat.getDrawable(context, R.drawable.ic_home_white), ContextCompat.getDrawable(context, R.drawable.ic_fb_white), ContextCompat.getDrawable(context, R.drawable.ic_group_white), ContextCompat.getDrawable(context, R.drawable.ic_chat_white), ContextCompat.getDrawable(context, R.drawable.ic_cskh_white));
        setIconUnCheckedList(ContextCompat.getDrawable(context, R.drawable.ic_home_white), ContextCompat.getDrawable(context, R.drawable.ic_fb_white), ContextCompat.getDrawable(context, R.drawable.ic_group_white), ContextCompat.getDrawable(context, R.drawable.ic_chat_white), ContextCompat.getDrawable(context, R.drawable.ic_cskh_white));
    }

    public final void setButtonChecked(int position) {
        ButtonCustomViewBinding buttonCustomViewBinding = null;
        if (position == 1) {
            refreshIcon();
            ButtonCustomViewBinding buttonCustomViewBinding2 = this.binding;
            if (buttonCustomViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                buttonCustomViewBinding = buttonCustomViewBinding2;
            }
            buttonCustomViewBinding.btnOne.setButtonChecked();
            return;
        }
        if (position == 2) {
            refreshIcon();
            ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
            if (buttonCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                buttonCustomViewBinding = buttonCustomViewBinding3;
            }
            buttonCustomViewBinding.btnTwo.setButtonChecked();
            return;
        }
        if (position == 3) {
            refreshIcon();
            ButtonCustomViewBinding buttonCustomViewBinding4 = this.binding;
            if (buttonCustomViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                buttonCustomViewBinding = buttonCustomViewBinding4;
            }
            buttonCustomViewBinding.btnThree.setButtonChecked();
            return;
        }
        if (position == 4) {
            refreshIcon();
            ButtonCustomViewBinding buttonCustomViewBinding5 = this.binding;
            if (buttonCustomViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                buttonCustomViewBinding = buttonCustomViewBinding5;
            }
            buttonCustomViewBinding.btnFour.setButtonChecked();
            return;
        }
        if (position != 5) {
            return;
        }
        refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding6 = this.binding;
        if (buttonCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            buttonCustomViewBinding = buttonCustomViewBinding6;
        }
        buttonCustomViewBinding.btnFive.setButtonChecked();
    }

    private final void refreshIcon() {
        ButtonCustomViewBinding buttonCustomViewBinding = this.binding;
        ButtonCustomViewBinding buttonCustomViewBinding2 = null;
        if (buttonCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding = null;
        }
        buttonCustomViewBinding.btnOne.refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
        if (buttonCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding3 = null;
        }
        buttonCustomViewBinding3.btnTwo.refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding4 = this.binding;
        if (buttonCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding4 = null;
        }
        buttonCustomViewBinding4.btnThree.refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding5 = this.binding;
        if (buttonCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding5 = null;
        }
        buttonCustomViewBinding5.btnFour.refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding6 = this.binding;
        if (buttonCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            buttonCustomViewBinding2 = buttonCustomViewBinding6;
        }
        buttonCustomViewBinding2.btnFive.refreshIcon();
    }

    public final void setIconCheckedList(Drawable iconButtonOne, Drawable iconButtonTwo, Drawable iconButtonThree, Drawable iconButtonFour, Drawable iconButtonFive) {
        ButtonCustomViewBinding buttonCustomViewBinding = this.binding;
        ButtonCustomViewBinding buttonCustomViewBinding2 = null;
        if (buttonCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding = null;
        }
        ItemButtonCustomView itemButtonCustomView = buttonCustomViewBinding.btnOne;
        Intrinsics.checkNotNull(iconButtonOne);
        itemButtonCustomView.setDataIconChecked(iconButtonOne);
        ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
        if (buttonCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding3 = null;
        }
        ItemButtonCustomView itemButtonCustomView2 = buttonCustomViewBinding3.btnTwo;
        Intrinsics.checkNotNull(iconButtonTwo);
        itemButtonCustomView2.setDataIconChecked(iconButtonTwo);
        ButtonCustomViewBinding buttonCustomViewBinding4 = this.binding;
        if (buttonCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding4 = null;
        }
        ItemButtonCustomView itemButtonCustomView3 = buttonCustomViewBinding4.btnThree;
        Intrinsics.checkNotNull(iconButtonThree);
        itemButtonCustomView3.setDataIconChecked(iconButtonThree);
        ButtonCustomViewBinding buttonCustomViewBinding5 = this.binding;
        if (buttonCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding5 = null;
        }
        ItemButtonCustomView itemButtonCustomView4 = buttonCustomViewBinding5.btnFour;
        Intrinsics.checkNotNull(iconButtonFour);
        itemButtonCustomView4.setDataIconChecked(iconButtonFour);
        ButtonCustomViewBinding buttonCustomViewBinding6 = this.binding;
        if (buttonCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            buttonCustomViewBinding2 = buttonCustomViewBinding6;
        }
        ItemButtonCustomView itemButtonCustomView5 = buttonCustomViewBinding2.btnFive;
        Intrinsics.checkNotNull(iconButtonFive);
        itemButtonCustomView5.setDataIconChecked(iconButtonFive);
    }

    public final void setCustomButton(final DataEventButtonModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ButtonCustomViewBinding buttonCustomViewBinding = this.binding;
        ButtonCustomViewBinding buttonCustomViewBinding2 = null;
        if (buttonCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding = null;
        }
        buttonCustomViewBinding.btnOne.setTitle(AppFuncSDKKt.checkNull(data.getTrangchu().getText()));
        ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
        if (buttonCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding3 = null;
        }
        buttonCustomViewBinding3.btnTwo.setTitle(AppFuncSDKKt.checkNull(data.getFanpage().getText()));
        ButtonCustomViewBinding buttonCustomViewBinding4 = this.binding;
        if (buttonCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding4 = null;
        }
        buttonCustomViewBinding4.btnThree.setTitle(AppFuncSDKKt.checkNull(data.getGroup().getText()));
        ButtonCustomViewBinding buttonCustomViewBinding5 = this.binding;
        if (buttonCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding5 = null;
        }
        buttonCustomViewBinding5.btnFour.setTitle(AppFuncSDKKt.checkNull(data.getChat_admin().getText()));
        ButtonCustomViewBinding buttonCustomViewBinding6 = this.binding;
        if (buttonCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding6 = null;
        }
        buttonCustomViewBinding6.btnFive.setTitle(AppFuncSDKKt.checkNull(data.getContact().getText()));
        ButtonCustomViewBinding buttonCustomViewBinding7 = this.binding;
        if (buttonCustomViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding7 = null;
        }
        buttonCustomViewBinding7.btnOne.setVisibility((data.getTrangchu().getText().length() == 0 || Intrinsics.areEqual(data.getTrangchu().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        ButtonCustomViewBinding buttonCustomViewBinding8 = this.binding;
        if (buttonCustomViewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding8 = null;
        }
        buttonCustomViewBinding8.btnTwo.setVisibility((data.getFanpage().getText().length() == 0 || Intrinsics.areEqual(data.getFanpage().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        ButtonCustomViewBinding buttonCustomViewBinding9 = this.binding;
        if (buttonCustomViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding9 = null;
        }
        buttonCustomViewBinding9.btnThree.setVisibility((data.getGroup().getText().length() == 0 || Intrinsics.areEqual(data.getGroup().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        ButtonCustomViewBinding buttonCustomViewBinding10 = this.binding;
        if (buttonCustomViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding10 = null;
        }
        buttonCustomViewBinding10.btnFour.setVisibility((data.getChat_admin().getText().length() == 0 || Intrinsics.areEqual(data.getChat_admin().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        ButtonCustomViewBinding buttonCustomViewBinding11 = this.binding;
        if (buttonCustomViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding11 = null;
        }
        buttonCustomViewBinding11.btnFive.setVisibility((data.getContact().getText().length() == 0 || Intrinsics.areEqual(data.getContact().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        refreshIcon();
        ButtonCustomViewBinding buttonCustomViewBinding12 = this.binding;
        if (buttonCustomViewBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding12 = null;
        }
        buttonCustomViewBinding12.btnOne.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ButtonCustomView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonCustomView.setCustomButton$lambda$0(this.f$0, data, view);
            }
        });
        ButtonCustomViewBinding buttonCustomViewBinding13 = this.binding;
        if (buttonCustomViewBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding13 = null;
        }
        buttonCustomViewBinding13.btnTwo.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ButtonCustomView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonCustomView.setCustomButton$lambda$1(this.f$0, data, view);
            }
        });
        ButtonCustomViewBinding buttonCustomViewBinding14 = this.binding;
        if (buttonCustomViewBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding14 = null;
        }
        buttonCustomViewBinding14.btnThree.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ButtonCustomView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonCustomView.setCustomButton$lambda$2(this.f$0, data, view);
            }
        });
        ButtonCustomViewBinding buttonCustomViewBinding15 = this.binding;
        if (buttonCustomViewBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding15 = null;
        }
        buttonCustomViewBinding15.btnFour.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ButtonCustomView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonCustomView.setCustomButton$lambda$3(this.f$0, data, view);
            }
        });
        ButtonCustomViewBinding buttonCustomViewBinding16 = this.binding;
        if (buttonCustomViewBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            buttonCustomViewBinding2 = buttonCustomViewBinding16;
        }
        buttonCustomViewBinding2.btnFive.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ButtonCustomView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonCustomView.setCustomButton$lambda$4(this.f$0, data, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomButton$lambda$0(ButtonCustomView buttonCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickButton eventClickButton = buttonCustomView.listener;
        if (eventClickButton != null) {
            Intrinsics.checkNotNull(eventClickButton);
            eventClickButton.onClickButtonOne(dataEventButtonModel.getTrangchu().getLink(), dataEventButtonModel.getTrangchu().getSetBrowser());
        }
        buttonCustomView.setButtonChecked(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomButton$lambda$1(ButtonCustomView buttonCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickButton eventClickButton = buttonCustomView.listener;
        if (eventClickButton != null) {
            Intrinsics.checkNotNull(eventClickButton);
            eventClickButton.onClickButtonTwo(dataEventButtonModel.getFanpage().getLink(), dataEventButtonModel.getFanpage().getSetBrowser());
        }
        buttonCustomView.setButtonChecked(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomButton$lambda$2(ButtonCustomView buttonCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickButton eventClickButton = buttonCustomView.listener;
        if (eventClickButton != null) {
            Intrinsics.checkNotNull(eventClickButton);
            eventClickButton.onClickButtonThree(dataEventButtonModel.getGroup().getLink(), dataEventButtonModel.getGroup().getSetBrowser());
        }
        buttonCustomView.setButtonChecked(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomButton$lambda$3(ButtonCustomView buttonCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickButton eventClickButton = buttonCustomView.listener;
        if (eventClickButton != null) {
            Intrinsics.checkNotNull(eventClickButton);
            eventClickButton.onClickButtonFour(dataEventButtonModel.getChat_admin().getLink(), dataEventButtonModel.getChat_admin().getSetBrowser());
        }
        buttonCustomView.setButtonChecked(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomButton$lambda$4(ButtonCustomView buttonCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickButton eventClickButton = buttonCustomView.listener;
        if (eventClickButton != null) {
            Intrinsics.checkNotNull(eventClickButton);
            eventClickButton.onClickButtonFive(dataEventButtonModel.getContact().getLink(), dataEventButtonModel.getContact().getSetBrowser());
        }
        buttonCustomView.setButtonChecked(5);
    }

    public final void setIconUnCheckedList(Drawable iconButtonOne, Drawable iconButtonTwo, Drawable iconButtonThree, Drawable iconButtonFour, Drawable iconButtonFive) {
        ButtonCustomViewBinding buttonCustomViewBinding = this.binding;
        ButtonCustomViewBinding buttonCustomViewBinding2 = null;
        if (buttonCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding = null;
        }
        ItemButtonCustomView itemButtonCustomView = buttonCustomViewBinding.btnOne;
        Intrinsics.checkNotNull(iconButtonOne);
        itemButtonCustomView.setDataIconUnChecked(iconButtonOne);
        ButtonCustomViewBinding buttonCustomViewBinding3 = this.binding;
        if (buttonCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding3 = null;
        }
        ItemButtonCustomView itemButtonCustomView2 = buttonCustomViewBinding3.btnTwo;
        Intrinsics.checkNotNull(iconButtonTwo);
        itemButtonCustomView2.setDataIconUnChecked(iconButtonTwo);
        ButtonCustomViewBinding buttonCustomViewBinding4 = this.binding;
        if (buttonCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding4 = null;
        }
        ItemButtonCustomView itemButtonCustomView3 = buttonCustomViewBinding4.btnThree;
        Intrinsics.checkNotNull(iconButtonThree);
        itemButtonCustomView3.setDataIconUnChecked(iconButtonThree);
        ButtonCustomViewBinding buttonCustomViewBinding5 = this.binding;
        if (buttonCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            buttonCustomViewBinding5 = null;
        }
        ItemButtonCustomView itemButtonCustomView4 = buttonCustomViewBinding5.btnFour;
        Intrinsics.checkNotNull(iconButtonFour);
        itemButtonCustomView4.setDataIconUnChecked(iconButtonFour);
        ButtonCustomViewBinding buttonCustomViewBinding6 = this.binding;
        if (buttonCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            buttonCustomViewBinding2 = buttonCustomViewBinding6;
        }
        ItemButtonCustomView itemButtonCustomView5 = buttonCustomViewBinding2.btnFive;
        Intrinsics.checkNotNull(iconButtonFive);
        itemButtonCustomView5.setDataIconUnChecked(iconButtonFive);
    }
}
