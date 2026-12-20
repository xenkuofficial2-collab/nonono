package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_ca extends zl {
    public final /* synthetic */ int u7AVZt5;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Ads_ca(Context context, Looper looper, Xaz5EbFQ xaz5EbFQ, ZqhwpIqb zqhwpIqb, int i) {
        super(r11 == null ? context : r11, looper, Token.FOR, xaz5EbFQ, zqhwpIqb);
        this.u7AVZt5 = i;
        switch (i) {
            case 2:
                Object obj = vsGKLV7.f6rOkeW;
                Context applicationContext = context.getApplicationContext();
                super(applicationContext != null ? applicationContext : context, looper, 8, xaz5EbFQ, zqhwpIqb);
                break;
            default:
                Object obj2 = vsGKLV7.f6rOkeW;
                Context applicationContext2 = context.getApplicationContext();
                break;
        }
    }

    @Override // defpackage.kHWqQYCGQ
    public final IInterface LyrUgTu(IBinder iBinder) {
        switch (this.u7AVZt5) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
                return queryLocalInterface instanceof ea ? (ea) queryLocalInterface : new ea(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService", 4);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
                return queryLocalInterface2 instanceof rh ? (rh) queryLocalInterface2 : new rh(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService", 4);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                return queryLocalInterface3 instanceof jn ? (jn) queryLocalInterface3 : new in(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 4);
        }
    }

    @Override // defpackage.kHWqQYCGQ
    public final String O6GpiiET() {
        switch (this.u7AVZt5) {
            case 0:
                return "com.google.android.gms.ads.internal.cache.ICacheService";
            case 1:
                return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
            default:
                return "com.google.android.gms.ads.internal.request.IAdRequestService";
        }
    }

    @Override // defpackage.kHWqQYCGQ
    public MLInfer_WIy18LJq[] VqSO4Lt() {
        switch (this.u7AVZt5) {
            case 0:
                return EffectDef_VVuLd.kYyJL6z;
            default:
                return super.VqSO4Lt();
        }
    }

    public boolean nccOKIk2y() {
        MLInfer_WIy18LJq[] ADIKda = ADIKda();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue()) {
            MLInfer_WIy18LJq wIy18LJq = EffectDef_VVuLd.LjzdkTaiR;
            int length = ADIKda != null ? ADIKda.length : 0;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (!EffectDef_mkhcLAB.IexGxNR(ADIKda[i], wIy18LJq)) {
                    i++;
                } else if (i >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public int pCMOplmOO() {
        switch (this.u7AVZt5) {
            case 2:
                return 254730000;
            default:
                return super.pCMOplmOO();
        }
    }

    @Override // defpackage.kHWqQYCGQ
    public final String v1apS() {
        switch (this.u7AVZt5) {
            case 0:
                return "com.google.android.gms.ads.service.CACHE";
            case 1:
                return "com.google.android.gms.ads.service.HTTP";
            default:
                return "com.google.android.gms.ads.service.START";
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ads_ca(Context context, Looper looper, int i, Xaz5EbFQ xaz5EbFQ, ZqhwpIqb zqhwpIqb) {
        super(context, looper, i, xaz5EbFQ, zqhwpIqb);
        this.u7AVZt5 = 1;
    }
}
