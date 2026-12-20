package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import java.Ads_io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class p1 implements Runnable {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ Serializable yzolvGg;

    public /* synthetic */ p1(ss89Nh ss89nh, AtomicBoolean atomicBoolean, boolean Ads_z, boolean z2) {
        this.ETXmI = ss89nh;
        this.yzolvGg = atomicBoolean;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        Serializable serializable = this.yzolvGg;
        Object obj = this.ETXmI;
        switch (i) {
            case 0:
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                Context context = (Context) obj;
                AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(context);
                QVd7WzeM.setMessage((String) serializable);
                if (z2) {
                    QVd7WzeM.setTitle("Error");
                } else {
                    QVd7WzeM.setTitle("Info");
                }
                if (Ads_z) {
                    QVd7WzeM.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
                } else {
                    QVd7WzeM.setPositiveButton("Learn More", new s5v6GhhX(this, context));
                    QVd7WzeM.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
                }
                QVd7WzeM.create().show();
                break;
            default:
                ((AtomicBoolean) serializable).set(false);
                ((AssetMgmt_rZXh6A5) ((ss89Nh) obj).AAWjF6fH).O6GpiiET(z2, Ads_z);
                break;
        }
    }

    public p1(m2 m2Var, Context context, String str, boolean Ads_z, boolean z2) {
        this.ETXmI = context;
        this.yzolvGg = str;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
    }
}
