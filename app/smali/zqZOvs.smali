.class public final synthetic LzqZOvs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LModel3D_eCfmV;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(LModel3D_eCfmV;II)V
    .locals 0

    iput p3, p0, LzqZOvs;->ADIKda:I

    iput-object p1, p0, LzqZOvs;->AAWjF6fH:LModel3D_eCfmV;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LzqZOvs;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v2, 0x1

    iget-object p0, p0, LzqZOvs;->AAWjF6fH:LModel3D_eCfmV;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, p1, p2}, LTimeline_L4D3H2;->rGxYDgGQl(LModel3D_eCfmV;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_0
    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, p1, p2}, LTimeline_L4D3H2;->rGxYDgGQl(LModel3D_eCfmV;LPoseTrack_A9wpCYS;I)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
