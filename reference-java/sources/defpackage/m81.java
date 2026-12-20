package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class m81 extends u71 {
    public h2YQEP K9OlLG;
    public ScheduledFuture VqSO4Lt;

    @Override // defpackage.z61
    public final void HFMOOd6dn() {
        wZgCypW(this.K9OlLG);
        ScheduledFuture scheduledFuture = this.VqSO4Lt;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.K9OlLG = null;
        this.VqSO4Lt = null;
    }

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        h2YQEP h2yqep = this.K9OlLG;
        ScheduledFuture scheduledFuture = this.VqSO4Lt;
        if (h2yqep == null) {
            return null;
        }
        String obj = h2yqep.toString();
        String LyrUgTu = lwH0w.LyrUgTu("inputFuture=[", obj, "]", new StringBuilder(obj.length() + 14));
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                int length = LyrUgTu.length();
                StringBuilder sb = new StringBuilder(String.valueOf(delay).length() + length + 19 + 4);
                sb.append(LyrUgTu);
                sb.append(", remaining delay=[");
                sb.append(delay);
                sb.append(" ms]");
                return sb.toString();
            }
        }
        return LyrUgTu;
    }
}
