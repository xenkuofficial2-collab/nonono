.class public final LAds_kn0D4CL;
.super LAds_p2;
.source "SourceFile"


# instance fields
.field public final synthetic UgSSdblux:Lt1;

.field public final synthetic ezDzCv6:Lc12;

.field public final synthetic l844Z:LAds_nj;

.field public final synthetic ul9uLJUM:Ljava/lang/String;

.field public final synthetic whjgU:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lt1;Landroid/content/Context;Lc12;Ljava/lang/String;LAds_nj;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LAds_kn0D4CL;->whjgU:Landroid/content/Context;

    iput-object p3, p0, LAds_kn0D4CL;->ezDzCv6:Lc12;

    iput-object p4, p0, LAds_kn0D4CL;->ul9uLJUM:Ljava/lang/String;

    iput-object p5, p0, LAds_kn0D4CL;->l844Z:LAds_nj;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LAds_kn0D4CL;->UgSSdblux:Lt1;

    return-void
.end method


# virtual methods
.method public final ezDzCv6(Lcu;)Ljava/lang/Object;
    .locals 6

    new-instance v1, LPb4JcqXq;

    iget-object v0, p0, LAds_kn0D4CL;->whjgU:Landroid/content/Context;

    invoke-direct {v1, v0}, LPb4JcqXq;-><init>(Ljava/lang/Object;)V

    iget-object v4, p0, LAds_kn0D4CL;->l844Z:LAds_nj;

    const v5, 0xfb1b728

    iget-object v2, p0, LAds_kn0D4CL;->ezDzCv6:Lc12;

    iget-object v3, p0, LAds_kn0D4CL;->ul9uLJUM:Ljava/lang/String;

    move-object v0, p1

    invoke-interface/range {v0 .. v5}, Lcu;->hlInMcT9v(LPXDHu;Lc12;Ljava/lang/String;Lpj;I)Lmi;

    move-result-object p0

    return-object p0
.end method

.method public final f6rOkeW()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, LAds_kn0D4CL;->whjgU:Landroid/content/Context;

    const-string v0, "interstitial"

    invoke-static {p0, v0}, Lt1;->kYyJL6z(Landroid/content/Context;Ljava/lang/String;)V

    new-instance p0, Lol0;

    invoke-direct {p0}, LAds_yh;-><init>()V

    return-object p0
.end method

.method public final synthetic whjgU()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, LAds_kn0D4CL;->UgSSdblux:Lt1;

    iget-object v0, v0, Lt1;->ADIKda:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LAds_ig;

    iget-object v5, p0, LAds_kn0D4CL;->l844Z:LAds_nj;

    const/4 v6, 0x2

    iget-object v2, p0, LAds_kn0D4CL;->whjgU:Landroid/content/Context;

    iget-object v3, p0, LAds_kn0D4CL;->ezDzCv6:Lc12;

    iget-object v4, p0, LAds_kn0D4CL;->ul9uLJUM:Ljava/lang/String;

    invoke-virtual/range {v1 .. v6}, LAds_ig;->VqSO4Lt(Landroid/content/Context;Lc12;Ljava/lang/String;Lpj;I)Lmi;

    move-result-object p0

    return-object p0
.end method
