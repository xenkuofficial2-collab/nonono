.class public Lcom/google/android/gms/ads/AdService;
.super Landroid/app/IntentService;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "AdService"

    invoke-direct {p0, v0}, Landroid/app/IntentService;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final onHandleIntent(Landroid/content/Intent;)V
    .locals 3

    :try_start_0
    sget-object v0, LAds_k3;->HFMOOd6dn:LAds_k3;

    iget-object v0, v0, LAds_k3;->whjgU:Lt1;

    new-instance v1, LAds_nj;

    invoke-direct {v1}, LAds_nj;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LAds_D0BRswPjp;

    invoke-direct {v2, v0, p0, v1}, LAds_D0BRswPjp;-><init>(Lt1;Landroid/content/Context;LAds_nj;)V

    const/4 v0, 0x0

    invoke-virtual {v2, p0, v0}, LAds_p2;->ul9uLJUM(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lql;

    invoke-interface {p0, p1}, Lql;->krCyMP(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string p1, "RemoteException calling handleNotificationIntent: "

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ls90;->ul9uLJUM(Ljava/lang/String;)V

    return-void
.end method
