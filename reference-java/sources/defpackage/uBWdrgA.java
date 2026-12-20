package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes.dex */
public final class uBWdrgA extends ContentObserver {
    public final /* synthetic */ int f6rOkeW = 0;
    public final /* synthetic */ Object whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uBWdrgA(UI_DP4wN3e dP4wN3e) {
        super(new Handler());
        this.whjgU = dP4wN3e;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f6rOkeW) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean Ads_z) {
        Cursor cursor;
        switch (this.f6rOkeW) {
            case 0:
                UI_DP4wN3e dP4wN3e = (UI_DP4wN3e) this.whjgU;
                if (dP4wN3e.AAWjF6fH && (cursor = dP4wN3e.QVd7WzeM) != null && !cursor.isClosed()) {
                    dP4wN3e.ADIKda = dP4wN3e.QVd7WzeM.requery();
                    break;
                }
                break;
            default:
                super.onChange(Ads_z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uBWdrgA(aUIWPV auiwpv, Handler handler) {
        super(handler);
        this.whjgU = auiwpv;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean Ads_z, Uri uri) {
        switch (this.f6rOkeW) {
            case 1:
                ((aUIWPV) this.whjgU).qLct9R1Ik(RHta768t.f6rOkeW);
                break;
            default:
                super.onChange(Ads_z, uri);
                break;
        }
    }
}
