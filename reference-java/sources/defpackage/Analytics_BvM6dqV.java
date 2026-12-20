package defpackage;

import android.os.RemoteException;
import com.google.firebase.datatransport.TransportRegistrar;
import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_BvM6dqV implements l3RCqHWn, sQ1y4Win {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Analytics_BvM6dqV(int i) {
        this.ADIKda = i;
    }

    public static /* synthetic */ void AAWjF6fH() {
        throw new on1();
    }

    public static /* synthetic */ void ADIKda(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void ETXmI(Throwable th) {
        throw new FVZOGnye(14, th);
    }

    public static /* synthetic */ void HFMOOd6dn(String str) {
        throw new p51(str);
    }

    public static /* synthetic */ void QVd7WzeM(String str) {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void UgSSdblux(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void l844Z(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void pCMOplmOO(StringBuilder sb, int i) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void ul9uLJUM(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " Net_is present but null: ") + ((Object) obj.toString()));
    }

    public static /* synthetic */ void whjgU() {
        throw new RemoteException();
    }

    public static /* synthetic */ void yzolvGg(String str) {
        throw new pn1(str);
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        switch (this.ADIKda) {
            case 0:
                return TransportRegistrar.lambda$getComponents$0(t1Var);
            case 1:
                return TransportRegistrar.lambda$getComponents$1(t1Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(t1Var);
        }
    }

    @Override // defpackage.sQ1y4Win
    public sLCBS f6rOkeW(Zmx3Uz2p zmx3Uz2p) {
        return new sLCBS(zmx3Uz2p, McH9ous.f6rOkeW);
    }
}
