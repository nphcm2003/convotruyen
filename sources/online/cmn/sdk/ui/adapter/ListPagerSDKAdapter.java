package online.cmn.sdk.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment;

/* JADX INFO: loaded from: classes3.dex */
public class ListPagerSDKAdapter extends PagerAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Context context;
    private FragmentManager fragmentManager;
    private Fragment[] fragments = new Fragment[2];
    private int viewpagerId;

    public ListPagerSDKAdapter(FragmentManager fragmentManager, Context context, int i) {
        this.viewpagerId = 0;
        this.fragmentManager = fragmentManager;
        this.viewpagerId = i;
        this.context = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this.fragments[i]);
        fragmentTransactionBeginTransaction.commit();
        this.fragments[i] = null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Fragment instantiateItem(ViewGroup viewGroup, int i) {
        Fragment item = getItem(i);
        Fragment fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag(getTabFragment(i));
        FragmentTransaction fragmentTransactionBeginTransaction = this.fragmentManager.beginTransaction();
        if (fragmentFindFragmentByTag != null) {
            return fragmentFindFragmentByTag;
        }
        fragmentTransactionBeginTransaction.add(viewGroup.getId(), item, getTabFragment(i));
        fragmentTransactionBeginTransaction.commit();
        return item;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.fragments.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        if (i == 0) {
            return this.context.getString(R.string.login);
        }
        return this.context.getString(R.string.register);
    }

    public Fragment getItem(int i) {
        Fragment[] fragmentArr = this.fragments;
        if (fragmentArr[i] == null) {
            if (i == 0) {
                fragmentArr[i] = LoginAccountSDKFragment.INSTANCE.newInstance();
            } else {
                fragmentArr[i] = RegisterSDKFragment.INSTANCE.newInstance();
            }
        }
        return this.fragments[i];
    }

    public String getTabFragment(int i) {
        return "android:switcher:" + this.viewpagerId + ":" + i;
    }
}
