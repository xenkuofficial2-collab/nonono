package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.List;

/* loaded from: classes2.dex */
public final class UI_f7 extends s7 {
    public final Object AAWjF6fH;
    public Object ADIKda;
    public final /* synthetic */ int pCMOplmOO = 1;

    public UI_f7(v6 v6Var, p3 p3Var, int i, Context context) {
        super(v6Var, "OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", p3Var, i, 31);
        this.ADIKda = null;
        this.AAWjF6fH = context;
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        switch (this.pCMOplmOO) {
            case 0:
                View view = (View) this.AAWjF6fH;
                if (view == null) {
                    return;
                }
                Boolean bool = (Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wlyTGo);
                boolean booleanValue = bool.booleanValue();
                Object[] objArr = (Object[]) this.l844Z.invoke(null, view, (Activity) this.ADIKda, bool);
                p3 p3Var = this.ul9uLJUM;
                synchronized (p3Var) {
                    try {
                        long longValue = ((Long) objArr[0]).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).WfEYtijf(longValue);
                        long longValue2 = ((Long) objArr[1]).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).nATouEU(longValue2);
                        if (booleanValue) {
                            String str = (String) objArr[2];
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).OR3ZV9Ue(str);
                        }
                    } finally {
                    }
                }
                return;
            default:
                p3 p3Var2 = this.ul9uLJUM;
                p3Var2.whjgU();
                ((g4) p3Var2.AAWjF6fH).YjE2wtb2(-1L);
                p3Var2.whjgU();
                ((g4) p3Var2.AAWjF6fH).wDcZsq(-1L);
                Context context = (Context) this.AAWjF6fH;
                if (context == null) {
                    context = this.f6rOkeW.f6rOkeW;
                }
                if (((List) this.ADIKda) == null) {
                    this.ADIKda = (List) this.l844Z.invoke(null, context);
                }
                List list = (List) this.ADIKda;
                if (list == null || list.size() != 2) {
                    return;
                }
                synchronized (p3Var2) {
                    long longValue3 = ((Long) ((List) this.ADIKda).get(0)).longValue();
                    p3Var2.whjgU();
                    ((g4) p3Var2.AAWjF6fH).YjE2wtb2(longValue3);
                    long longValue4 = ((Long) ((List) this.ADIKda).get(1)).longValue();
                    p3Var2.whjgU();
                    ((g4) p3Var2.AAWjF6fH).wDcZsq(longValue4);
                }
                return;
        }
    }

    public UI_f7(v6 v6Var, p3 p3Var, int i, View view, Activity activity) {
        super(v6Var, "QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", p3Var, i, 62);
        this.AAWjF6fH = view;
        this.ADIKda = activity;
    }
}
