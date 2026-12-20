package defpackage;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class lc implements t21 {
    public final Context ADIKda;

    public lc(Context context, int i) {
        switch (i) {
            case 1:
                this.ADIKda = context;
                break;
            default:
                GLRender_Nah0nt.rGxYDgGQl(context, "Context can not be null");
                this.ADIKda = context;
                break;
        }
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        int i = gu1.efpUr;
        return new nMQlWfB(this.ADIKda);
    }

    public boolean whjgU(Intent intent) {
        GLRender_Nah0nt.rGxYDgGQl(intent, "Intent can not be null");
        return !this.ADIKda.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
