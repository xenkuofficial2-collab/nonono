.class public final synthetic LUI_VIhdLyX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic CGCJaHsiIM:[F

.field public final synthetic GKq38MfC:Ljava/lang/Runnable;

.field public final synthetic GNJJJSAf:I

.field public final synthetic UHRdfFZU:Landroid/view/View;

.field public final synthetic VjuiSz15:I

.field public final synthetic gF9zmS4:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(I[FLandroid/view/View;Landroid/view/View;Ljava/lang/Runnable;I)V
    .locals 0

    iput p6, p0, LUI_VIhdLyX;->VjuiSz15:I

    iput p1, p0, LUI_VIhdLyX;->GNJJJSAf:I

    iput-object p2, p0, LUI_VIhdLyX;->CGCJaHsiIM:[F

    iput-object p3, p0, LUI_VIhdLyX;->gF9zmS4:Landroid/view/View;

    iput-object p4, p0, LUI_VIhdLyX;->UHRdfFZU:Landroid/view/View;

    iput-object p5, p0, LUI_VIhdLyX;->GKq38MfC:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget v0, p0, LUI_VIhdLyX;->VjuiSz15:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, LUI_VIhdLyX;->CGCJaHsiIM:[F

    iget v0, p0, LUI_VIhdLyX;->GNJJJSAf:I

    invoke-static {v0, p1}, Landroid/graphics/Color;->colorToHSV(I[F)V

    iget-object p1, p0, LUI_VIhdLyX;->gF9zmS4:Landroid/view/View;

    check-cast p1, LGraphics_iwfGLKF;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LUI_VIhdLyX;->UHRdfFZU:Landroid/view/View;

    check-cast p1, LGraphics_F2sCPgf5;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LUI_VIhdLyX;->GKq38MfC:Ljava/lang/Runnable;

    check-cast p1, LUI_XdI7oYmM;

    invoke-virtual {p1}, LUI_XdI7oYmM;->run()V

    return-void

    :pswitch_0
    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    const/high16 p1, -0x1000000

    iget v0, p0, LUI_VIhdLyX;->GNJJJSAf:I

    or-int/2addr p1, v0

    iget-object v0, p0, LUI_VIhdLyX;->CGCJaHsiIM:[F

    invoke-static {p1, v0}, Landroid/graphics/Color;->colorToHSV(I[F)V

    iget-object p1, p0, LUI_VIhdLyX;->gF9zmS4:Landroid/view/View;

    check-cast p1, LGraphics_zkKLp8FD5O;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LUI_VIhdLyX;->UHRdfFZU:Landroid/view/View;

    check-cast p1, LGraphics_HYThTF0;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LUI_VIhdLyX;->GKq38MfC:Ljava/lang/Runnable;

    check-cast p1, LUI_fgJIMVI;

    invoke-virtual {p1}, LUI_fgJIMVI;->run()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
