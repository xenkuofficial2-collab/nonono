package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class dtIRv5X2 extends oJAT1m implements wYr1dHXGM, nnNc7duRq {
    public static final CF3K2 VqSO4Lt = XgAQb.f6rOkeW;
    public final Context AAWjF6fH;
    public final CF3K2 ETXmI;
    public CoGiQC K9OlLG;
    public final t1 LyrUgTu;
    public final Handler QVd7WzeM;
    public un8Tc wZgCypW;
    public final Set yzolvGg;

    public dtIRv5X2(Context context, PtZjJ ptZjJ, t1 t1Var) {
        super(1);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.AAWjF6fH = context;
        this.QVd7WzeM = ptZjJ;
        this.LyrUgTu = t1Var;
        this.yzolvGg = (Set) t1Var.ADIKda;
        this.ETXmI = VqSO4Lt;
    }

    @Override // defpackage.wYr1dHXGM
    public final void oi1me3gJ() {
        GoogleSignInAccount googleSignInAccount;
        Parcel obtain;
        Parcel obtain2;
        un8Tc un8tc = this.wZgCypW;
        un8tc.getClass();
        boolean Ads_z = false;
        try {
            try {
                un8tc.efpUr.getClass();
                Account account = new Account("<<default account>>", "com.google");
                try {
                    if ("<<default account>>".equals(account.name)) {
                        Context context = un8tc.ezDzCv6;
                        ReentrantLock reentrantLock = E5t1WYeUg.ezDzCv6;
                        GLRender_Nah0nt.rj2oTU(context);
                        ReentrantLock reentrantLock2 = E5t1WYeUg.ezDzCv6;
                        reentrantLock2.lock();
                        try {
                            if (E5t1WYeUg.ul9uLJUM == null) {
                                E5t1WYeUg.ul9uLJUM = new E5t1WYeUg(context.getApplicationContext());
                            }
                            E5t1WYeUg e5t1WYeUg = E5t1WYeUg.ul9uLJUM;
                            reentrantLock2.unlock();
                            String f6rOkeW = e5t1WYeUg.f6rOkeW("defaultGoogleSignInAccount");
                            if (!TextUtils.isEmpty(f6rOkeW)) {
                                String f6rOkeW2 = e5t1WYeUg.f6rOkeW("googleSignInAccount:" + f6rOkeW);
                                if (f6rOkeW2 != null) {
                                    try {
                                        googleSignInAccount = GoogleSignInAccount.f6rOkeW(f6rOkeW2);
                                    } catch (JSONException unused) {
                                    }
                                    Integer num = un8tc.YjE2wtb2;
                                    GLRender_Nah0nt.rj2oTU(num);
                                    ovLyBZm ovlybzm = new ovLyBZm(2, account, num.intValue(), googleSignInAccount);
                                    R4De8tRC r4De8tRC = (R4De8tRC) un8tc.rGxYDgGQl();
                                    obtain = Parcel.obtain();
                                    obtain.writeInterfaceToken(r4De8tRC.QVd7WzeM);
                                    int i = AZmZxMZ.f6rOkeW;
                                    obtain.writeInt(1);
                                    int rDKpR1 = PoseTrack_fr1.rDKpR1(obtain, 20293);
                                    PoseTrack_fr1.wDcZsq(obtain, 1, 4);
                                    obtain.writeInt(1);
                                    PoseTrack_fr1.rGxYDgGQl(obtain, 2, ovlybzm, 0);
                                    PoseTrack_fr1.Nz1TwXGk(obtain, rDKpR1);
                                    obtain.writeStrongBinder(this);
                                    obtain2 = Parcel.obtain();
                                    r4De8tRC.AAWjF6fH.transact(12, obtain, obtain2, 0);
                                    obtain2.readException();
                                    obtain.recycle();
                                    obtain2.recycle();
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            reentrantLock2.unlock();
                            throw th;
                        }
                    }
                    r4De8tRC.AAWjF6fH.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain.recycle();
                    obtain2.recycle();
                    return;
                } catch (Throwable th2) {
                    obtain.recycle();
                    obtain2.recycle();
                    throw th2;
                }
                googleSignInAccount = null;
                Integer num2 = un8tc.YjE2wtb2;
                GLRender_Nah0nt.rj2oTU(num2);
                ovLyBZm ovlybzm2 = new ovLyBZm(2, account, num2.intValue(), googleSignInAccount);
                R4De8tRC r4De8tRC2 = (R4De8tRC) un8tc.rGxYDgGQl();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(r4De8tRC2.QVd7WzeM);
                int i2 = AZmZxMZ.f6rOkeW;
                obtain.writeInt(1);
                int rDKpR12 = PoseTrack_fr1.rDKpR1(obtain, 20293);
                PoseTrack_fr1.wDcZsq(obtain, 1, 4);
                obtain.writeInt(1);
                PoseTrack_fr1.rGxYDgGQl(obtain, 2, ovlybzm2, 0);
                PoseTrack_fr1.Nz1TwXGk(obtain, rDKpR12);
                obtain.writeStrongBinder(this);
                obtain2 = Parcel.obtain();
            } catch (RemoteException unused2) {
                this.QVd7WzeM.post(new Graphics_d10(this, new rxQUJ6e7(1, new NmSZyOoG(8, null, null), null), Ads_z, 11));
            }
        } catch (RemoteException unused3) {
        }
    }

    @Override // defpackage.wYr1dHXGM
    public final void rinpGNjq6(int i) {
        CoGiQC coGiQC = this.K9OlLG;
        sm6AP4URp sm6ap4urp = (sm6AP4URp) ((lhwsVXj) coGiQC.LyrUgTu).qLct9R1Ik.get((tL4bkQ) coGiQC.QVd7WzeM);
        if (sm6ap4urp != null) {
            if (sm6ap4urp.VqSO4Lt) {
                sm6ap4urp.yzolvGg(new NmSZyOoG(17, null, null));
            } else {
                sm6ap4urp.rinpGNjq6(i);
            }
        }
    }

    @Override // defpackage.nnNc7duRq
    public final void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        this.K9OlLG.whjgU(nmSZyOoG);
    }
}
