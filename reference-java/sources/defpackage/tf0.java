package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class tf0 {
    public final ag0 AAWjF6fH;
    public final int ADIKda;
    public zm0 QVd7WzeM;
    public bg0 UgSSdblux;
    public final l81 ezDzCv6;
    public final String pCMOplmOO;
    public final HashMap f6rOkeW = new HashMap();
    public final ArrayList whjgU = new ArrayList();
    public final ArrayList ul9uLJUM = new ArrayList();
    public final HashSet l844Z = new HashSet();
    public int HFMOOd6dn = Integer.MAX_VALUE;
    public boolean ETXmI = false;

    public tf0(in0 in0Var, ag0 ag0Var, l81 l81Var) {
        this.ADIKda = ((bn0) in0Var.whjgU.AAWjF6fH).qLct9R1Ik;
        this.AAWjF6fH = ag0Var;
        this.ezDzCv6 = l81Var;
        this.pCMOplmOO = eg0.f6rOkeW(in0Var);
        List list = (List) in0Var.whjgU.ADIKda;
        for (int i = 0; i < list.size(); i++) {
            this.f6rOkeW.put((zm0) list.get(i), Integer.valueOf(i));
        }
        this.whjgU.addAll(list);
    }

    public final synchronized void UgSSdblux() {
        ag0 ag0Var = this.AAWjF6fH;
        zm0 zm0Var = this.QVd7WzeM;
        synchronized (ag0Var) {
            try {
                ag0Var.f6rOkeW.getClass();
                ag0Var.pCMOplmOO = SystemClock.elapsedRealtime() - ag0Var.ADIKda;
                if (zm0Var != null) {
                    ag0Var.UgSSdblux.f6rOkeW(zm0Var);
                }
                ag0Var.HFMOOd6dn = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        bg0 bg0Var = this.UgSSdblux;
        l81 l81Var = this.ezDzCv6;
        if (bg0Var != null) {
            l81Var.ezDzCv6(bg0Var);
        } else {
            l81Var.ul9uLJUM(new dg0(3, this.pCMOplmOO));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0057 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0002, B:5:0x0010, B:8:0x0017, B:10:0x001a, B:32:0x004f, B:34:0x0057, B:42:0x0053, B:46:0x0060, B:52:0x0065, B:7:0x0011, B:13:0x001c, B:15:0x0022, B:25:0x004c, B:31:0x004e, B:41:0x0052), top: B:3:0x0002, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void ezDzCv6(zm0 zm0Var) {
        boolean Ads_z;
        Ads_z = false;
        this.ETXmI = false;
        this.ul9uLJUM.remove(zm0Var);
        this.l844Z.remove(zm0Var.K54fJgGL);
        synchronized (this) {
        }
        if (!this.ezDzCv6.isDone()) {
            synchronized (this) {
                if (!l844Z(true)) {
                    synchronized (this) {
                        try {
                            ArrayList arrayList = this.ul9uLJUM;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                Integer num = (Integer) this.f6rOkeW.get((zm0) obj);
                                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.HFMOOd6dn) {
                                }
                            }
                            if (!Ads_z) {
                                UgSSdblux();
                            }
                        } finally {
                        }
                    }
                }
                Ads_z = true;
                if (!Ads_z) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r2.Jtx7w0m == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        UI_r6.ETXmI = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r4.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        UI_r6.ul9uLJUM.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return (defpackage.zm0) r1.remove(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized zm0 f6rOkeW() {
        try {
            if (ul9uLJUM()) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.whjgU;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    zm0 zm0Var = (zm0) arrayList.get(i);
                    String str = zm0Var.K54fJgGL;
                    HashSet hashSet = this.l844Z;
                    if (!hashSet.contains(str)) {
                        break;
                    }
                    i++;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean l844Z(boolean Ads_z) {
        try {
            ArrayList arrayList = this.whjgU;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zm0 zm0Var = (zm0) obj;
                Integer num = (Integer) this.f6rOkeW.get(zm0Var);
                int intValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (Ads_z || !this.l844Z.contains(zm0Var.K54fJgGL)) {
                    int i2 = this.HFMOOd6dn;
                    if (intValue < i2) {
                        return true;
                    }
                    if (intValue > i2) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean ul9uLJUM() {
        if (this.ETXmI) {
            return false;
        }
        ArrayList arrayList = this.whjgU;
        if (!arrayList.isEmpty() && ((zm0) arrayList.get(0)).Jtx7w0m && !this.ul9uLJUM.isEmpty()) {
            return false;
        }
        synchronized (this) {
            if (!this.ezDzCv6.isDone()) {
                ArrayList arrayList2 = this.ul9uLJUM;
                if (arrayList2.size() < this.ADIKda && l844Z(false)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0085 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0002, B:5:0x0009, B:8:0x0010, B:10:0x0013, B:14:0x001b, B:16:0x0028, B:17:0x002e, B:19:0x0032, B:22:0x0039, B:24:0x003d, B:25:0x0044, B:26:0x004a, B:48:0x007d, B:50:0x0085, B:59:0x0081, B:63:0x008e, B:68:0x0091, B:29:0x004c, B:31:0x0052, B:41:0x007a, B:47:0x007c, B:58:0x0080, B:7:0x000a), top: B:3:0x0002, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void whjgU(bg0 bg0Var, zm0 zm0Var) {
        boolean Ads_z;
        Ads_z = false;
        this.ETXmI = false;
        this.ul9uLJUM.remove(zm0Var);
        synchronized (this) {
        }
        if (this.ezDzCv6.isDone()) {
            bg0Var.yzolvGg();
            return;
        }
        Integer num = (Integer) this.f6rOkeW.get(zm0Var);
        int intValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (intValue > this.HFMOOd6dn) {
            this.AAWjF6fH.ezDzCv6(zm0Var);
            return;
        }
        if (this.UgSSdblux != null) {
            this.AAWjF6fH.ezDzCv6(this.QVd7WzeM);
        }
        this.HFMOOd6dn = intValue;
        this.UgSSdblux = bg0Var;
        this.QVd7WzeM = zm0Var;
        synchronized (this) {
            if (!l844Z(true)) {
                synchronized (this) {
                    try {
                        ArrayList arrayList = this.ul9uLJUM;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            Integer num2 = (Integer) this.f6rOkeW.get((zm0) obj);
                            if ((num2 != null ? num2.intValue() : Integer.MAX_VALUE) < this.HFMOOd6dn) {
                            }
                        }
                        if (Ads_z) {
                            UgSSdblux();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            }
            Ads_z = true;
            if (Ads_z) {
            }
        }
    }
}
