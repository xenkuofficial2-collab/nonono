package defpackage;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;

/* loaded from: classes2.dex */
public final class dl implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ jl whjgU;

    public /* synthetic */ dl(jl jlVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = jlVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6rOkeW;
        jl jlVar = this.whjgU;
        switch (i2) {
            case 0:
                jlVar.getClass();
                Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
                data.putExtra("title", jlVar.UgSSdblux);
                data.putExtra("eventLocation", jlVar.AAWjF6fH);
                data.putExtra("description", jlVar.ADIKda);
                long j = jlVar.HFMOOd6dn;
                if (j > -1) {
                    data.putExtra("beginTime", j);
                }
                long j2 = jlVar.pCMOplmOO;
                if (j2 > -1) {
                    data.putExtra("endTime", j2);
                }
                data.setFlags(268435456);
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_d22.rj2oTU(jlVar.l844Z, data);
                break;
            default:
                jlVar.yzolvGg("Operation denied by user.");
                break;
        }
    }
}
