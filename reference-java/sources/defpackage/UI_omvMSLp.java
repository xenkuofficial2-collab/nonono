package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.eureka.keytools.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class UI_omvMSLp {
    public static final ArrayList ul9uLJUM = new ArrayList();
    public WeakReference ezDzCv6;
    public WeakHashMap f6rOkeW;
    public SparseArray whjgU;

    public final View f6rOkeW(View view) {
        int size;
        WeakHashMap weakHashMap = this.f6rOkeW;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View f6rOkeW = f6rOkeW(viewGroup.getChildAt(childCount));
                    if (f6rOkeW != null) {
                        return f6rOkeW;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                arrayList.get(size).getClass();
                Analytics_hLre3N.K9OlLG();
            }
        }
        return null;
    }
}
