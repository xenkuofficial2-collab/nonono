package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class kMFwonnka {
    public final /* synthetic */ UI_tFO73nW f6rOkeW;

    public /* synthetic */ kMFwonnka(UI_tFO73nW tfo73nw) {
        this.f6rOkeW = tfo73nw;
    }

    public final void f6rOkeW() {
        UI_tFO73nW tfo73nw = this.f6rOkeW;
        Bundle pCMOplmOO = ((MediaCodec_y40) tfo73nw.yzolvGg.QVd7WzeM).pCMOplmOO("android:support:activity-result");
        if (pCMOplmOO != null) {
            rDW3mB rdw3mb = tfo73nw.rGxYDgGQl;
            HashMap hashMap = rdw3mb.whjgU;
            HashMap hashMap2 = rdw3mb.f6rOkeW;
            Bundle bundle = rdw3mb.HFMOOd6dn;
            ArrayList<Integer> integerArrayList = pCMOplmOO.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = pCMOplmOO.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            rdw3mb.ul9uLJUM = pCMOplmOO.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            bundle.putAll(pCMOplmOO.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                if (hashMap.containsKey(str)) {
                    Integer num = (Integer) hashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        hashMap2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.intValue();
                String str2 = stringArrayList.get(i);
                hashMap2.put(num2, str2);
                rdw3mb.whjgU.put(str2, num2);
            }
        }
    }
}
