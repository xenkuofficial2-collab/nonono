package defpackage;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;

/* loaded from: classes2.dex */
public final class vd0 extends DRR6J {
    public static final SparseArray ADIKda;
    public final td0 HFMOOd6dn;
    public final TelephonyManager UgSSdblux;
    public final zMKNSE0bB l844Z;
    public int pCMOplmOO;
    public final Context ul9uLJUM;

    static {
        SparseArray sparseArray = new SparseArray();
        ADIKda = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), ta.CONNECTED);
        int ordinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        ta taVar = ta.CONNECTING;
        sparseArray.put(ordinal, taVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), taVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), taVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), ta.DISCONNECTING);
        int ordinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        ta taVar2 = ta.DISCONNECTED;
        sparseArray.put(ordinal2, taVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), taVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), taVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), taVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), taVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), ta.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), taVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), taVar);
    }

    public vd0(Context context, zMKNSE0bB zmknse0bb, td0 td0Var, WorkMgr_UtE8I3HR0 utE8I3HR0, ms1 ms1Var) {
        super(utE8I3HR0, 6, ms1Var);
        this.ul9uLJUM = context;
        this.l844Z = zmknse0bb;
        this.HFMOOd6dn = td0Var;
        this.UgSSdblux = (TelephonyManager) context.getSystemService("phone");
    }
}
