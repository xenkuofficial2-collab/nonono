.class public final synthetic LvYYng3je2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDvt01usk;


# instance fields
.field public final synthetic CGCJaHsiIM:LGraphics_HYThTF0;

.field public final synthetic GNJJJSAf:LGraphics_zkKLp8FD5O;

.field public final synthetic VjuiSz15:[F

.field public final synthetic gF9zmS4:LUI_fgJIMVI;


# direct methods
.method public synthetic constructor <init>([FLGraphics_zkKLp8FD5O;LGraphics_HYThTF0;LUI_fgJIMVI;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvYYng3je2;->VjuiSz15:[F

    iput-object p2, p0, LvYYng3je2;->GNJJJSAf:LGraphics_zkKLp8FD5O;

    iput-object p3, p0, LvYYng3je2;->CGCJaHsiIM:LGraphics_HYThTF0;

    iput-object p4, p0, LvYYng3je2;->gF9zmS4:LUI_fgJIMVI;

    return-void
.end method


# virtual methods
.method public final VjuiSz15(Ljava/lang/Integer;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/high16 v0, -0x1000000

    or-int/2addr p1, v0

    iget-object v0, p0, LvYYng3je2;->VjuiSz15:[F

    invoke-static {p1, v0}, Landroid/graphics/Color;->colorToHSV(I[F)V

    iget-object p1, p0, LvYYng3je2;->GNJJJSAf:LGraphics_zkKLp8FD5O;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LvYYng3je2;->CGCJaHsiIM:LGraphics_HYThTF0;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-object p1, p0, LvYYng3je2;->gF9zmS4:LUI_fgJIMVI;

    invoke-virtual {p1}, LUI_fgJIMVI;->run()V

    return-void
.end method
