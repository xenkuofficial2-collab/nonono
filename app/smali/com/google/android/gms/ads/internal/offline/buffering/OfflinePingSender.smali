.class public Lcom/google/android/gms/ads/internal/offline/buffering/OfflinePingSender;
.super Landroidx/work/Worker;
.source "SourceFile"


# instance fields
.field public final LyrUgTu:Lql;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    sget-object p2, LAds_k3;->HFMOOd6dn:LAds_k3;

    iget-object p2, p2, LAds_k3;->whjgU:Lt1;

    new-instance v0, LAds_nj;

    invoke-direct {v0}, LAds_nj;-><init>()V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LAds_D0BRswPjp;

    invoke-direct {v1, p2, p1, v0}, LAds_D0BRswPjp;-><init>(Lt1;Landroid/content/Context;LAds_nj;)V

    const/4 p2, 0x0

    invoke-virtual {v1, p1, p2}, LAds_p2;->ul9uLJUM(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lql;

    iput-object p1, p0, Lcom/google/android/gms/ads/internal/offline/buffering/OfflinePingSender;->LyrUgTu:Lql;

    return-void
.end method


# virtual methods
.method public final doWork()LVrbos;
    .locals 1

    :try_start_0
    iget-object p0, p0, Lcom/google/android/gms/ads/internal/offline/buffering/OfflinePingSender;->LyrUgTu:Lql;

    invoke-interface {p0}, Lql;->l844Z()V

    new-instance p0, LqY5ToOl;

    sget-object v0, Lz3SpmYI;->whjgU:Lz3SpmYI;

    invoke-direct {p0, v0}, LqY5ToOl;-><init>(Lz3SpmYI;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    new-instance p0, LKZiv2iC9;

    invoke-direct {p0}, LKZiv2iC9;-><init>()V

    return-object p0
.end method
