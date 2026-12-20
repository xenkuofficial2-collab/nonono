package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class MevgZs4ba {
    public static final Handler f6rOkeW = new Handler(Looper.getMainLooper());

    public static final void ezDzCv6(Context context, ObpsH obpsH, boolean Ads_z) {
        boolean ul9uLJUM = obpsH.ul9uLJUM();
        String str = obpsH.f6rOkeW;
        if (ul9uLJUM) {
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.HFMOOd6dn(str)) {
                return;
            }
            Map map = GLRender_lIOc7qPJY.f6rOkeW;
            context.getClass();
            GLRender_lIOc7qPJY.wDcZsq(context, obpsH, null);
            if (Graphics_J4qDM.ul9uLJUM(str) != null) {
                return;
            }
            if (obpsH.QVd7WzeM != null) {
                GLRender_lIOc7qPJY.wG8XtF(context, obpsH, Ads_z ? 1 : 0, null);
                return;
            }
            la8LY9XG LyrUgTu = EffectDef_GrA1D9F.LyrUgTu(str);
            if (LyrUgTu == null || LyrUgTu.AAWjF6fH) {
                GLRender_lIOc7qPJY.YjE2wtb2(context, obpsH, Ads_z ? 1 : 0, null);
            }
        }
    }

    public static final void f6rOkeW(Context context, tq7Hefm tq7hefm, List list) {
        context.getClass();
        int ordinal = tq7hefm.ordinal();
        int i = 0;
        if (ordinal == 0) {
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU("transform");
            if (whjgU != null) {
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                GLRender_lIOc7qPJY.wDcZsq(context, whjgU, null);
            }
            ArrayList arrayList = EffectDef_X5eGk7w.VqSO4Lt;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ObpsH obpsH = (ObpsH) obj;
                if (obpsH.ul9uLJUM()) {
                    Map map2 = GLRender_lIOc7qPJY.f6rOkeW;
                    GLRender_lIOc7qPJY.wDcZsq(context, obpsH, null);
                }
            }
            return;
        }
        if (ordinal == 1) {
            Iterator it = EffectDef_X5eGk7w.whjgU.iterator();
            while (it.hasNext()) {
                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU((String) it.next());
                if (whjgU2 != null) {
                    ezDzCv6(context, whjgU2, false);
                }
            }
            ArrayList arrayList2 = EffectDef_X5eGk7w.VqSO4Lt;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ezDzCv6(context, (ObpsH) obj2, false);
            }
            return;
        }
        if (ordinal == 2) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU((String) it2.next());
                if (whjgU3 != null) {
                    ezDzCv6(context, whjgU3, true);
                }
            }
            return;
        }
        if (ordinal == 3) {
            synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
                for (Object obj3 : GLRender_lIOc7qPJY.rj2oTU.values()) {
                    obj3.getClass();
                    DUAqSB1e dUAqSB1e = (DUAqSB1e) obj3;
                    if (dUAqSB1e.QVd7WzeM.isEmpty() && dUAqSB1e.pCMOplmOO == 1) {
                        dUAqSB1e.pCMOplmOO = 0;
                    }
                }
            }
            return;
        }
        if (ordinal != 4) {
            Analytics_hLre3N.ADIKda();
            return;
        }
        synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
            Iterator it3 = GLRender_lIOc7qPJY.rj2oTU.values().iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                next.getClass();
                DUAqSB1e dUAqSB1e2 = (DUAqSB1e) next;
                if (dUAqSB1e2.QVd7WzeM.isEmpty() && !dUAqSB1e2.AAWjF6fH && !dUAqSB1e2.l844Z) {
                    it3.remove();
                }
            }
        }
        GLRender_lIOc7qPJY.nccOKIk2y = false;
    }
}
