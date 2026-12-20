package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes2.dex */
public final class bwXgxUG extends oJAT1m {
    public final /* synthetic */ int AAWjF6fH = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ tdjJqA9 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public bwXgxUG(tdjJqA9 tdjjqa9) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServiceListener", 4);
        this.ETXmI = tdjjqa9;
        this.QVd7WzeM = tdjjqa9;
    }

    @Override // defpackage.oJAT1m
    public final boolean WAs82OgJ(Parcel parcel, int i) {
        final int i2 = 1;
        final int i3 = 0;
        switch (this.AAWjF6fH) {
            case 0:
                if (i == 1) {
                    Parcelable.Creator creator = Bundle.CREATOR;
                    Bundle bundle = (Bundle) yl.f6rOkeW(parcel);
                    yl.whjgU(parcel);
                    nHZlb84 nhzlb84 = (nHZlb84) ((UI_UCRH6ME) this.ETXmI).AAWjF6fH;
                    int i4 = bundle.getInt("hsdpPrewarmStatusCode", 1);
                    bundle.containsKey("hsdpPrewarmStatusCode");
                    Log.isLoggable("HsdpClientImpl", 3);
                    String string = bundle.getString("errorMessage", "");
                    if (i4 != 2) {
                        if (i4 != 6) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("errorCode", i4);
                            bundle2.putString("errorMessage", string);
                            if (nhzlb84 != null) {
                                try {
                                    nhzlb84.BeCsUfuE(bundle2);
                                    break;
                                } catch (RemoteException unused) {
                                    s90.l844Z();
                                    return true;
                                }
                            }
                        } else {
                            Bundle bundle3 = new Bundle();
                            if (nhzlb84 != null) {
                                try {
                                    nhzlb84.LukGpD(bundle3);
                                    break;
                                } catch (RemoteException unused2) {
                                    s90.l844Z();
                                    return true;
                                }
                            }
                        }
                    }
                } else if (i == 2) {
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    yl.whjgU(parcel);
                    bn bnVar = this.QVd7WzeM.whjgU;
                    bnVar.getClass();
                    bnVar.O6GpiiET(new c7(bnVar, i3));
                    break;
                } else {
                    break;
                }
                break;
            default:
                if (i == 1) {
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    Bundle bundle4 = (Bundle) yl.f6rOkeW(parcel);
                    yl.whjgU(parcel);
                    tdjJqA9 tdjjqa9 = (tdjJqA9) this.ETXmI;
                    int i5 = bundle4.getInt("hsdpStatusCode", 1);
                    bundle4.containsKey("hsdpStatusCode");
                    final String string2 = bundle4.getString("targetPackage", "");
                    Log.isLoggable("HsdpClientImpl", 4);
                    if (!string2.isEmpty()) {
                        switch (i5) {
                            case 1:
                                tdjJqA9.whjgU(tdjjqa9, string2, 4, new UI_bWaezeV(this, string2, i5, bundle4.getString("errorMessage", "HSDP service unknown status"), 0));
                                break;
                            case 3:
                                tdjJqA9.whjgU(tdjjqa9, string2, 2, null);
                                break;
                            case 4:
                                tdjJqA9.whjgU(tdjjqa9, string2, 3, null);
                                break;
                            case 5:
                                tdjJqA9.whjgU(tdjjqa9, string2, 4, new Runnable(this) { // from class: nBR9s
                                    public final /* synthetic */ bwXgxUG AAWjF6fH;

                                    {
                                        this.AAWjF6fH = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i6 = i3;
                                        String str = string2;
                                        bwXgxUG bwxgxug = this.AAWjF6fH;
                                        switch (i6) {
                                            case 0:
                                                ((tdjJqA9) bwxgxug.ETXmI).ezDzCv6.remove(str);
                                                break;
                                            default:
                                                ((tdjJqA9) bwxgxug.ETXmI).ezDzCv6.remove(str);
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 6:
                                tdjJqA9.whjgU(tdjjqa9, string2, 4, new UI_bWaezeV(this, string2, i5, bundle4.getString("errorMessage", "HSDP service error"), 0));
                                break;
                            case 7:
                                tdjJqA9.whjgU(tdjjqa9, string2, 5, new Runnable(this) { // from class: nBR9s
                                    public final /* synthetic */ bwXgxUG AAWjF6fH;

                                    {
                                        this.AAWjF6fH = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i6 = i2;
                                        String str = string2;
                                        bwXgxUG bwxgxug = this.AAWjF6fH;
                                        switch (i6) {
                                            case 0:
                                                ((tdjJqA9) bwxgxug.ETXmI).ezDzCv6.remove(str);
                                                break;
                                            default:
                                                ((tdjJqA9) bwxgxug.ETXmI).ezDzCv6.remove(str);
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 8:
                                tdjJqA9.whjgU(tdjjqa9, string2, 4, new UI_bWaezeV(this, string2, i5, bundle4.getString("errorMessage", "HSDP service cancelled"), 0));
                                break;
                        }
                    }
                } else if (i == 2) {
                    Parcelable.Creator creator4 = Bundle.CREATOR;
                    yl.whjgU(parcel);
                    bn bnVar2 = this.QVd7WzeM.whjgU;
                    bnVar2.getClass();
                    bnVar2.O6GpiiET(new c7(bnVar2, i3));
                    break;
                } else {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public bwXgxUG(tdjJqA9 tdjjqa9, UI_UCRH6ME ucrh6me) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener", 4);
        this.ETXmI = ucrh6me;
        this.QVd7WzeM = tdjjqa9;
    }
}
