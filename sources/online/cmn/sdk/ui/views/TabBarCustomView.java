package online.cmn.sdk.ui.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.DataEventButtonModel;
import online.cmn.sdk.databinding.TabBarCustomViewBinding;

/* JADX INFO: compiled from: TabBarCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0016\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u001a\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\nH\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J0\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010&H\u0002J0\u0010*\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010&H\u0002R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lonline/cmn/sdk/ui/views/TabBarCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/TabBarCustomView$EventClickTab;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "binding", "Lonline/cmn/sdk/databinding/TabBarCustomViewBinding;", InAppPurchaseConstants.METHOD_SET_LISTENER, "", "setViewPager", "initView", "setStatus", "lockTab", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/webkit/WebView;", "unlockTab", "setCustomTab", "data", "Lonline/cmn/sdk/data/model/DataEventButtonModel;", "setTabChecked", "position", "refreshIcon", "setIconCheckedList", "iconTabOne", "Landroid/graphics/drawable/Drawable;", "iconTabTwo", "iconTabThree", "iconTabFour", "setIconUnCheckedList", "EventClickTab", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabBarCustomView extends LinearLayout {
    private TabBarCustomViewBinding binding;
    private EventClickTab listener;
    private ViewPager viewPager;

    /* JADX INFO: compiled from: TabBarCustomView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/TabBarCustomView$EventClickTab;", "", "onClickTabOne", "", "link", "", "setBrowser", "onClickTabTwo", "onClickTabThree", "onClickTabFour", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventClickTab {
        void onClickTabFour(String link, String setBrowser);

        void onClickTabOne(String link, String setBrowser);

        void onClickTabThree(String link, String setBrowser);

        void onClickTabTwo(String link, String setBrowser);
    }

    public final void setListener(EventClickTab listener) {
        this.listener = listener;
    }

    public final void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarCustomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBarCustomView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    private final void initView(Context context, AttributeSet attrs) {
        TabBarCustomViewBinding tabBarCustomViewBindingInflate = TabBarCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(tabBarCustomViewBindingInflate, "inflate(...)");
        this.binding = tabBarCustomViewBindingInflate;
        setIconCheckedList(ContextCompat.getDrawable(context, R.drawable.ic_notification_white), ContextCompat.getDrawable(context, R.drawable.ic_event_white), ContextCompat.getDrawable(context, R.drawable.ic_kul_white), ContextCompat.getDrawable(context, R.drawable.ic_vip_white));
        setIconUnCheckedList(ContextCompat.getDrawable(context, R.drawable.ic_notification_white), ContextCompat.getDrawable(context, R.drawable.ic_event_white), ContextCompat.getDrawable(context, R.drawable.ic_kul_white), ContextCompat.getDrawable(context, R.drawable.ic_vip_white));
    }

    static /* synthetic */ void setStatus$default(TabBarCustomView tabBarCustomView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        tabBarCustomView.setStatus(z);
    }

    private final void setStatus(boolean lockTab) {
        TabBarCustomViewBinding tabBarCustomViewBinding = this.binding;
        TabBarCustomViewBinding tabBarCustomViewBinding2 = null;
        if (tabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding = null;
        }
        tabBarCustomViewBinding.tabOne.setClickable(!lockTab);
        TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
        if (tabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding3 = null;
        }
        tabBarCustomViewBinding3.tabTwo.setClickable(!lockTab);
        TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
        if (tabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding4 = null;
        }
        tabBarCustomViewBinding4.tabThree.setClickable(!lockTab);
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding2 = tabBarCustomViewBinding5;
        }
        tabBarCustomViewBinding2.tabFour.setClickable(!lockTab);
    }

    public final void lockTab(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setStatus(true);
        view.setVisibility(4);
    }

    public final void unlockTab(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setStatus(false);
        view.setVisibility(0);
    }

    public final void setCustomTab(final DataEventButtonModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TabBarCustomViewBinding tabBarCustomViewBinding = this.binding;
        TabBarCustomViewBinding tabBarCustomViewBinding2 = null;
        if (tabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding = null;
        }
        tabBarCustomViewBinding.tabOne.setTitle(data.getNotifications().getText());
        TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
        if (tabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding3 = null;
        }
        tabBarCustomViewBinding3.tabTwo.setTitle(data.getEvents().getText());
        TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
        if (tabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding4 = null;
        }
        tabBarCustomViewBinding4.tabThree.setTitle(data.getKul().getText());
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding5 = null;
        }
        tabBarCustomViewBinding5.tabFour.setTitle(data.getVip().getText());
        TabBarCustomViewBinding tabBarCustomViewBinding6 = this.binding;
        if (tabBarCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding6 = null;
        }
        tabBarCustomViewBinding6.tabOne.setVisibility((data.getNotifications().getText().length() == 0 || Intrinsics.areEqual(data.getNotifications().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        TabBarCustomViewBinding tabBarCustomViewBinding7 = this.binding;
        if (tabBarCustomViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding7 = null;
        }
        tabBarCustomViewBinding7.tabTwo.setVisibility((data.getEvents().getText().length() == 0 || Intrinsics.areEqual(data.getEvents().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        TabBarCustomViewBinding tabBarCustomViewBinding8 = this.binding;
        if (tabBarCustomViewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding8 = null;
        }
        tabBarCustomViewBinding8.tabThree.setVisibility((data.getKul().getText().length() == 0 || Intrinsics.areEqual(data.getKul().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        TabBarCustomViewBinding tabBarCustomViewBinding9 = this.binding;
        if (tabBarCustomViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding9 = null;
        }
        tabBarCustomViewBinding9.tabFour.setVisibility((data.getVip().getText().length() == 0 || Intrinsics.areEqual(data.getVip().getShow(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
        TabBarCustomViewBinding tabBarCustomViewBinding10 = this.binding;
        if (tabBarCustomViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding10 = null;
        }
        if (tabBarCustomViewBinding10.tabOneCopy != null) {
            TabBarCustomViewBinding tabBarCustomViewBinding11 = this.binding;
            if (tabBarCustomViewBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                tabBarCustomViewBinding11 = null;
            }
            ItemTabBarCustomView itemTabBarCustomView = tabBarCustomViewBinding11.tabOneCopy;
            Intrinsics.checkNotNull(itemTabBarCustomView);
            itemTabBarCustomView.setVisibility(Intrinsics.areEqual(data.getNotifications().getShow(), "1") ? 8 : 4);
        }
        TabBarCustomViewBinding tabBarCustomViewBinding12 = this.binding;
        if (tabBarCustomViewBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding12 = null;
        }
        if (tabBarCustomViewBinding12.tabTwoCopy != null) {
            TabBarCustomViewBinding tabBarCustomViewBinding13 = this.binding;
            if (tabBarCustomViewBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                tabBarCustomViewBinding13 = null;
            }
            ItemTabBarCustomView itemTabBarCustomView2 = tabBarCustomViewBinding13.tabTwoCopy;
            Intrinsics.checkNotNull(itemTabBarCustomView2);
            itemTabBarCustomView2.setVisibility(Intrinsics.areEqual(data.getEvents().getShow(), "1") ? 8 : 4);
        }
        TabBarCustomViewBinding tabBarCustomViewBinding14 = this.binding;
        if (tabBarCustomViewBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding14 = null;
        }
        if (tabBarCustomViewBinding14.tabThreeCopy != null) {
            TabBarCustomViewBinding tabBarCustomViewBinding15 = this.binding;
            if (tabBarCustomViewBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                tabBarCustomViewBinding15 = null;
            }
            ItemTabBarCustomView itemTabBarCustomView3 = tabBarCustomViewBinding15.tabThreeCopy;
            Intrinsics.checkNotNull(itemTabBarCustomView3);
            itemTabBarCustomView3.setVisibility(Intrinsics.areEqual(data.getKul().getShow(), "1") ? 8 : 4);
        }
        TabBarCustomViewBinding tabBarCustomViewBinding16 = this.binding;
        if (tabBarCustomViewBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding16 = null;
        }
        if (tabBarCustomViewBinding16.tabFourCopy != null) {
            TabBarCustomViewBinding tabBarCustomViewBinding17 = this.binding;
            if (tabBarCustomViewBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                tabBarCustomViewBinding17 = null;
            }
            ItemTabBarCustomView itemTabBarCustomView4 = tabBarCustomViewBinding17.tabFourCopy;
            Intrinsics.checkNotNull(itemTabBarCustomView4);
            itemTabBarCustomView4.setVisibility(Intrinsics.areEqual(data.getVip().getShow(), "1") ? 8 : 4);
        }
        if (Intrinsics.areEqual(data.getNotifications().getShow(), "1")) {
            setTabChecked(1);
        } else if (Intrinsics.areEqual(data.getEvents().getShow(), "1")) {
            setTabChecked(2);
        } else if (Intrinsics.areEqual(data.getVip().getShow(), "1")) {
            setTabChecked(3);
        } else if (Intrinsics.areEqual(data.getVip().getShow(), "1")) {
            setTabChecked(4);
        }
        TabBarCustomViewBinding tabBarCustomViewBinding18 = this.binding;
        if (tabBarCustomViewBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding18 = null;
        }
        tabBarCustomViewBinding18.tabOne.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.TabBarCustomView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabBarCustomView.setCustomTab$lambda$4(this.f$0, data, view);
            }
        });
        TabBarCustomViewBinding tabBarCustomViewBinding19 = this.binding;
        if (tabBarCustomViewBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding19 = null;
        }
        tabBarCustomViewBinding19.tabTwo.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.TabBarCustomView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabBarCustomView.setCustomTab$lambda$5(this.f$0, data, view);
            }
        });
        TabBarCustomViewBinding tabBarCustomViewBinding20 = this.binding;
        if (tabBarCustomViewBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding20 = null;
        }
        tabBarCustomViewBinding20.tabThree.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.TabBarCustomView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabBarCustomView.setCustomTab$lambda$6(this.f$0, data, view);
            }
        });
        TabBarCustomViewBinding tabBarCustomViewBinding21 = this.binding;
        if (tabBarCustomViewBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding2 = tabBarCustomViewBinding21;
        }
        tabBarCustomViewBinding2.tabFour.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.TabBarCustomView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabBarCustomView.setCustomTab$lambda$7(this.f$0, data, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomTab$lambda$4(TabBarCustomView tabBarCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickTab eventClickTab = tabBarCustomView.listener;
        if (eventClickTab != null) {
            Intrinsics.checkNotNull(eventClickTab);
            eventClickTab.onClickTabOne(dataEventButtonModel.getNotifications().getLink(), dataEventButtonModel.getNotifications().getSetBrowser());
        }
        tabBarCustomView.setTabChecked(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomTab$lambda$5(TabBarCustomView tabBarCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickTab eventClickTab = tabBarCustomView.listener;
        if (eventClickTab != null) {
            Intrinsics.checkNotNull(eventClickTab);
            eventClickTab.onClickTabTwo(dataEventButtonModel.getEvents().getLink(), dataEventButtonModel.getEvents().getSetBrowser());
        }
        tabBarCustomView.setTabChecked(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomTab$lambda$6(TabBarCustomView tabBarCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickTab eventClickTab = tabBarCustomView.listener;
        if (eventClickTab != null) {
            Intrinsics.checkNotNull(eventClickTab);
            eventClickTab.onClickTabThree(dataEventButtonModel.getKul().getLink(), dataEventButtonModel.getKul().getSetBrowser());
        }
        tabBarCustomView.setTabChecked(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomTab$lambda$7(TabBarCustomView tabBarCustomView, DataEventButtonModel dataEventButtonModel, View view) {
        EventClickTab eventClickTab = tabBarCustomView.listener;
        if (eventClickTab != null) {
            Intrinsics.checkNotNull(eventClickTab);
            eventClickTab.onClickTabFour(dataEventButtonModel.getVip().getLink(), dataEventButtonModel.getVip().getSetBrowser());
        }
        tabBarCustomView.setTabChecked(4);
    }

    private final void setTabChecked(int position) {
        TabBarCustomViewBinding tabBarCustomViewBinding = null;
        if (position == 1) {
            refreshIcon();
            TabBarCustomViewBinding tabBarCustomViewBinding2 = this.binding;
            if (tabBarCustomViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                tabBarCustomViewBinding = tabBarCustomViewBinding2;
            }
            ItemTabBarCustomView itemTabBarCustomView = tabBarCustomViewBinding.tabOne;
            ViewPager viewPager = this.viewPager;
            Intrinsics.checkNotNull(viewPager);
            itemTabBarCustomView.setTabChecked(viewPager, 0);
            return;
        }
        if (position == 2) {
            refreshIcon();
            TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
            if (tabBarCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                tabBarCustomViewBinding = tabBarCustomViewBinding3;
            }
            ItemTabBarCustomView itemTabBarCustomView2 = tabBarCustomViewBinding.tabTwo;
            ViewPager viewPager2 = this.viewPager;
            Intrinsics.checkNotNull(viewPager2);
            itemTabBarCustomView2.setTabChecked(viewPager2, 1);
            return;
        }
        if (position == 3) {
            refreshIcon();
            TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
            if (tabBarCustomViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                tabBarCustomViewBinding = tabBarCustomViewBinding4;
            }
            ItemTabBarCustomView itemTabBarCustomView3 = tabBarCustomViewBinding.tabThree;
            ViewPager viewPager3 = this.viewPager;
            Intrinsics.checkNotNull(viewPager3);
            itemTabBarCustomView3.setTabChecked(viewPager3, 2);
            return;
        }
        if (position != 4) {
            return;
        }
        refreshIcon();
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding = tabBarCustomViewBinding5;
        }
        ItemTabBarCustomView itemTabBarCustomView4 = tabBarCustomViewBinding.tabFour;
        ViewPager viewPager4 = this.viewPager;
        Intrinsics.checkNotNull(viewPager4);
        itemTabBarCustomView4.setTabChecked(viewPager4, 3);
    }

    private final void refreshIcon() {
        TabBarCustomViewBinding tabBarCustomViewBinding = this.binding;
        TabBarCustomViewBinding tabBarCustomViewBinding2 = null;
        if (tabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding = null;
        }
        tabBarCustomViewBinding.tabOne.refreshIcon();
        TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
        if (tabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding3 = null;
        }
        tabBarCustomViewBinding3.tabTwo.refreshIcon();
        TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
        if (tabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding4 = null;
        }
        tabBarCustomViewBinding4.tabThree.refreshIcon();
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding2 = tabBarCustomViewBinding5;
        }
        tabBarCustomViewBinding2.tabFour.refreshIcon();
    }

    private final void setIconCheckedList(Drawable iconTabOne, Drawable iconTabTwo, Drawable iconTabThree, Drawable iconTabFour) {
        TabBarCustomViewBinding tabBarCustomViewBinding = this.binding;
        TabBarCustomViewBinding tabBarCustomViewBinding2 = null;
        if (tabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding = null;
        }
        ItemTabBarCustomView itemTabBarCustomView = tabBarCustomViewBinding.tabOne;
        Intrinsics.checkNotNull(iconTabOne);
        itemTabBarCustomView.setDataIconChecked(iconTabOne);
        TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
        if (tabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding3 = null;
        }
        ItemTabBarCustomView itemTabBarCustomView2 = tabBarCustomViewBinding3.tabTwo;
        Intrinsics.checkNotNull(iconTabTwo);
        itemTabBarCustomView2.setDataIconChecked(iconTabTwo);
        TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
        if (tabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding4 = null;
        }
        ItemTabBarCustomView itemTabBarCustomView3 = tabBarCustomViewBinding4.tabThree;
        Intrinsics.checkNotNull(iconTabThree);
        itemTabBarCustomView3.setDataIconChecked(iconTabThree);
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding2 = tabBarCustomViewBinding5;
        }
        ItemTabBarCustomView itemTabBarCustomView4 = tabBarCustomViewBinding2.tabFour;
        Intrinsics.checkNotNull(iconTabFour);
        itemTabBarCustomView4.setDataIconChecked(iconTabFour);
    }

    private final void setIconUnCheckedList(Drawable iconTabOne, Drawable iconTabTwo, Drawable iconTabThree, Drawable iconTabFour) {
        TabBarCustomViewBinding tabBarCustomViewBinding = this.binding;
        TabBarCustomViewBinding tabBarCustomViewBinding2 = null;
        if (tabBarCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding = null;
        }
        ItemTabBarCustomView itemTabBarCustomView = tabBarCustomViewBinding.tabOne;
        Intrinsics.checkNotNull(iconTabOne);
        itemTabBarCustomView.setDataIconUnChecked(iconTabOne);
        TabBarCustomViewBinding tabBarCustomViewBinding3 = this.binding;
        if (tabBarCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding3 = null;
        }
        ItemTabBarCustomView itemTabBarCustomView2 = tabBarCustomViewBinding3.tabTwo;
        Intrinsics.checkNotNull(iconTabTwo);
        itemTabBarCustomView2.setDataIconUnChecked(iconTabTwo);
        TabBarCustomViewBinding tabBarCustomViewBinding4 = this.binding;
        if (tabBarCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            tabBarCustomViewBinding4 = null;
        }
        ItemTabBarCustomView itemTabBarCustomView3 = tabBarCustomViewBinding4.tabThree;
        Intrinsics.checkNotNull(iconTabThree);
        itemTabBarCustomView3.setDataIconUnChecked(iconTabThree);
        TabBarCustomViewBinding tabBarCustomViewBinding5 = this.binding;
        if (tabBarCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            tabBarCustomViewBinding2 = tabBarCustomViewBinding5;
        }
        ItemTabBarCustomView itemTabBarCustomView4 = tabBarCustomViewBinding2.tabFour;
        Intrinsics.checkNotNull(iconTabFour);
        itemTabBarCustomView4.setDataIconUnChecked(iconTabFour);
    }
}
