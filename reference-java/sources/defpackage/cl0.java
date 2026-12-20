package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.Ads_io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class cl0 implements rk0 {
    public final MLInfer_cn UgSSdblux;
    public final Executor ezDzCv6;
    public final Context f6rOkeW;
    public final boolean l844Z;
    public final boolean ul9uLJUM;
    public final ScheduledExecutorService whjgU;

    public cl0(MLInfer_cn cnVar, Context context, ScheduledExecutorService scheduledExecutorService, jq jqVar, int i, boolean Ads_z, boolean z2) {
        this.UgSSdblux = cnVar;
        this.f6rOkeW = context;
        this.whjgU = scheduledExecutorService;
        this.ezDzCv6 = jqVar;
        this.ul9uLJUM = Ads_z;
        this.l844Z = z2;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        pq pqVar = new pq();
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        eOtbc5OOe eotbc5ooe = eOtbc5OOe.whjgU;
        Context context = this.f6rOkeW;
        int ezDzCv6 = eotbc5ooe.ezDzCv6(context, 12451000);
        if (ezDzCv6 == 0 || ezDzCv6 == 2) {
            kq.f6rOkeW.execute(new Ads_z71(this.UgSSdblux, context, pqVar));
        }
        v71 rj2oTU = v71.rj2oTU(pqVar);
        final int i = 1;
        h21 h21Var = new h21(this) { // from class: bl0
            public final /* synthetic */ cl0 whjgU;

            {
                this.whjgU = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
            
                if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.iNPZF)).booleanValue() == false) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
            
                if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.ChZSH)).booleanValue() == false) goto L25;
             */
            @Override // defpackage.h21
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                int i2 = i;
                int i3 = 2;
                Object obj2 = null;
                cl0 cl0Var = this.whjgU;
                switch (i2) {
                    case 0:
                        pj0 pj0Var2 = Ads_k3.HFMOOd6dn.f6rOkeW;
                        ContentResolver contentResolver = cl0Var.f6rOkeW.getContentResolver();
                        return new yh0(i3, obj2, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new MLInfer_zvu5c(10));
                    default:
                        oRTbmo1 ortbmo1 = (oRTbmo1) obj;
                        MLInfer_zvu5c zvu5cVar = new MLInfer_zvu5c(10);
                        if (!cl0Var.ul9uLJUM) {
                            break;
                        } else {
                            break;
                        }
                        try {
                            Context context2 = cl0Var.f6rOkeW;
                            sv0 UgSSdblux = sv0.UgSSdblux(context2);
                            Objects.requireNonNull(ortbmo1);
                            String str = ortbmo1.f6rOkeW;
                            Objects.requireNonNull(str);
                            String packageName = context2.getPackageName();
                            long longValue = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TsMot6ozX)).longValue();
                            boolean Ads_z = cl0Var.l844Z;
                            UgSSdblux.getClass();
                            synchronized (sv0.class) {
                                zvu5cVar = UgSSdblux.f6rOkeW(str, packageName, longValue, Ads_z);
                            }
                        } catch (IOException | IllegalArgumentException e) {
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdIdInfoSignalSource.getPaidV1", e);
                            zvu5cVar = new MLInfer_zvu5c(10);
                        }
                        return new yh0(i3, ortbmo1, obj2, zvu5cVar);
                }
            }
        };
        Executor executor = this.ezDzCv6;
        final int i2 = 0;
        return PoseTrack_fr1.jFnKp((v71) PoseTrack_fr1.DeqBrqJkz(PoseTrack_fr1.vnhhF08tq(rj2oTU, h21Var, executor), ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jtb1B)).longValue(), TimeUnit.MILLISECONDS, this.whjgU), Throwable.class, new h21(this) { // from class: bl0
            public final /* synthetic */ cl0 whjgU;

            {
                this.whjgU = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
            
                if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.iNPZF)).booleanValue() == false) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
            
                if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.ChZSH)).booleanValue() == false) goto L25;
             */
            @Override // defpackage.h21
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                int i22 = i2;
                int i3 = 2;
                Object obj2 = null;
                cl0 cl0Var = this.whjgU;
                switch (i22) {
                    case 0:
                        pj0 pj0Var2 = Ads_k3.HFMOOd6dn.f6rOkeW;
                        ContentResolver contentResolver = cl0Var.f6rOkeW.getContentResolver();
                        return new yh0(i3, obj2, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new MLInfer_zvu5c(10));
                    default:
                        oRTbmo1 ortbmo1 = (oRTbmo1) obj;
                        MLInfer_zvu5c zvu5cVar = new MLInfer_zvu5c(10);
                        if (!cl0Var.ul9uLJUM) {
                            break;
                        } else {
                            break;
                        }
                        try {
                            Context context2 = cl0Var.f6rOkeW;
                            sv0 UgSSdblux = sv0.UgSSdblux(context2);
                            Objects.requireNonNull(ortbmo1);
                            String str = ortbmo1.f6rOkeW;
                            Objects.requireNonNull(str);
                            String packageName = context2.getPackageName();
                            long longValue = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TsMot6ozX)).longValue();
                            boolean Ads_z = cl0Var.l844Z;
                            UgSSdblux.getClass();
                            synchronized (sv0.class) {
                                zvu5cVar = UgSSdblux.f6rOkeW(str, packageName, longValue, Ads_z);
                            }
                        } catch (IOException | IllegalArgumentException e) {
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdIdInfoSignalSource.getPaidV1", e);
                            zvu5cVar = new MLInfer_zvu5c(10);
                        }
                        return new yh0(i3, ortbmo1, obj2, zvu5cVar);
                }
            }
        }, executor);
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 40;
    }
}
