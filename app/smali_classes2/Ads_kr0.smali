.class public final LAds_kr0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ADIKda:LUI_c30;

.field public final HFMOOd6dn:LW5H5um5N;

.field public final UgSSdblux:LUI_un0;

.field public final ezDzCv6:Ljava/util/concurrent/ScheduledExecutorService;

.field public final f6rOkeW:Landroid/content/Context;

.field public final l844Z:Lcom/google/android/gms/ads/internal/ClientApi;

.field public final pCMOplmOO:Lvq0;

.field public final ul9uLJUM:Lso0;

.field public final whjgU:LvQk05GH;


# direct methods
.method public constructor <init>(Landroid/content/Context;LvQk05GH;Ljava/util/concurrent/ScheduledExecutorService;Lso0;LUI_un0;LW5H5um5N;Lvq0;LUI_c30;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAds_kr0;->f6rOkeW:Landroid/content/Context;

    iput-object p2, p0, LAds_kr0;->whjgU:LvQk05GH;

    iput-object p3, p0, LAds_kr0;->ezDzCv6:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p4, p0, LAds_kr0;->ul9uLJUM:Lso0;

    new-instance p1, Lcom/google/android/gms/ads/internal/ClientApi;

    invoke-direct {p1}, Lcom/google/android/gms/ads/internal/ClientApi;-><init>()V

    iput-object p1, p0, LAds_kr0;->l844Z:Lcom/google/android/gms/ads/internal/ClientApi;

    iput-object p6, p0, LAds_kr0;->HFMOOd6dn:LW5H5um5N;

    iput-object p5, p0, LAds_kr0;->UgSSdblux:LUI_un0;

    iput-object p7, p0, LAds_kr0;->pCMOplmOO:Lvq0;

    iput-object p8, p0, LAds_kr0;->ADIKda:LUI_c30;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(Loo0;Lel;)LAds_yq0;
    .locals 12

    iget v1, p1, Loo0;->AAWjF6fH:I

    invoke-static {v1}, LPIWWIs;->f6rOkeW(I)LPIWWIs;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    iget-object v3, p0, LAds_kr0;->f6rOkeW:Landroid/content/Context;

    iget-object v4, p0, LAds_kr0;->whjgU:LvQk05GH;

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x5

    if-eq v1, v2, :cond_1

    :goto_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    new-instance v1, LAds_yq0;

    move-object v2, v3

    iget v3, v4, LvQk05GH;->QVd7WzeM:I

    invoke-virtual {p0}, LAds_kr0;->whjgU()Lzq0;

    move-result-object v9

    iget-object v10, p0, LAds_kr0;->HFMOOd6dn:LW5H5um5N;

    const/4 v11, 0x0

    move-object v4, v1

    iget-object v1, p0, LAds_kr0;->l844Z:Lcom/google/android/gms/ads/internal/ClientApi;

    move-object v6, v4

    iget-object v4, p0, LAds_kr0;->UgSSdblux:LUI_un0;

    iget-object v7, p0, LAds_kr0;->ezDzCv6:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v8, p0, LAds_kr0;->ul9uLJUM:Lso0;

    move-object v5, p1

    move-object v0, v6

    move-object v6, p2

    invoke-direct/range {v0 .. v11}, LAds_yq0;-><init>(Lcom/google/android/gms/ads/internal/ClientApi;Landroid/content/Context;ILUI_un0;Loo0;Lel;Ljava/util/concurrent/ScheduledExecutorService;Lso0;Lzq0;LW5H5um5N;I)V

    return-object v0

    :cond_2
    move-object v2, v3

    new-instance v1, LAds_yq0;

    iget v3, v4, LvQk05GH;->QVd7WzeM:I

    invoke-virtual {p0}, LAds_kr0;->whjgU()Lzq0;

    move-result-object v9

    iget-object v10, p0, LAds_kr0;->HFMOOd6dn:LW5H5um5N;

    const/4 v11, 0x2

    move-object v4, v1

    iget-object v1, p0, LAds_kr0;->l844Z:Lcom/google/android/gms/ads/internal/ClientApi;

    move-object v5, v4

    iget-object v4, p0, LAds_kr0;->UgSSdblux:LUI_un0;

    iget-object v7, p0, LAds_kr0;->ezDzCv6:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v8, p0, LAds_kr0;->ul9uLJUM:Lso0;

    move-object v6, p2

    move-object v0, v5

    move-object v5, p1

    invoke-direct/range {v0 .. v11}, LAds_yq0;-><init>(Lcom/google/android/gms/ads/internal/ClientApi;Landroid/content/Context;ILUI_un0;Loo0;Lel;Ljava/util/concurrent/ScheduledExecutorService;Lso0;Lzq0;LW5H5um5N;I)V

    return-object v0

    :cond_3
    move-object v2, v3

    new-instance v1, LAds_yq0;

    iget v3, v4, LvQk05GH;->QVd7WzeM:I

    invoke-virtual {p0}, LAds_kr0;->whjgU()Lzq0;

    move-result-object v9

    iget-object v10, p0, LAds_kr0;->HFMOOd6dn:LW5H5um5N;

    const/4 v11, 0x1

    move-object v4, v1

    iget-object v1, p0, LAds_kr0;->l844Z:Lcom/google/android/gms/ads/internal/ClientApi;

    move-object v5, v4

    iget-object v4, p0, LAds_kr0;->UgSSdblux:LUI_un0;

    iget-object v7, p0, LAds_kr0;->ezDzCv6:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v8, p0, LAds_kr0;->ul9uLJUM:Lso0;

    move-object v6, p2

    move-object v0, v5

    move-object v5, p1

    invoke-direct/range {v0 .. v11}, LAds_yq0;-><init>(Lcom/google/android/gms/ads/internal/ClientApi;Landroid/content/Context;ILUI_un0;Loo0;Lel;Ljava/util/concurrent/ScheduledExecutorService;Lso0;Lzq0;LW5H5um5N;I)V

    return-object v0
.end method

.method public final whjgU()Lzq0;
    .locals 9

    new-instance v0, Lzq0;

    sget-object v1, LPoseTrack_tc;->IexGxNR:Lqc;

    sget-object v2, Lg5;->l844Z:Lg5;

    iget-object v3, v2, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v3, v1}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sget-object v1, LPoseTrack_tc;->BeCsUfuE:Lqc;

    iget-object v2, v2, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v2, v1}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iget-object v5, p0, LAds_kr0;->HFMOOd6dn:LW5H5um5N;

    iget-object v6, p0, LAds_kr0;->ADIKda:LUI_c30;

    move-wide v7, v3

    move-wide v3, v1

    move-wide v1, v7

    invoke-direct/range {v0 .. v6}, Lzq0;-><init>(JJLW5H5um5N;LUI_c30;)V

    return-object v0
.end method
