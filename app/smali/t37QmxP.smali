.class public final synthetic Lt37QmxP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LModel3D_eCfmV;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LdLG4I;

.field public final synthetic QVd7WzeM:Ljava/lang/String;

.field public final synthetic yzolvGg:I


# direct methods
.method public synthetic constructor <init>(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;II)V
    .locals 0

    iput p5, p0, Lt37QmxP;->ADIKda:I

    iput-object p1, p0, Lt37QmxP;->AAWjF6fH:LModel3D_eCfmV;

    iput-object p2, p0, Lt37QmxP;->QVd7WzeM:Ljava/lang/String;

    iput-object p3, p0, Lt37QmxP;->ETXmI:LdLG4I;

    iput p4, p0, Lt37QmxP;->yzolvGg:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lt37QmxP;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    iget v2, p0, Lt37QmxP;->yzolvGg:I

    iget-object v3, p0, Lt37QmxP;->ETXmI:LdLG4I;

    iget-object v4, p0, Lt37QmxP;->QVd7WzeM:Ljava/lang/String;

    iget-object p0, p0, Lt37QmxP;->AAWjF6fH:LModel3D_eCfmV;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    or-int/lit8 p2, v2, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, v3, p1, p2}, LEffectDef_P7QN3tBz;->ul9uLJUM(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_0
    or-int/lit8 p2, v2, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, v3, p1, p2}, LTimeline_L4D3H2;->qLct9R1Ik(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_1
    or-int/lit8 p2, v2, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, v3, p1, p2}, LTimeline_L4D3H2;->K9OlLG(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_2
    or-int/lit8 p2, v2, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, v3, p1, p2}, LTimeline_L4D3H2;->wZgCypW(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_3
    or-int/lit8 p2, v2, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, v3, p1, p2}, LEffectDef_ts0;->wDcZsq(LModel3D_eCfmV;Ljava/lang/String;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
