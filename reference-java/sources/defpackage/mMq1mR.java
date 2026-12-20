package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class mMq1mR extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public mMq1mR(eq eqVar) {
        this.f6rOkeW = 2;
        Objects.requireNonNull(eqVar);
        this.whjgU = eqVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 2:
                ((eq) obj).K9OlLG.set(true);
                break;
            case 3:
                xq0 xq0Var = (xq0) obj;
                xq0Var.getClass();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YjE2wtb2)).booleanValue()) {
                    xq0Var.f6rOkeW(true);
                    break;
                }
                break;
            case 4:
                ((er0) obj).whjgU(true);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f6rOkeW) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                int i = dKikjy.f6rOkeW;
                networkCapabilities.toString();
                wDcZsq.getClass();
                iBZvV5vY7 ibzvv5vy7 = (iBZvV5vY7) this.whjgU;
                ibzvv5vy7.whjgU(dKikjy.f6rOkeW(ibzvv5vy7.UgSSdblux));
                return;
            case 1:
                synchronized (g6.class) {
                    ((g6) this.whjgU).AAWjF6fH = networkCapabilities;
                }
                return;
            case 5:
                UI_a11 a11Var = (UI_a11) this.whjgU;
                synchronized (a11Var) {
                    a11Var.ul9uLJUM = network;
                    a11Var.ezDzCv6 = networkCapabilities;
                }
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f6rOkeW) {
            case 0:
                network.getClass();
                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                int i = dKikjy.f6rOkeW;
                wDcZsq.getClass();
                iBZvV5vY7 ibzvv5vy7 = (iBZvV5vY7) this.whjgU;
                ibzvv5vy7.whjgU(dKikjy.f6rOkeW(ibzvv5vy7.UgSSdblux));
                return;
            case 1:
                synchronized (g6.class) {
                    ((g6) this.whjgU).AAWjF6fH = null;
                }
                return;
            case 2:
                ((eq) this.whjgU).K9OlLG.set(false);
                return;
            case 3:
                xq0 xq0Var = (xq0) this.whjgU;
                xq0Var.getClass();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YjE2wtb2)).booleanValue()) {
                    xq0Var.f6rOkeW(false);
                    return;
                }
                return;
            case 4:
                ((er0) this.whjgU).whjgU(false);
                return;
            default:
                UI_a11 a11Var = (UI_a11) this.whjgU;
                synchronized (a11Var) {
                    try {
                        if (network.equals(a11Var.ul9uLJUM)) {
                            a11Var.ul9uLJUM = null;
                            a11Var.ezDzCv6 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public /* synthetic */ mMq1mR(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public mMq1mR(xq0 xq0Var) {
        this.f6rOkeW = 3;
        Objects.requireNonNull(xq0Var);
        this.whjgU = xq0Var;
    }

    public mMq1mR(er0 er0Var) {
        this.f6rOkeW = 4;
        Objects.requireNonNull(er0Var);
        this.whjgU = er0Var;
    }
}
