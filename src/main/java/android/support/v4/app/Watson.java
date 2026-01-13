package android.support.v4.app;

import android.view.View;
import com.actionbarsherlock.ActionBarSherlock;
import com.actionbarsherlock.view.Menu;
import com.actionbarsherlock.view.MenuInflater;
import com.actionbarsherlock.view.MenuItem;
import java.util.ArrayList;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public abstract class Watson extends FragmentActivity implements ActionBarSherlock.OnCreatePanelMenuListener, ActionBarSherlock.OnPreparePanelListener, ActionBarSherlock.OnMenuItemSelectedListener {
    private static final String TAG = "Watson";
    private ArrayList<Fragment> mCreatedMenus;

    public interface OnCreateOptionsMenuListener {
        void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater);
    }

    public interface OnOptionsItemSelectedListener {
        boolean onOptionsItemSelected(MenuItem menuItem);
    }

    public interface OnPrepareOptionsMenuListener {
        void onPrepareOptionsMenu(Menu menu);
    }

    public abstract MenuInflater getSupportMenuInflater();

    public abstract boolean onCreateOptionsMenu(Menu menu);

    public abstract boolean onOptionsItemSelected(MenuItem menuItem);

    public abstract boolean onPrepareOptionsMenu(Menu menu);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.actionbarsherlock.ActionBarSherlock.OnCreatePanelMenuListener
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            boolean zOnCreateOptionsMenu = onCreateOptionsMenu(menu);
            MenuInflater supportMenuInflater = getSupportMenuInflater();
            boolean z = false;
            ArrayList arrayList = null;
            arrayList = null;
            if (this.mFragments.mAdded != null) {
                int i2 = 0;
                while (i2 < this.mFragments.mAdded.size()) {
                    Fragment fragment = this.mFragments.mAdded.get(i2);
                    if (fragment != 0 && !fragment.mHidden && fragment.mHasMenu && fragment.mMenuVisible && (fragment instanceof OnCreateOptionsMenuListener)) {
                        z = true;
                        ((OnCreateOptionsMenuListener) fragment).onCreateOptionsMenu(menu, supportMenuInflater);
                        arrayList = arrayList;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(fragment);
                    }
                    i2++;
                    arrayList = arrayList;
                }
            }
            if (this.mCreatedMenus != null) {
                for (int i3 = 0; i3 < this.mCreatedMenus.size(); i3++) {
                    Fragment fragment2 = this.mCreatedMenus.get(i3);
                    if (arrayList == null || !arrayList.contains(fragment2)) {
                        fragment2.onDestroyOptionsMenu();
                    }
                }
            }
            this.mCreatedMenus = arrayList;
            return zOnCreateOptionsMenu | z;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.actionbarsherlock.ActionBarSherlock.OnPreparePanelListener
    public boolean onPreparePanel(int featureId, View view, Menu menu) {
        if (featureId == 0) {
            boolean result = onPrepareOptionsMenu(menu);
            boolean show = false;
            if (this.mFragments.mAdded != null) {
                for (int i = 0; i < this.mFragments.mAdded.size(); i++) {
                    Fragment fragment = this.mFragments.mAdded.get(i);
                    if (fragment != 0 && !fragment.mHidden && fragment.mHasMenu && fragment.mMenuVisible && (fragment instanceof OnPrepareOptionsMenuListener)) {
                        show = true;
                        ((OnPrepareOptionsMenuListener) fragment).onPrepareOptionsMenu(menu);
                    }
                }
            }
            return (result | show) & menu.hasVisibleItems();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.actionbarsherlock.ActionBarSherlock.OnMenuItemSelectedListener
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        if (featureId == 0) {
            if (onOptionsItemSelected(item)) {
                return true;
            }
            if (this.mFragments.mAdded != null) {
                for (int i = 0; i < this.mFragments.mAdded.size(); i++) {
                    Fragment fragment = this.mFragments.mAdded.get(i);
                    if (fragment != 0 && !fragment.mHidden && fragment.mHasMenu && fragment.mMenuVisible && (fragment instanceof OnOptionsItemSelectedListener) && ((OnOptionsItemSelectedListener) fragment).onOptionsItemSelected(item)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
