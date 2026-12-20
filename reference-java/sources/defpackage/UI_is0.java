package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class UI_is0 {
    public static final Pattern whjgU = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final ArrayList f6rOkeW = new ArrayList();

    public final void f6rOkeW(View view, sr0 sr0Var) {
        UI_hs0 hs0Var;
        if (view == null) {
            Analytics_hLre3N.wZgCypW("FriendlyObstruction Net_is null");
            return;
        }
        if (!whjgU.matcher("Ad overlay").matches()) {
            Analytics_hLre3N.wZgCypW("FriendlyObstruction has detailed reason that contains characters not in [a-Ads_z][A-Z][0-9] or space");
            return;
        }
        ArrayList arrayList = this.f6rOkeW;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                hs0Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            hs0Var = (UI_hs0) obj;
            if (hs0Var.f6rOkeW.get() == view) {
                break;
            }
        }
        if (hs0Var == null) {
            arrayList.add(new UI_hs0(view, sr0Var));
        }
    }
}
